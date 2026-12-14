package ru.testautomation.web.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KinopoiskSearchPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By filmLinks = By.cssSelector("a[href*='/film/']");

    public KinopoiskSearchPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public List<WebElement> filmResults() {
        wait.until(ExpectedConditions.presenceOfElementLocated(filmLinks));
        return driver.findElements(filmLinks).stream()
                .filter(WebElement::isDisplayed)
                .filter(element -> !element.getText().isBlank())
                .toList();
    }

    public void openFirstFilmResult() {
        wait.until(d -> !filmResults().isEmpty());
        filmResults().get(0).click();
        wait.until(ExpectedConditions.urlContains("/film/"));
    }
}

