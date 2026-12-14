package ru.testautomation.web.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;

public class KinopoiskFilmPage {
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By headings = By.cssSelector("h1");
    private final By filmMetadata = By.cssSelector("[class*='rating'], [class*='ratingValue'], [data-tid*='rating']");

    public KinopoiskFilmPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String title() {
        List<WebElement> visibleHeadings = wait.until(d -> {
            List<WebElement> found = d.findElements(headings).stream().filter(WebElement::isDisplayed).toList();
            return found.isEmpty() ? null : found;
        });
        return visibleHeadings.get(0).getText().trim();
    }

    public boolean hasFilmInformation() {
        return wait.until(d -> d.findElements(filmMetadata).stream()
                .anyMatch(element -> element.isDisplayed() && !element.getText().isBlank()));
    }
}

