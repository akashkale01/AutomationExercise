package utils;
import org.openqa.selenium.WebDriver;
import ru.yandex.qatools.ashot.AShot;
import ru.yandex.qatools.ashot.Screenshot;
import ru.yandex.qatools.ashot.shooting.ShootingStrategies;
import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;
import javax.imageio.ImageIO;
public class ScreenShotUtil {
	public static void takeScreenshot(WebDriver driver, String name) {
		// Create a screenshot with Ashot
        Screenshot screenshot = new AShot().shootingStrategy(ShootingStrategies.viewportPasting(100)).takeScreenshot(driver);
		// Define the destination path
		String timestamp = new SimpleDateFormat("yyyyMMddHHmmss").format(new Date());
		String dest = System.getProperty("user.dir") + "/screenshots/" + name + "_" + timestamp + ".png";
		// Create the destination directory if it doesn't exist
		File destFile = new File(dest);
		destFile.getParentFile().mkdirs();
		// Copy the screenshot to the destination path
		try {
			ImageIO.write(screenshot.getImage(), "PNG", destFile);
		} catch (IOException e) {
			e.printStackTrace();
		}
	}	
}