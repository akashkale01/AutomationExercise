package Pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import utils.DriverFactory;

public class loginPage {

   public WebDriver driver;

    // Locators
    private By email = By.cssSelector("input[data-qa='login-email']"); 
    private By password = By.cssSelector("input[data-qa='login-password']"); 
    private By loginBtn = By.cssSelector("button[data-qa='login-button']"); 

    // Constructor
    public loginPage(WebDriver driver) {
        this.driver = driver;
    }

    // Page Actions
    public void enterUsername(String emailA) {
    	DriverFactory.initDriver().findElement(email).sendKeys(emailA);
    }

    public void enterPassword(String pass) {
    	DriverFactory.initDriver().findElement(password).sendKeys(pass);
    }

    public void clickLogin() {
    	DriverFactory.initDriver().findElement(loginBtn).click();
    }

    public void login(String emailA, String pass) {
    	WebDriverWait wait = new WebDriverWait(DriverFactory.initDriver(), Duration.ofSeconds(10));

        wait.until(ExpectedConditions.visibilityOfElementLocated(email)).sendKeys(emailA);
        wait.until(ExpectedConditions.visibilityOfElementLocated(password)).sendKeys(pass);
        wait.until(ExpectedConditions.elementToBeClickable(loginBtn)).click();      
    }
}