package ru.testautomation.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import java.util.logging.Level;
import java.util.logging.Logger;
import ru.testautomation.config.TestConfig;
import ru.testautomation.logging.TestLog;

public final class WebDriverFactory {
    private static final Logger LOGGER = TestLog.getLogger(WebDriverFactory.class);

    private WebDriverFactory() {}

    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000", "--disable-notifications");
        boolean headless = TestConfig.getBoolean("web.headless", false);
        if (headless) options.addArguments("--headless=new");

        LOGGER.info(() -> "Шаг: запускаю Chrome (headless=" + headless + ")");
        try {
            // Selenium Manager resolves a matching ChromeDriver automatically.
            ChromeDriver driver = new ChromeDriver(options);
            LOGGER.info(() -> "Шаг: Chrome запущен, версия браузера: "
                    + driver.getCapabilities().getBrowserVersion());
            return driver;
        } catch (RuntimeException e) {
            LOGGER.log(Level.SEVERE, "Ошибка при запуске ChromeDriver", e);
            throw e;
        }
    }
}

