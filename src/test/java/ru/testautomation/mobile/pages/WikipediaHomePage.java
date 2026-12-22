package ru.testautomation.mobile.pages;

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
    private static final By SEARCH_TAB = By.xpath("(//*[@text='Поиск' or @text='Search'])[last()]");
    private static final By SEARCH_CARD = By.id("org.wikipedia:id/search_card");
    private static final By SEARCH_CONTAINER = By.id("org.wikipedia:id/search_container");
    private static final By SEARCH_INPUT = By.id("org.wikipedia:id/search_src_text");
    private static final By CLOSE_SEARCH_PROMPT = By.xpath(
            "//*[@text='Закрыть' or @content-desc='Закрыть' or @text='Close' or @content-desc='Close']");
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaHomePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public boolean isSearchAvailable() {
        LOGGER.info("Шаг: перехожу во вкладку поиска Wikipedia");
        openSearchTabIfNeeded();
        boolean available = firstVisible(SEARCH_CARD) != null
                || firstVisible(SEARCH_CONTAINER) != null
                || firstVisible(SEARCH_INPUT) != null;
        LOGGER.info(() -> "Шаг: поиск " + (available ? "доступен" : "не найден"));
        return available;
    }

    public void openSearch() {
        if (firstVisible(SEARCH_INPUT) != null) {
            LOGGER.info("Шаг: поле ввода поиска уже открыто");
            return;
        }
        openSearchTabIfNeeded();

        WebElement promptClose = firstVisible(CLOSE_SEARCH_PROMPT);
        if (promptClose != null) {
            LOGGER.info("Шаг: закрываю подсказку на вкладке поиска");
            promptClose.click();
        }

        WebElement searchCard = wait.until(driver -> {
            WebElement card = firstVisible(SEARCH_CARD);
            return card != null ? card : firstVisible(SEARCH_CONTAINER);
        });
        LOGGER.info("Шаг: открываю карточку поиска Wikipedia");
        searchCard.click();
        wait.until(ExpectedConditions.visibilityOfElementLocated(SEARCH_INPUT));
        LOGGER.info("Шаг: поле ввода поиска открыто");
    }

    private void openSearchTabIfNeeded() {
        if (firstVisible(SEARCH_CARD) != null || firstVisible(SEARCH_CONTAINER) != null
                || firstVisible(SEARCH_INPUT) != null) {
            return;
        }
        LOGGER.info("Шаг: нажимаю вкладку «Поиск»");
        wait.until(ExpectedConditions.elementToBeClickable(SEARCH_TAB)).click();
        wait.until(driver -> firstVisible(SEARCH_CARD) != null || firstVisible(SEARCH_CONTAINER) != null
                || firstVisible(SEARCH_INPUT) != null);
    }

    private WebElement firstVisible(By locator) {
        return driver.findElements(locator).stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
    }
}
