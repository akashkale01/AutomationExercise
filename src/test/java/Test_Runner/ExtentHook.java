package Test_Runner;

import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import reports.ExtentReportManager;

public class ExtentHook {
    @Before
    public void startReport(Scenario scenario) {
        ExtentReportManager.createTest(scenario.getName())
            .info("Scenario Started: " + scenario.getName());
    }

    @After
    public void endReport(Scenario scenario) {
        if (scenario.isFailed()) {
            ExtentReportManager.getTest().fail("❌ Failed: " + scenario.getName());
        } else {
            ExtentReportManager.getTest().pass("✅ Passed: " + scenario.getName());
        }
        ExtentReportManager.flush();
    }
}