package ru.testautomation.mobile.tests;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import java.util.logging.Logger;
import org.testng.annotations.Test;
import ru.testautomation.logging.TestLog;
import ru.testautomation.mobile.MobileTestBase;
import ru.testautomation.mobile.pages.WikipediaArticlePage;
import ru.testautomation.mobile.pages.WikipediaHomePage;
import ru.testautomation.mobile.pages.WikipediaSearchPage;

public class WikipediaTests extends MobileTestBase {
    private static final Logger LOGGER = TestLog.getLogger(WikipediaTests.class);
    private static final String QUERY = "Alan Turing";

    @Test(groups = "mobile", description = "Главный экран Wikipedia показывает поиск")
    public void homeScreenShowsSearch() {
        LOGGER.info("Проверка: на главном экране доступна строка поиска");
        assertTrue(new WikipediaHomePage(driver).isSearchAvailable(), "Ожидалась строка поиска Wikipedia");
    }

    @Test(groups = "mobile", description = "Поиск Wikipedia возвращает статью Alan Turing")
    public void searchReturnsExpectedArticle() {
        WikipediaHomePage home = new WikipediaHomePage(driver);
        home.openSearch();
        WikipediaSearchPage search = new WikipediaSearchPage(driver);
        search.searchFor(QUERY);
        boolean found = search.resultTitles().stream()
                .anyMatch(result -> result.getText().toLowerCase().contains(QUERY.toLowerCase()));
        LOGGER.info(() -> "Проверка: результат «" + QUERY + "» найден=" + found);
        assertTrue(found, "В результатах поиска ожидалась статья " + QUERY);
    }

    @Test(groups = "mobile", description = "Из результатов поиска открывается статья Alan Turing")
    public void searchOpensExpectedArticle() {
        new WikipediaHomePage(driver).openSearch();
        WikipediaSearchPage search = new WikipediaSearchPage(driver);
        search.searchFor(QUERY);
        String resultTitle = search.openResultContaining(QUERY);
        String articleTitle = new WikipediaArticlePage(driver).title();
        LOGGER.info(() -> "Проверка: заголовок результата «" + resultTitle
                + "» сопоставляется с открытой статьёй «" + articleTitle + "»");
        assertFalse(articleTitle.isBlank(), "Заголовок открытой статьи не должен быть пустым");
        assertTrue(articleTitle.toLowerCase().contains(QUERY.toLowerCase()),
                "Ожидалась статья " + QUERY + ", фактический заголовок: " + articleTitle);
    }
}
