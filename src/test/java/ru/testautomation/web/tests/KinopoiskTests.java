package ru.testautomation.web.tests;

import static org.testng.Assert.assertFalse;
import static org.testng.Assert.assertTrue;

import org.testng.annotations.Test;
import java.util.logging.Logger;
import ru.testautomation.logging.TestLog;
import ru.testautomation.web.WebTestBase;
import ru.testautomation.web.pages.KinopoiskFilmPage;
import ru.testautomation.web.pages.KinopoiskHomePage;
import ru.testautomation.web.pages.KinopoiskSearchPage;

public class KinopoiskTests extends WebTestBase {
    private static final Logger LOGGER = TestLog.getLogger(KinopoiskTests.class);
    private static final String QUERY = "Интерстеллар";

    @Test(groups = "web", description = "Главная страница показывает поле поиска")
    public void homePageShowsSearch() {
        LOGGER.info("Шаг проверки: на главной странице должно отображаться поле поиска");
        boolean visible = new KinopoiskHomePage(driver).isSearchVisible();
        assertTrue(visible, "Поле поиска должно быть видно");
        LOGGER.info("Шаг проверки завершён успешно");
    }

    @Test(groups = "web", description = "Поиск возвращает карточки фильмов")
    public void searchReturnsFilmResults() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        int resultCount = new KinopoiskSearchPage(driver).filmResults().size();
        LOGGER.info(() -> "Шаг проверки: результатов поиска найдено " + resultCount);
        assertFalse(resultCount == 0, "Ожидались результаты фильмов");
        LOGGER.info("Шаг проверки завершён успешно");
    }

    @Test(groups = "web", description = "Из результатов можно открыть карточку фильма")
    public void searchResultOpensFilmCard() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        new KinopoiskSearchPage(driver).openFirstFilmResult();
        String title = new KinopoiskFilmPage(driver).title();
        LOGGER.info(() -> "Шаг проверки: заголовок фильма не пустой; значение «" + title + "»");
        assertFalse(title.isBlank(), "У карточки должен быть заголовок");
        LOGGER.info("Шаг проверки завершён успешно");
    }

    @Test(groups = "web", description = "Карточка фильма показывает информацию о рейтинге")
    public void filmCardShowsRatingInformation() {
        new KinopoiskHomePage(driver).searchFor(QUERY);
        new KinopoiskSearchPage(driver).openFirstFilmResult();
        boolean informationVisible = new KinopoiskFilmPage(driver).hasFilmInformation();
        LOGGER.info(() -> "Шаг проверки: данные рейтинга/фильма видны=" + informationVisible);
        assertTrue(informationVisible, "На карточке ожидается информация о фильме");
        LOGGER.info("Шаг проверки завершён успешно");
    }
}

