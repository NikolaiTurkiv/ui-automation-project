package ru.testautomation.mobile;

import io.appium.java_client.android.AndroidDriver;
import io.appium.java_client.android.options.UiAutomator2Options;
import java.lang.reflect.Method;
import java.net.MalformedURLException;
import java.net.URL;
import java.time.Duration;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.testautomation.config.TestConfig;
import ru.testautomation.logging.TestLog;

public abstract class MobileTestBase {
    private static final Logger LOGGER = TestLog.getLogger(MobileTestBase.class);
    protected AndroidDriver driver;
    private static final By ONBOARDING_SKIP = By.xpath(
            "//*[@text='Пропустить' or @content-desc='Пропустить' or @text='Skip' or @content-desc='Skip']");
    private static final By ONBOARDING_FORWARD = By.xpath(
            "//*[@text='Вперёд' or @content-desc='Вперёд' or @text='Forward' or @content-desc='Forward']");
    private static final By ONBOARDING_NEXT = By.xpath(
            "//*[@text='Далее' or @content-desc='Далее' or @text='Next' or @content-desc='Next']");
    private static final By CLOSE_PROMPT = By.xpath(
            "//*[@text='Закрыть' or @content-desc='Закрыть' or @text='Close' or @content-desc='Close']");

    @BeforeMethod(alwaysRun = true)
    public void startApp(Method testMethod) throws MalformedURLException {
        LOGGER.info(() -> "========== НАЧАЛО МОБИЛЬНОГО ТЕСТА: " + testMethod.getName() + " ==========");
        String serverUrl = TestConfig.get("appium.serverUrl", "http://127.0.0.1:4723");
        String deviceName = TestConfig.get("android.deviceName", "Android Emulator");
        String appPath = TestConfig.get("android.app", "");
        LOGGER.info(() -> "Шаг: подключаюсь к Appium " + serverUrl + ", устройство: " + deviceName);

        UiAutomator2Options options = new UiAutomator2Options()
                .setDeviceName(deviceName)
                .setAppPackage(TestConfig.get("android.appPackage", "org.wikipedia"))
                .setAppActivity(TestConfig.get("android.appActivity", "org.wikipedia.main.MainActivity"))
                .setNoReset(true)
                .setAutoGrantPermissions(true);
        String udid = TestConfig.get("android.udid", "");
        if (!udid.isBlank()) options.setUdid(udid);
        if (!appPath.isBlank()) options.setApp(appPath);

        try {
            driver = new AndroidDriver(new URL(serverUrl), options);
            driver.manage().timeouts().implicitlyWait(Duration.ZERO);
            LOGGER.info("Шаг: сессия Appium создана, Wikipedia запущена");
            dismissOnboardingIfPresent();
        } catch (RuntimeException e) {
            LOGGER.log(Level.SEVERE, "Не удалось запустить Wikipedia через Appium", e);
            throw e;
        }
    }

    private void dismissOnboardingIfPresent() {
        for (int step = 1; step <= 10; step++) {
            String activity = driver.currentActivity();
            boolean onboardingActivity = activity != null && activity.toLowerCase().contains("onboarding");
            WebElement action;

            if (onboardingActivity) {
                action = firstVisible(ONBOARDING_SKIP);
                if (action == null) action = firstVisible(ONBOARDING_FORWARD);
                if (action == null) action = firstVisible(ONBOARDING_NEXT);
                if (action == null) {
                    LOGGER.warning("Wikipedia находится в онбординге, но кнопка продолжения не найдена. Activity=" + activity);
                    return;
                }
                LOGGER.info("Шаг: прохожу экран онбординга " + step + ", activity=" + activity);
            } else {
                action = firstVisible(CLOSE_PROMPT);
                if (action == null) {
                    LOGGER.info("Шаг: онбординг и стартовые промо-окна закрыты");
                    return;
                }
                LOGGER.info("Шаг: закрываю стартовое промо-окно Wikipedia");
            }
            action.click();
        }
        LOGGER.warning("Достигнут лимит экранов онбординга/промо Wikipedia");
    }

    private WebElement firstVisible(By locator) {
        return driver.findElements(locator).stream().filter(WebElement::isDisplayed).findFirst().orElse(null);
    }

    protected void logTestResult(ITestResult result) {
        String outcome = result.isSuccess() ? "УСПЕХ" : "ОШИБКА";
        LOGGER.info(() -> "========== РЕЗУЛЬТАТ МОБИЛЬНОГО ТЕСТА: " + result.getName()
                + " — " + outcome + " ==========");
        if (result.getThrowable() != null) {
            LOGGER.log(Level.SEVERE, "Причина падения теста " + result.getName(), result.getThrowable());
        }
    }

    @AfterMethod(alwaysRun = true)
    public void closeApp(ITestResult result) {
        logTestResult(result);
        if (driver != null) {
            try {
                LOGGER.info("Шаг: закрываю сессию Appium");
                driver.quit();
                LOGGER.info("Шаг: сессия Appium закрыта");
            } catch (RuntimeException e) {
                LOGGER.log(Level.WARNING, "Ошибка при закрытии сессии Appium", e);
            }
        }
    }
}
