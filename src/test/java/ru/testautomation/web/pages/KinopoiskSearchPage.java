package ru.testautomation.web.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.logging.Logger;
import ru.testautomation.logging.TestLog;

public class KinopoiskSearchPage {
    private static final Logger LOGGER = TestLog.getLogger(KinopoiskSearchPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By filmLinks = By.cssSelector("a[href*='/film/']");

    public KinopoiskSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public List<WebElement> filmResults() {
        LOGGER.info("Шаг: ожидаю ссылки на фильмы в результатах поиска");
        wait.until(ExpectedConditions.presenceOfElementLocated(filmLinks));
        List<WebElement> results = driver.findElements(filmLinks).stream()
                .filter(WebElement::isDisplayed)
                .filter(element -> !element.getText().isBlank())
                .toList();
        LOGGER.info(() -> "Шаг: видимых результатов с названием: " + results.size());
        return results;
    }

    public void openFirstFilmResult() {
        LOGGER.info("Шаг: жду появления хотя бы одного результата фильма");
        wait.until(d -> !filmResults().isEmpty());
        WebElement firstResult = filmResults().get(0);
        LOGGER.info(() -> "Шаг: открываю первый результат «" + firstResult.getText().trim()
                + "», ссылка=" + firstResult.getAttribute("href"));
        firstResult.click();
        LOGGER.info("Шаг: клик выполнен; ожидаю переход на страницу фильма");
        wait.until(ExpectedConditions.urlContains("/film/"));
        LOGGER.info(() -> "Шаг: страница фильма открыта; URL=" + driver.getCurrentUrl());
    }
}

