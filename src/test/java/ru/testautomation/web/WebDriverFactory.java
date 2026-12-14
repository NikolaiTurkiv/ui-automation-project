package ru.testautomation.web;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import ru.testautomation.config.TestConfig;

public final class WebDriverFactory {
    private WebDriverFactory() {}

    public static WebDriver create() {
        ChromeOptions options = new ChromeOptions();
        options.addArguments("--window-size=1440,1000", "--disable-notifications");
        if (TestConfig.getBoolean("web.headless", false)) options.addArguments("--headless=new");
        // Selenium Manager resolves a matching ChromeDriver automatically.
        return new ChromeDriver(options);
    }
}

