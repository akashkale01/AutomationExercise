package utils;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.firefox.FirefoxDriver;
import java.util.Properties;

public class DriverFactory {
	public static WebDriver driver;
	public static Properties prop;

	public static WebDriver initDriver() {
		//        ConfigReader configReader = new ConfigReader();
		//        prop = configReader.initProperties();
		//        String browser = prop.getProperty("browser");
		//
		//        if (browser.equalsIgnoreCase("chrome")) {
		//            WebDriverManager.chromedriver().setup();
		//            driver = new ChromeDriver();
		//        } else if (browser.equalsIgnoreCase("firefox")) {
		//            WebDriverManager.firefoxdriver().setup();
		//            driver = new FirefoxDriver();
		//        } else {
		//            System.out.println("Invalid browser: " + browser);
		//        }

		if (driver == null) {   // ✅ Launch only once
			ConfigReader configReader = new ConfigReader();
			prop = configReader.initProperties();
			String browser = prop.getProperty("browser").toLowerCase();
			String url = prop.getProperty("url");
			switch (browser) {
			case "chrome":
				WebDriverManager.chromedriver().setup();
				driver = new ChromeDriver();
				break;
			case "firefox":
				WebDriverManager.firefoxdriver().setup();
				driver = new FirefoxDriver();
				break;
			default:
				throw new RuntimeException("❌ Browser not supported: " + browser);
			}
			driver.manage().window().maximize();
			driver.get(url);
			Log.info("✅ Browser launched: " + browser);
			Log.info("✅ Navigated to URL: " + prop.getProperty("url"));
		}
		return driver;}
	public static WebDriver getDriver() {
		return driver;
	}
	public static void setDriver(WebDriver webDriver) {
		driver = webDriver;
	}
	public static void quitDriver() {
		if (driver != null) {
            driver.quit();
            driver = null;
		}
	}
}