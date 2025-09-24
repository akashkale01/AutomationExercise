package stepDefinations;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import io.cucumber.java.Before;
import io.cucumber.java.After;
import io.cucumber.java.AfterStep;
import io.cucumber.java.Scenario;
import io.cucumber.plugin.event.PickleStepTestStep;
import io.cucumber.plugin.event.TestStep;
import utils.DriverFactory;
import utils.ScreenShotUtil;
import reports.ExtentManager;
import reports.ExtentReportManager;

public class Hooks {

	private static ExtentReports extent;
	private static ThreadLocal<ExtentTest> test = new ThreadLocal<>();

	@Before
	public void setUp(Scenario scenario) {
		// Initialize ExtentReports once
		if (extent == null) {
			extent = ExtentManager.getInstance();
		}

		// Create ExtentTest for this scenario
		ExtentTest extentTest = extent.createTest(scenario.getName());
		test.set(extentTest);
		test.get().info("🚀 Scenario Started: " + scenario.getName());

		// Launch browser
		DriverFactory.initDriver();
	}
	@After
	public void tearDown(Scenario scenario) {
		// Screenshot on failure
		if (scenario.isFailed()) { ScreenShotUtil.takeScreenshot(DriverFactory.initDriver(), scenario.getName());
		} else {
			test.get().pass("✅ Passed: " + scenario.getName());
		}

		// Close browser
		DriverFactory.quitDriver();

		// Flush ExtentReport once after all scenarios
		if (extent != null) {
			extent.flush();
		}
	}
		public static ExtentTest getTest() {
	        return test.get();
	    }
	}