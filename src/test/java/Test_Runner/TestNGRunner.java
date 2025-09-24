package Test_Runner;

import org.testng.annotations.DataProvider;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
	    features = "src/test/resources/features",
	    glue = {"stepDefinations", "hooks"},
	    plugin = {
	        "pretty",
	        "html:target/cucumber-reports.html",
	        "json:target/cucumber.json","summary",
	        "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:"
	    },
	    tags = "@Test2",
	    monochrome = true
	)
	public class TestNGRunner extends AbstractTestNGCucumberTests {
	 @Override
	    @DataProvider(parallel = true) // parallel run enabled
	    public Object[][] scenarios() {
	        return super.scenarios();
	        
	    }
	}

