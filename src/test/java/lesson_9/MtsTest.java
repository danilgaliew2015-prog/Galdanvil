package lesson_9;

import org.junit.jupiter.api.AfterEach;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.Keys;

import java.time.Duration;
import java.util.List;

import static org.junit.jupiter.api.Assertions.*;

public class MtsTest {

    private WebDriver driver;
    private WebDriverWait wait;

    @BeforeEach
    public void setUp() {
        driver = new ChromeDriver();
        driver.manage().window().maximize();
        wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    @AfterEach
    public void tearDown() {
        if (driver != null) {
            driver.quit();
        }
    }

    @Test
    public void testBlockTitle() {
        driver.get("https://mts.ru");

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Самое нужное')]")));

        assertTrue(title.isDisplayed(), "Заголовок 'Самое нужное' не отображается");
    }

    @Test
    public void testIcons() {
        driver.get("https://mts.ru");
        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

        wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Самое нужное')]")));

        List<WebElement> icons = driver.findElements(
                By.xpath("//*[@id=\"category-1512579\"]/mts-universal-categories-widget/mm-web-master-section/div/div[3]/div/mm-web-universal-container/div/mm-web-categories/section/div[2]/mm-web-horizontal-scroll/mm-web-category-section/section/div[1]/mm-web-category-cell/div/div[1]/mm-web-category-card/mm-web-optional-link/div/h4"));

        assertFalse(icons.isEmpty(), "Иконки услуг не найдены");
    }

    @Test
    public void testEsimTransition() {
        driver.get("https://mts.ru");

        ((JavascriptExecutor) driver).executeScript("window.scrollTo(0, document.body.scrollHeight);");

        WebElement esimLink = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//a[contains(normalize-space(.), 'Перейти на eSIM')]")));

        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", esimLink);

        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", esimLink);

        wait.until(ExpectedConditions.urlContains("esim"));
        assertTrue(driver.getCurrentUrl().contains("esim"), "Переход на страницу eSIM не выполнен");
    }

    @Test
    public void testSearchBezlimit() {
        driver.get("https://mts.ru");

               try {
            WebElement confirmCity = wait.until(ExpectedConditions.elementToBeClickable(
                    By.xpath("//button[contains(text(), 'ДА, ВЕРНО')]")));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirmCity);
        } catch (Exception e) {
            System.out.println("Баннер с городом не появился");
        }

        WebElement searchBtn = wait.until(ExpectedConditions.presenceOfElementLocated(
                By.xpath("//div[contains(@class, 'header-search__btn')]")));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", searchBtn);

        WebElement searchInput = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//textarea[@name='mm-web-search-modal-header-input']")));

        searchInput.sendKeys("Безлимиты");
        searchInput.sendKeys(Keys.ENTER);

           WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(
                By.xpath("//*[contains(text(), 'Безлимит на такси за границей')]")));
        assertTrue(result.isDisplayed(), "Услуга 'Безлимит на такси за границей' не найдена");
    }
}
