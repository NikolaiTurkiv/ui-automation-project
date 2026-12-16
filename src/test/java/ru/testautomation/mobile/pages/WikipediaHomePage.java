package ru.testautomation.mobile.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testautomation.logging.TestLog;

public class WikipediaHomePage {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaHomePage.class);
    private static final By SEARCH_FIELD = By.id("org.wikipedia:id/search_container");
    private static final By SEARCH_ACCESSIBILITY = AppiumBy.accessibilityId("Search Wikipedia");
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaHomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isSearchAvailable() {
        LOGGER.info("Шаг: ожидаю строку поиска на главном экране Wikipedia");
        try {
            WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_FIELD));
            LOGGER.info("Шаг: строка поиска найдена по resource-id");
            return search.isDisplayed();
        } catch (org.openqa.selenium.TimeoutException e) {
            LOGGER.info("Шаг: ищу строку поиска по accessibility id");
            return wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_ACCESSIBILITY)).isDisplayed();
        }
    }

    public void openSearch() {
        LOGGER.info("Шаг: открываю поиск Wikipedia");
        try {
            wait.until(ExpectedConditions.elementToBeClickable(SEARCH_FIELD)).click();
        } catch (org.openqa.selenium.TimeoutException e) {
            wait.until(ExpectedConditions.elementToBeClickable(SEARCH_ACCESSIBILITY)).click();
        }
        LOGGER.info("Шаг: экран поиска открыт");
    }
}
