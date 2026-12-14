package ru.testautomation.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import ru.testautomation.config.TestConfig;

public abstract class WebTestBase {
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void startBrowser() {
        driver = WebDriverFactory.create();
        driver.get(TestConfig.get("web.baseUrl", "https://www.kinopoisk.ru/"));
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser() {
        if (driver != null) driver.quit();
    }
}

