package Pages;

import java.time.Duration;

import org.apache.xmlbeans.impl.xb.xsdschema.ListDocument.List;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class ProductsPage {

    private WebDriver driver;
    private WebDriverWait wait;

    private By allProductsHeader = By.xpath("//h2[text()='All Products']");
    private By productList = By.className("brands_products");
    private By firstViewProduct = By.xpath("//a[@href='/product_details/2']");
    private By productInfo = By.className("product-information");
    private By productsButton = By.xpath("//a[@href='/products']");

    // ✅ Constructor - initializes both driver and wait
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
    }

    // ✅ Product button click with wait
    public void clickOnProducts() {
        try {
            wait.until(ExpectedConditions.elementToBeClickable(productsButton)).click();
            System.out.println("✅ Clicked on Products button successfully.");
        } catch (Exception e) {
            System.err.println("❌ Failed to click on the Products button.");
            e.printStackTrace();
        }
    }

    // ✅ Confirm you are on All Products page
    public boolean isAllProductsPageVisible(String expectedHeaderText) {
        try {
        	WebElement element = driver.findElement(By.xpath("//h2[text()='All Products']"));
        	((JavascriptExecutor) driver).executeScript("arguments[0].scrollIntoView(true);", element);
            return element.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }




    // ✅ Confirm product list is visible
    public boolean isProductListVisible() {
        return driver.findElement(productList).isDisplayed();
    }

    // ✅ Click on the first product's "View Product"
    public void clickFirstProductView() {
        driver.findElement(firstViewProduct).click();
    }

    // ✅ Check product detail visibility
    public boolean isProductDetailVisible() {
        return driver.findElement(productInfo).isDisplayed();
    }

    // ✅ Check for key details inside product info
    public boolean areAllDetailsPresent() {
        String text = driver.findElement(productInfo).getText();
        return text.contains("Availability") &&
               text.contains("Condition") &&
               text.contains("Brand");
    }
}
