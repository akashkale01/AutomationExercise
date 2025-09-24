package stepDefinations;

import Pages.RegistrationPage;

import io.cucumber.java.en.Given;
import utils.Excel_Utility;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.testng.Assert;

import java.io.IOException;

public class RegistrationStepsDef {

    private static final Logger log = LogManager.getLogger(RegistrationStepsDef.class);
    private RegistrationPage page = new RegistrationPage();

    @Given("User fills registration form from Excel")
    public void fillFormFromExcel() throws IOException {
        Object[][] users = Excel_Utility.getExcelData("src/test/resources/TestData/TestData.xlsx", "Sheet1");
    

        for (Object[] user : users) {
            String fullName = user[0].toString();
            String email = user[1].toString();

            log.info("----- Executing test for: {} -----", fullName);

            // Fill form using Page Object
            page.enterFullName(fullName);
            page.enterEmail(email);
            page.clickSubmit();

            // Validations
            try {
                Assert.assertTrue(page.getOutputName().contains(fullName), "Full Name mismatch!");
                Assert.assertTrue(page.getOutputEmail().contains(email), "Email mismatch!");
                log.info("✅ Test passed for: {}", fullName);
            } catch (AssertionError e) {
                log.error("❌ Test failed for: {}. Reason: {}", fullName, e.getMessage());
                throw e; // re-throw to fail the test
            }
        }
    }
}
