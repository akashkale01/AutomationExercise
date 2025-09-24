package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.Log;

public class ElementsPage {

    private WebDriver driver;

    // Locators
    private By fullNameField = By.id("userName");
    private By emailField = By.id("userEmail");
    private By currentAddressField = By.id("currentAddress");
    private By permanentAddressField = By.id("permanentAddress");
    private By submitBtn = By.id("submit");

    // Output locators
    private By nameOutput = By.id("name");
    private By emailOutput = By.id("email");
    private By currAddrOutput = By.xpath("//p[@id='currentAddress']");
    private By permAddrOutput = By.xpath("//p[@id='permanentAddress']");

    // Constructor
    public ElementsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Actions
    public void enterFullName(String name) {
        driver.findElement(fullNameField).clear();
        driver.findElement(fullNameField).sendKeys(name);
        Log.info("Entered Full Name: " + name);
    }

    public void enterEmail(String email) {
        driver.findElement(emailField).clear();
        driver.findElement(emailField).sendKeys(email);
        Log.info("Entered Email: " + email);
    }

    public void enterCurrentAddress(String address) {
        driver.findElement(currentAddressField).clear();
        driver.findElement(currentAddressField).sendKeys(address);
        Log.info("Entered Current Address: " + address);
    }

    public void enterPermanentAddress(String address) {
        driver.findElement(permanentAddressField).clear();
        driver.findElement(permanentAddressField).sendKeys(address);
        Log.info("Entered Permanent Address: " + address);
    }

    public void clickSubmit() throws InterruptedException {
    	Thread.sleep(3000);
    	WebElement submitBtn = driver.findElement(By.id("submit"));
    	((JavascriptExecutor) driver).executeScript("arguments[0].click();", submitBtn);

        Log.info("Clicked on Submit button");
    }

    // Getters
    public String getNameOutput() {
        return driver.findElement(nameOutput).getText().trim();
    }

    public String getEmailOutput() {
        return driver.findElement(emailOutput).getText().trim();
    }

    public String getCurrentAddressOutput() {
        return driver.findElement(currAddrOutput).getText().trim();
    }

    public String getPermanentAddressOutput() {
        return driver.findElement(permAddrOutput).getText().trim();
    }
}
