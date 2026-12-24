package lesson_10;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class MtsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    // Локаторы
    private By blockTitle = By.xpath("//*[contains(text(), 'Самое нужное')]");
    private By icons = By.xpath("//*[@id='category-1512579']/mts-universal-categories-widget/mm-web-master-section/div/div[3]/div/mm-web-universal-container/div/mm-web-categories/section/div[2]/mm-web-horizontal-scroll/mm-web-category-section/section/div[1]/mm-web-category-cell/div/div[1]/mm-web-category-card/mm-web-optional-link/div/mm-web-image");
    private By esimLink = By.xpath("/html/body/mts-root/div[1]/div/mts-widget-zone/mts-layout-footer/section/mts-footer/div/mts-footer-columns/div/div[1]/div[9]/mts-footer-columns-subcategory/ul/li[9]/div/a");
    private By searchBtn = By.xpath("//div[contains(@class, 'header-search__btn')]");
    private By searchInput = By.xpath("//textarea[@name='mm-web-search-modal-header-input']");
    private By searchResult = By.xpath("//*[contains(text(), 'Безлимит на такси за границей')]");
    private By confirmCityBtn = By.xpath("//button[contains(text(), 'ДА, ВЕРНО')]");

    public MtsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    public void open() {
        driver.get("https://mts.ru");
    }

    public void closeCityBannerIfPresent() {
        try {
            WebElement confirm = wait.until(ExpectedConditions.elementToBeClickable(confirmCityBtn));
            ((JavascriptExecutor) driver).executeScript("arguments[0].click();", confirm);
        } catch (Exception e) {
            System.out.println("Баннер с городом не появился");
        }
    }

    public boolean isBlockTitleDisplayed() {
        WebElement title = wait.until(ExpectedConditions.visibilityOfElementLocated(blockTitle));
        return title.isDisplayed();
    }

    public List<WebElement> getIcons() {
        return driver.findElements(icons);
    }

    public void clickEsimLink() {
        closeCityBannerIfPresent();

        WebElement link = wait.until(ExpectedConditions.presenceOfElementLocated(esimLink));
        ((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", link);
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", link);
        System.out.println("URL после клика: " + driver.getCurrentUrl());
    }

    public boolean isEsimUrl() {
        wait.until(ExpectedConditions.urlContains("sim-to-esim"));
        return driver.getCurrentUrl().contains("sim-to-esim");
    }

    public void search(String query) {
        WebElement btn = wait.until(ExpectedConditions.presenceOfElementLocated(searchBtn));
        ((JavascriptExecutor) driver).executeScript("arguments[0].click();", btn);

        WebElement input = wait.until(ExpectedConditions.visibilityOfElementLocated(searchInput));
        input.sendKeys(query);
        input.sendKeys(org.openqa.selenium.Keys.ENTER);
    }

    public boolean isSearchResultDisplayed() {
        WebElement result = wait.until(ExpectedConditions.visibilityOfElementLocated(searchResult));
        return result.isDisplayed();
    }
}