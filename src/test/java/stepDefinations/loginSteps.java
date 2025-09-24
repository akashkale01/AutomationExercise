package stepDefinations;

import io.cucumber.java.en.*;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import Pages.loginPage;
import utils.ConfigReader;
import utils.DriverFactory;
import java.util.Properties;

public class loginSteps {
	private static Logger log = LogManager.getLogger(loginSteps.class.getName());
    loginPage loginPage;
    Properties prop;
    
    public static By getLoginsuccessMessage = By.xpath("//a[contains(., 'Logged in as') and .//b[text()='Nagesh']]");
    @Given("user is on login page")
    public void user_is_on_login_page() {
   //    driver = DriverFactory.initDriver();
   //    loginPage = new loginPage(driver);
    	loginPage = new loginPage(DriverFactory.initDriver());
    }

//    @When("user enters credentials with optional excel row {int}")
//    public void user_enters_credentials_with_optional_excel_row(int rowIndex) throws IOException {
//        Excel_Utility excel = new Excel_Utility(ConfigReader.get("excelPath"), ConfigReader.get("sheetName"));
//        String username = excel.getCellData(rowIndex, 0);
//        String password = excel.getCellData(rowIndex, 1);
//
////        if (username.isEmpty()) username = ConfigReader.get("emailA");
////        if (password.isEmpty()) password = ConfigReader.get("pass");
//
//        loginPage.login(username, password);
//
//        loginPage.login(username, password);
    @When("user enters valid credentials")
    public void user_enters_valid_credentials() {
        prop = new ConfigReader().initProperties();
        loginPage.login(prop.getProperty("emailA"), prop.getProperty("pass"));
    }

    @Then("user should be redirected to the home page")
    public void user_should_be_redirected_to_home_page() throws InterruptedException {
    	Thread.sleep(3000);
    	String actualMessage = DriverFactory.initDriver().findElement(getLoginsuccessMessage).getText();
    	String expectedMessage = "Logged in as Nagesh";

    	log.info("Actual Message: " + actualMessage);
    	log.info("Expected Message: " + expectedMessage);
    	log.info("New user signed up successfully");

    	Assert.assertEquals(actualMessage, expectedMessage);

    	System.out.println("Login successful - check actual result here.");
    }  
}