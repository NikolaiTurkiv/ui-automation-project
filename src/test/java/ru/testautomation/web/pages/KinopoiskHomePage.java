package ru.testautomation.web.pages;

import java.time.Duration;
import org.openqa.selenium.By;
import org.openqa.selenium.Keys;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KinopoiskHomePage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By searchInput = By.cssSelector(
            "input[placeholder*='Фильмы'], input[aria-label*='Фильмы'], input[placeholder*='сериалы']");

    public KinopoiskHomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public boolean isSearchVisible() {
        return wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput)).isDisplayed();
    }

    public void searchFor(String query) {
        WebElement input = wait.until(ExpectedConditions.elementToBeClickable(searchInput));
        input.sendKeys(query, Keys.ENTER);
    }
}

