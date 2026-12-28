package utilities;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.io.FileHandler;

public class ScreenShotUtility {
	public void getScreenshot(WebDriver driver, String failedTestCase) throws IOException {

		TakesScreenshot scrShot = (TakesScreenshot) driver;//casting // image captured
		File screenShot = scrShot.getScreenshotAs(OutputType.FILE); // captured image is temporarly storing to screenShot

		String timeStamp = new SimpleDateFormat("dd_MM_yyyy_hh_mm_ss").format(new Date()); //storing captured images time to timeStamp

		File f1 = new File(System.getProperty("user.dir") + "//OutputScreenShot");//create file in directory // to see it in our system - porojects local path -automatically fetching // //OutputScreenShot - its a folder
		if (!f1.exists()) {

		f1.mkdirs(); // inside if statement - the screen shot will saved in to it one time
		} // to check whether the image is exist or not . if not line 21 will repeat
		String destination = System.getProperty("user.dir") + "//outputScreenShot//" + failedTestCase + 
		timeStamp + ".png";
		// String destination = f1.getPath() + "//" + failedTestCase + timeStamp +
		// ".png";
//now combining every thing into a destion file
		File finalDestination = new File(destination);
		FileHandler.copy(screenShot, finalDestination);
		}
}
