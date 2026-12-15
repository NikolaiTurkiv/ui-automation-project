package ru.testautomation.web.pages;

import java.time.Duration;
import java.util.List;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.util.logging.Logger;
import ru.testautomation.logging.TestLog;

public class KinopoiskFilmPage {
    private static final Logger LOGGER = TestLog.getLogger(KinopoiskFilmPage.class);
    private final WebDriver driver;
    private final WebDriverWait wait;
    private final By headings = By.cssSelector("h1");
    private final By filmMetadata = By.cssSelector("[class*='rating'], [class*='ratingValue'], [data-tid*='rating']");

    public KinopoiskFilmPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String title() {
        LOGGER.info("Шаг: ожидаю заголовок карточки фильма");
        List<WebElement> visibleHeadings = wait.until(d -> {
            List<WebElement> found = d.findElements(headings).stream().filter(WebElement::isDisplayed).toList();
            return found.isEmpty() ? null : found;
        });
        String title = visibleHeadings.get(0).getText().trim();
        LOGGER.info(() -> "Шаг: заголовок карточки — «" + title + "»");
        return title;
    }

    public boolean hasFilmInformation() {
        LOGGER.info("Шаг: ожидаю отображение рейтинга или информации о фильме");
        boolean present = wait.until(d -> d.findElements(filmMetadata).stream()
                .anyMatch(element -> element.isDisplayed() && !element.getText().isBlank()));
        LOGGER.info(() -> "Шаг: информация о фильме " + (present ? "отображается" : "не найдена"));
        return present;
    }
}

