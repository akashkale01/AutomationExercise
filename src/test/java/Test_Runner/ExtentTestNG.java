package Test_Runner;

	import org.testng.annotations.AfterSuite;
	import org.testng.annotations.BeforeSuite;
	import org.testng.annotations.Test;
	import com.aventstack.extentreports.ExtentReports;
	import com.aventstack.extentreports.ExtentTest;
	import com.aventstack.extentreports.Status;
	import com.aventstack.extentreports.reporter.ExtentSparkReporter;

	public class ExtentTestNG {

	    ExtentReports extent;
	    ExtentTest test;

	    @BeforeSuite
	    public void setupReport() {
	        ExtentSparkReporter reporter = new ExtentSparkReporter("./reports/extent-testng.html");
	        extent = new ExtentReports();
	        extent.attachReporter(reporter);
	    }

	    @Test
	    public void testFormFill() {
	        test = extent.createTest("Fill Form Test");
	        test.log(Status.INFO, "Starting form fill test...");

	        // Your automation steps here
	        test.pass("✅ Full Name entered");
	        test.pass("✅ Email entered");
	        test.pass("✅ Submit button clicked");
	    }

	    @Test
	    public void testValidation() {
	        test = extent.createTest("Validation Test");
	        test.log(Status.INFO, "Validating output...");

	        // Assertions
	        test.pass("✅ Assertions passed successfully");
	    }

	    @AfterSuite
	    public void tearDownReport() {
	        extent.flush();  // ✅ This is mandatory
	    }
	}