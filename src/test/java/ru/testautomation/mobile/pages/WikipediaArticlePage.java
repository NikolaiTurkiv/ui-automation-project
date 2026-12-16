package ru.testautomation.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testautomation.logging.TestLog;

public class WikipediaArticlePage {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaArticlePage.class);
    private static final By ARTICLE_TITLE = By.id("org.wikipedia:id/view_page_title_text");
    private final WebDriverWait wait;

    public WikipediaArticlePage(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public String title() {
        LOGGER.info("Шаг: ожидаю заголовок открытой статьи");
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_TITLE));
        String value = title.getText().trim();
        LOGGER.info(() -> "Шаг: заголовок статьи — «" + value + "»");
        return value;
    }
}
