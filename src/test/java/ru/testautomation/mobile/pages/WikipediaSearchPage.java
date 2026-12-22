package ru.testautomation.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.time.Duration;
import java.util.List;
import java.util.Map;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TimeoutException;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testautomation.logging.TestLog;

public class WikipediaSearchPage {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaSearchPage.class);
    private static final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text");
    private static final By RESULT_ROWS = By.xpath(
            "//*[@resource-id='org.wikipedia:id/fragment_search_results']//*[@clickable='true']");
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void searchFor(String query) {
        LOGGER.info(() -> "Шаг: ожидаю поле ввода поиска для запроса «" + query + "»");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        LOGGER.info("Шаг: фокусирую и очищаю поле поиска");
        input.click();
        input.clear();
        LOGGER.info(() -> "Шаг: ввожу «" + query + "» через Appium Unicode keyboard");
        driver.executeScript("mobile: type", Map.of("text", query));

        String actualValue = input.getAttribute("text");
        LOGGER.info(() -> "Шаг: проверяю фактический текст поля: «" + actualValue + "»");
        if (!query.equals(actualValue)) {
            saveFailureSnapshot();
            throw new IllegalStateException("В поле поиска ожидался запрос «" + query
                    + "», фактически: «" + actualValue + "»");
        }

        LOGGER.info("Шаг: отправляю запрос действием клавиатуры «Поиск»");
        driver.executeScript("mobile: performEditorAction", Map.of("action", "search"));
        LOGGER.info("Шаг: жду список результатов");
        try {
            wait.until(ExpectedConditions.presenceOfElementLocated(RESULT_ROWS));
        } catch (TimeoutException e) {
            saveFailureSnapshot();
            throw e;
        }
    }

    public String openFirstResult() {
        LOGGER.info("Шаг: выбираю первый результат поиска");
        List<WebElement> results = wait.until(d -> {
            List<WebElement> visibleResults = driver.findElements(RESULT_ROWS).stream()
                    .filter(WebElement::isDisplayed)
                    .toList();
            LOGGER.info(() -> "Шаг: видимых строк результатов поиска: " + visibleResults.size());
            return visibleResults.isEmpty() ? null : visibleResults;
        });
        WebElement result = results.get(0);
        String title = result.findElement(By.className("android.widget.TextView")).getText().trim();
        LOGGER.info(() -> "Шаг: открываю первый результат «" + title + "»");
        result.click();
        LOGGER.info("Шаг: результат выбран, жду заголовок статьи");
        return title;
    }

    private void saveFailureSnapshot() {
        Path diagnostics = Path.of("build", "reports", "mobile");
        try {
            Files.createDirectories(diagnostics);
            Files.writeString(diagnostics.resolve("search-failure.xml"), driver.getPageSource());
            Files.write(diagnostics.resolve("search-failure.png"), driver.getScreenshotAs(OutputType.BYTES));
            LOGGER.severe("Не найдены результаты. XML экрана и скриншот сохранены в " + diagnostics.toAbsolutePath());
        } catch (IOException | RuntimeException snapshotError) {
            LOGGER.warning("Не удалось сохранить снимок экрана поиска: " + snapshotError.getMessage());
        }
    }
}
