package ru.testautomation.web.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.logging.Logger;
import ru.testautomation.logging.TestLog;

public class KinopoiskHomePage {
    private static final Logger LOGGER = TestLog.getLogger(KinopoiskHomePage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By searchInput = By.cssSelector(
            "input[placeholder*='Фильмы'], input[aria-label*='Фильмы'], input[placeholder*='сериалы']");

    public KinopoiskHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isSearchVisible() {
        LOGGER.info("Шаг: ожидаю отображение поля поиска на главной странице");
        boolean visible = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
        LOGGER.info(() -> "Шаг: поле поиска " + (visible ? "отображается" : "не отображается"));
        return visible;
    }

    public void searchFor(String query) {
        LOGGER.info(() -> "Шаг: ожидаю поле поиска для запроса «" + query + "»");
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        LOGGER.info(() -> "Шаг: ввожу запрос «" + query + "» и отправляю его клавишей Enter");
        input.sendKeys(query, Keys.ENTER);
        LOGGER.info("Шаг: запрос отправлен");
    }
}

