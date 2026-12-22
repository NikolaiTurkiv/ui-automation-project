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
    private static final By ARTICLE_CONTENT = By.className("android.webkit.WebView");
    private final WebDriverWait wait;

    public WikipediaArticlePage(AndroidDriver driver) {
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(25));
    }

    public void waitUntilOpened() {
        LOGGER.info("Шаг: ожидаю содержимое открытой статьи");
        WebElement article = wait.until(ExpectedConditions.visibilityOfElementLocated(ARTICLE_CONTENT));
        LOGGER.info(() -> "Шаг: содержимое статьи открыто, WebView отображается=" + article.isDisplayed());
    }
}
