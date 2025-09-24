package stepDefinations;

import org.testng.Assert;
import utils.DriverFactory;
import io.cucumber.java.en.*;
import Pages.ElementsPage;
import utils.Log;

public class Elements {

    private ElementsPage elementsPage = new ElementsPage(DriverFactory.getDriver());

    @Given("User enters full name {string}")
    public void user_enters_full_name(String name) {
        elementsPage.enterFullName(name);
    }

    @And("User enters email {string}")
    public void user_enters_email(String email) {
        elementsPage.enterEmail(email);
    }

    @And("User enters current address {string}")
    public void user_enters_current_address(String address) {
        elementsPage.enterCurrentAddress(address);
    }

    @And("User enters permanent address {string}")
    public void user_enters_permanent_address(String address) {
        elementsPage.enterPermanentAddress(address);
    }

    @When("User clicks on submit button")
    public void user_clicks_on_submit_button() throws InterruptedException {
        elementsPage.clickSubmit();
    }

    @Then("User should see details correctly displayed")
    public void user_should_see_details_correctly_displayed() {
        String expectedName = "Name:Akash Kale";
        String expectedEmail = "Email:akash@test.com";
        String expectedCurrAddr = "Current Address :Pune, India";
        String expectedPermAddr = "Permananet Address :Mumbai, India";

        Assert.assertEquals(elementsPage.getNameOutput(), expectedName);
        Assert.assertEquals(elementsPage.getEmailOutput(), expectedEmail);
        Assert.assertEquals(elementsPage.getCurrentAddressOutput(), expectedCurrAddr);
        Assert.assertEquals(elementsPage.getPermanentAddressOutput(), expectedPermAddr);

        Log.info("✅ Assertions passed. Form details displayed correctly.");
    }
}
