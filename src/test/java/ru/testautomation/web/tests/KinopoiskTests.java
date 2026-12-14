package ru.testautomation.web.tests;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;
import ru.testautomation.web.WebTestBase;
import ru.testautomation.web.pages.KinopoiskFilmPage;
import ru.testautomation.web.pages.KinopoiskHomePage;
import ru.testautomation.web.pages.KinopoiskSearchPage;

public class KinopoiskTests extends WebTestBase {
    private static final String QUERY = "Интерстеллар";

    @Test(groups = "web", description = "Главная страница показывает поле поиска")
    public void homePageShowsSearch() {
        assertTrue(new KinopoiskHomePage(driver).isSearchVisible(), "Поле поиска должно быть видно");
    }

    @Test(groups = "web", description = "Поиск возвращает карточки фильмов")
    public void searchReturnsFilmResults() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        assertFalse(new KinopoiskSearchPage(driver).filmResults().isEmpty(), "Ожидались результаты фильмов");
    }

    @Test(groups = "web", description = "Из результатов можно открыть карточку фильма")
    public void searchResultOpensFilmCard() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        new KinopoiskSearchPage(driver).openFirstFilmResult();
        assertFalse(new KinopoiskFilmPage(driver).title().isBlank(), "У карточки должен быть заголовок");
    }

    @Test(groups = "web", description = "Карточка фильма показывает информацию о рейтинге")
    public void filmCardShowsRatingInformation() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        new KinopoiskSearchPage(driver).openFirstFilmResult();
        assertTrue(new KinopoiskFilmPage(driver).hasFilmInformation(),
                "На карточке ожидается информация о фильме");
    }
}

