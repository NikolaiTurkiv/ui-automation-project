package ru.testautomation.mobile.pages;

import io.appium.java_client.android.AndroidDriver;
import java.time.Duration;
import java.util.Map;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import ru.testautomation.logging.TestLog;

public class WikipediaLanguagePage {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaLanguagePage.class);
    private static final By HOME_TAB = By.xpath(
            "//*[@text='Главная' or @content-desc='Главная' or @text='Home' or @content-desc='Home' "
                    + "or @text='Лента' or @content-desc='Лента' or @text='Explore' or @content-desc='Explore']");
    private static final By HOME_FEED = By.xpath(
            "//*[@text='Сообщество' or @text='Community' or @text='Для вас' or @text='For You']");
    private static final String LANGUAGE_CODE_XPATH =
            "//*[@text='RU' or @text='ru' or @text='EN' or @text='en' or @text='FR' or @text='fr' "
                    + "or @text='DE' or @text='de' or @text='ES' or @text='es' or @text='IT' or @text='it' "
                    + "or @text='PT' or @text='pt' or @text='JA' or @text='ja' or @text='ZH' or @text='zh' "
                    + "or @content-desc='RU' or @content-desc='ru' or @content-desc='EN' or @content-desc='en']";
    private static final By LANGUAGE_CODE = By.xpath(LANGUAGE_CODE_XPATH);
    private static final By HOME_LANGUAGE_BUTTON = By.xpath(
            LANGUAGE_CODE_XPATH + "/ancestor-or-self::*[@clickable='true'][1]");
    private static final By EDIT_LANGUAGES = By.xpath(
            "//*[@text='Изменить языки' or @text='Добавить или изменить языки' "
                    + "or @text='Edit languages' or @text='Add or edit languages']");
    private static final By ADD_LANGUAGE = By.xpath(
            "//*[@text='Добавить язык' or @text='Добавить языки' or @text='Add language' or @text='Add languages']");
    private static final By OPEN_LANGUAGE_SEARCH = By.xpath(
            "//*[@content-desc='Поиск' or @content-desc='Search' or @text='Поиск' or @text='Search']");
    private static final By LANGUAGE_SEARCH = By.xpath(
            "//*[@resource-id='org.wikipedia:id/search_src_text' or self::android.widget.EditText "
                    + "or self::android.widget.AutoCompleteTextView]");
    private static final By ENGLISH_ROW = By.xpath(
            "//*[@text='English' or @content-desc='English']/ancestor-or-self::*[@clickable='true'][1]");
    private final AndroidDriver driver;
    private final WebDriverWait wait;

    public WikipediaLanguagePage(AndroidDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(20));
    }

    public String addEnglishAndSelectFromHome() {
        openHomeFeed();
        String currentCode = currentLanguageCode();
        if ("EN".equalsIgnoreCase(currentCode)) {
            LOGGER.info("Шаг: на домашней ленте уже выбран English");
            return "English";
        }

        LOGGER.info("Шаг: нажимаю кнопку языка в правом верхнем углу домашней ленты");
        clickTopRightLanguageButton();
        WebElement english = firstVisible(ENGLISH_ROW);
        if (english != null) {
            LOGGER.info("Шаг: English уже есть в списке, выбираю его на домашней ленте");
            english.click();
            return waitForEnglishOnHome();
        }

        LOGGER.info("Шаг: открываю «Изменить языки» из переключателя домашней ленты");
        wait.until(ExpectedConditions.elementToBeClickable(EDIT_LANGUAGES)).click();
        LOGGER.info("Шаг: нажимаю «Добавить язык»");
        wait.until(ExpectedConditions.elementToBeClickable(ADD_LANGUAGE)).click();
        LOGGER.info("Шаг: открываю поиск языков кнопкой с лупой");
        wait.until(ExpectedConditions.elementToBeClickable(OPEN_LANGUAGE_SEARCH)).click();
        WebElement search = wait.until(ExpectedConditions.visibilityOfElementLocated(LANGUAGE_SEARCH));
        LOGGER.info("Шаг: ищу English");
        search.click();
        search.clear();
        driver.executeScript("mobile: type", Map.of("text", "English"));
        english = wait.until(ExpectedConditions.elementToBeClickable(ENGLISH_ROW));
        LOGGER.info("Шаг: выбираю English для добавления");
        english.click();

        returnToHomeFeed();
        LOGGER.info("Шаг: снова нажимаю кнопку языков в правом верхнем углу домашней ленты");
        clickTopRightLanguageButton();
        english = wait.until(ExpectedConditions.elementToBeClickable(ENGLISH_ROW));
        LOGGER.info("Шаг: переключаю домашнюю ленту на English");
        english.click();
        return waitForEnglishOnHome();
    }

    private void openHomeFeed() {
        if (firstVisible(HOME_FEED) != null) {
            return;
        }
        LOGGER.info("Шаг: открываю вкладку «Главная» Wikipedia");
        wait.until(ExpectedConditions.elementToBeClickable(HOME_TAB)).click();
        wait.until(driver -> firstVisible(HOME_FEED) != null);
    }

    private void returnToHomeFeed() {
        for (int step = 1; step <= 5 && firstVisible(HOME_FEED) == null; step++) {
            LOGGER.info("Шаг: возвращаюсь на главный экран, переход назад " + step);
            driver.navigate().back();
        }
        if (firstVisible(HOME_FEED) == null) {
            LOGGER.info("Шаг: перехожу на вкладку «Главная»");
            wait.until(ExpectedConditions.elementToBeClickable(HOME_TAB)).click();
        }
        wait.until(driver -> firstVisible(HOME_FEED) != null);
    }

    private void clickTopRightLanguageButton() {
        LOGGER.info("Шаг: нажимаю кликабельную кнопку с кодом языка RU в правом верхнем углу");
        wait.until(ExpectedConditions.elementToBeClickable(HOME_LANGUAGE_BUTTON)).click();
    }

    private String waitForEnglishOnHome() {
        String code = wait.until(d -> "EN".equalsIgnoreCase(currentLanguageCode()) ? "EN" : null);
        LOGGER.info(() -> "Шаг: на домашней ленте выбран язык " + code);
        return "English";
    }

    private String currentLanguageCode() {
        WebElement code = firstVisible(LANGUAGE_CODE);
        return code == null ? "" : code.getText().trim();
    }

    private WebElement firstVisible(By locator) {
        return driver.findElements(locator).stream()
                .filter(WebElement::isDisplayed)
                .findFirst()
                .orElse(null);
    }
}
