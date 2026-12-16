package ru.testautomation.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.List;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testautomation.logging.TestLog;

public class WikipediaSearchPage {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaSearchPage.class);
    private static final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text");
    private static final By RESULT_TITLES = By.id("org.wikipedia:id/page_list_item_title");
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaSearchPage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void searchFor(String query) {
        LOGGER.info(() -> "Шаг: ожидаю поле ввода поиска для запроса «" + query + "»");
        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        LOGGER.info(() -> "Шаг: ввожу «" + query + "»");
        input.sendKeys(query);
        input.sendKeys(Keys.ENTER);
        LOGGER.info("Шаг: отправил запрос и жду результаты");
        wait.until(ExpectedConditions.presenceOfElementLocated(RESULT_TITLES));
    }

    public List<WebElement> resultTitles() {
        wait.until(ExpectedConditions.presenceOfElementLocated(RESULT_TITLES));
        List<WebElement> results = driver.findElements(RESULT_TITLES).stream()
                .filter(WebElement::isDisplayed)
                .filter(element -> !element.getText().isBlank())
                .toList();
        LOGGER.info(() -> "Шаг: видимых результатов поиска: " + results.size());
        return results;
    }

    public String openResultContaining(String expectedText) {
        LOGGER.info(() -> "Шаг: ищу результат «" + expectedText + "»");
        WebElement result = wait.until(d -> resultTitles().stream()
                .filter(element -> element.getText().toLowerCase().contains(expectedText.toLowerCase()))
                .findFirst().orElse(null));
        String title = result.getText().trim();
        LOGGER.info(() -> "Шаг: открываю результат «" + title + "»");
        result.click();
        LOGGER.info("Шаг: результат выбран, жду заголовок статьи");
        return title;
    }
}
