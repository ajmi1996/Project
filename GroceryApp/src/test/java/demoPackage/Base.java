package demoPackage;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Parameters;

import constant.Constant;
import utilities.ScreenShotUtility;

public class Base {

public WebDriver driver;
	Properties p;
	FileInputStream fis;
	@BeforeMethod(alwaysRun=true)
	@Parameters("Browsers")
	public void initializeBrowser(String browser) throws IOException
	{
		p=new Properties();
		fis=new FileInputStream(Constant.CONFIG_FILE);
		p.load(fis);
		if(browser.equalsIgnoreCase("Chrome")) {
			driver = new ChromeDriver();
		}
		else if(browser.equalsIgnoreCase("Firefox")) {
			driver = new FirefoxDriver();
		}
		else if(browser.equalsIgnoreCase("Edge")){
			driver = new EdgeDriver();

		}
			
		//Driver = new FirefoxDriver();
		//Driver = new EdgeDriver();
		
		// url is sentitive data, we  cant give it directly. we need to give it inside property file. and read it from there
		driver.get(p.getProperty("url")); 
		driver.manage().window().maximize(); 
		driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(5));
	} 
	@AfterMethod(alwaysRun=true)
	public void closeBrowser(ITestResult itestresult) throws IOException {
		if (itestresult.getStatus() == ITestResult.FAILURE) {  
			ScreenShotUtility screenshotutility = new ScreenShotUtility();
			screenshotutility.getScreenshot(driver, itestresult.getName());
		}
		// driver.close();
		// driver.quit();
	}
	
	/*public void closeBrowser()
	{
		//Driver.close(); 
		//Driver.quit(); 
	}
	*/
	
// /itestresult -is an  interface  -used to mainatain lifecycle of test case
}
