package ru.testautomation.web;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.ITestResult;
import java.lang.reflect.Method;
import java.util.logging.Level;
import java.util.logging.Logger;
import ru.testautomation.config.TestConfig;
import ru.testautomation.logging.TestLog;

public abstract class WebTestBase {
    private static final Logger LOGGER = TestLog.getLogger(WebTestBase.class);
    protected WebDriver driver;

    @BeforeMethod(alwaysRun = true)
    public void startBrowser(Method testMethod) {
        LOGGER.info(() -> "========== НАЧАЛО ТЕСТА: " + testMethod.getName() + " ==========");
        driver = WebDriverFactory.create();
        String baseUrl = TestConfig.get("web.baseUrl", "https://www.kinopoisk.ru/");
        LOGGER.info(() -> "Шаг: открываю страницу " + baseUrl);
        driver.get(baseUrl);
        LOGGER.info(() -> "Шаг: страница загружена; URL=" + driver.getCurrentUrl()
                + ", title=" + driver.getTitle());
    }

    @AfterMethod(alwaysRun = true)
    public void closeBrowser(ITestResult result) {
        String outcome = result.isSuccess() ? "УСПЕХ" : "ОШИБКА";
        LOGGER.info(() -> "========== РЕЗУЛЬТАТ ТЕСТА: " + result.getName() + " — " + outcome + " ==========");
        if (result.getThrowable() != null) {
            LOGGER.log(Level.SEVERE, "Причина падения теста " + result.getName(), result.getThrowable());
        }
        if (driver != null) {
            try {
                LOGGER.info(() -> "Шаг: закрываю Chrome; последний URL=" + driver.getCurrentUrl());
                driver.quit();
                LOGGER.info("Шаг: Chrome закрыт");
            } catch (RuntimeException e) {
                LOGGER.log(Level.WARNING, "Ошибка при закрытии Chrome", e);
            }
        }
    }
}

