package lesson_10;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest {

    private WebDriver driver;
    private MtsPage mtsPage;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        mtsPage = new MtsPage(driver);
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testBlockTitle() {
        mtsPage.open();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        assertTrue(mtsPage.isBlockTitleDisplayed(), "Заголовок 'Самое нужное' не отображается");
    }

    @Test
    public void testIcons() {
        mtsPage.open();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        assertFalse(mtsPage.getIcons().isEmpty(), "Иконки услуг не найдены");
    }

    @Test
    public void testEsimTransition() {
        mtsPage.open();
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");
        mtsPage.clickEsimLink();
        assertTrue(mtsPage.isEsimUrl(), "Переход на страницу eSIM не выполнен");
    }

    @Test
    public void testSearchBezlimit() {
        mtsPage.open();
        mtsPage.closeCityBannerIfPresent();
        mtsPage.search("Безлимиты");
        assertTrue(mtsPage.isSearchResultDisplayed(), "Услуга 'Безлимит на такси за границей' не найдена");
    }
}