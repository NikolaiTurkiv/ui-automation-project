package ru.testautomation.mobile.tests;

import static org.testng.Assert.assertTrue;

import java.util.logging.Logger;
import org.testng.annotations.Test;
import ru.testautomation.logging.TestLog;
import ru.testautomation.mobile.MobileTestBase;
import ru.testautomation.mobile.pages.WikipediaArticlePage;
import ru.testautomation.mobile.pages.WikipediaHomePage;
import ru.testautomation.mobile.pages.WikipediaLanguagePage;
import ru.testautomation.mobile.pages.WikipediaSearchPage;

public class WikipediaTests extends MobileTestBase {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaTests.class);
    private static final String QUERY = "индийский марабу";

    @Test(groups = "mobile", description = "Главный экран Wikipedia показывает поиск")
    public void homeScreenShowsSearch() {
        LOGGER.info("Проверка: на главном экране доступна строка поиска");
        assertTrue(new WikipediaHomePage(driver).isSearchAvailable(), "Ожидалась строка поиска Wikipedia");
    }

    @Test(groups = "mobile", description = "Поиск индийского марабу открывает первую найденную статью")
    public void searchForMarabouOpensFirstResult() {
        new WikipediaHomePage(driver).openSearch();
        WikipediaSearchPage search = new WikipediaSearchPage(driver);
        search.searchFor(QUERY);
        String resultTitle = search.openFirstResult();
        new WikipediaArticlePage(driver).waitUntilOpened();
        LOGGER.info(() -> "Проверка: первая найденная статья «" + resultTitle + "» открыта");
    }

    @Test(groups = "mobile", description = "English добавлен и выбран в домашней ленте")
    public void addEnglishAndSelectFromHomeFeed() {
        String language = new WikipediaLanguagePage(driver).addEnglishAndSelectFromHome();
        assertTrue("English".equalsIgnoreCase(language), "Ожидался выбранный язык English");
    }
}
