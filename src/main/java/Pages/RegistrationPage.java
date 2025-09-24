package Pages;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import utils.DriverFactory;

public class RegistrationPage {

    private WebDriver driver;

    public RegistrationPage() {
        this.driver = DriverFactory.getDriver(); // driver obtained from factory, not new
    }

    // locators
    private By fullNameField = By.id("userName");
    private By emailField = By.id("userEmail");
    private By submitBtn = By.id("submit");
    private By outputName = By.id("name");
    private By outputEmail = By.id("email");

    // actions
    public void enterFullName(String name) { driver.findElement(fullNameField).clear(); driver.findElement(fullNameField).sendKeys(name);}
    public void enterEmail(String email) { driver.findElement(emailField).clear(); driver.findElement(emailField).sendKeys(email);}
    public void clickSubmit() {  WebElement submitBtn = driver.findElement(By.id("submit"));
    JavascriptExecutor js = (JavascriptExecutor) driver;
    js.executeScript("arguments[0].scrollIntoView(true);", submitBtn);
    js.executeScript("arguments[0].click();", submitBtn);}
    public String getOutputName() { return driver.findElement(outputName).getText(); }
    public String getOutputEmail() { return driver.findElement(outputEmail).getText(); }
}
