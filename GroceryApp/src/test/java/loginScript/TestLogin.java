package loginScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

import constant.Constant;
import demoPackage.Base;
import pages.HomePage;
import pages.Loginpage;
import utilities.ExcelUtilities;

public class TestLogin extends Base {
	
	HomePage homep;
	
	@Test(priority = 1, description = "User is trying to login with valid credentials")

	public void varifyLoginWithValidCredentials() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0, 0, "LoginData");
		String pass = ExcelUtilities.readStringData(0, 1, "LoginData");
		lp.TypeUserName(uName).TypePassword(pass);
		homep=lp.ClickLoginButton();
		boolean dashboardValue = lp.varifyDashboardDisplayed();
		Assert.assertTrue(dashboardValue, "User is unable to login with valid credentials");
	}

	@Test(priority = 2, description = "User is trying to login with invalid credentials", retryAnalyzer = retry.Retry.class, dataProvider = "LoginData")
	public void varifyLoginWithInvalidCredentials(String uName, String pass) throws IOException {
		Loginpage lp = new Loginpage(driver);
		// String uName = ExcelUtilities.readStringData(1,0,"LoginData");
		// String pass = ExcelUtilities.readStringData(1,1,"LoginData");
		lp.TypeUserName(uName).TypePassword(pass).ClickLoginButton();
		String actualResult = lp.varifyLoginTextIsDisplayed();
		String expectedResult = "7rmart supermarket";
		// String expectedResult="7rmart supermarke"; > Assertion fail
		Assert.assertEquals(actualResult, expectedResult, Constant.VALID_CRED_ERROR);

	}

	@Test(priority = 3, description = "User is trying to login with invalid username", groups = { "smoke" })
	public void verifyLoginWithInvalidUName() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(2, 0, "LoginData");
		String pass = ExcelUtilities.readStringData(2, 1, "LoginData");
		lp.TypeUserName(uName).TypePassword(pass).ClickLoginButton();
		String actualResult = lp.varifyLoginTextIsDisplayed();
		String expectedResult = "7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult, Constant.VALID_CRED_ERRORUName);
	}

	@Test(priority = 4, description = "User is trying to login with invalid password", groups = { "smoke" })
	public void verifyLoginWithInvalidPass() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(3, 0, "LoginData");
		String pass = ExcelUtilities.readStringData(3, 1, "LoginData");
		lp.TypeUserName(uName).TypePassword(pass).ClickLoginButton();
		String actualResult = lp.varifyLoginTextIsDisplayed();
		String expectedResult = "7rmart supermarket";
		Assert.assertEquals(actualResult, expectedResult, Constant.VALID_CRED_ERRORPass);
	}

	// Data provider
	@DataProvider(name = "LoginData")
	public Object[][] getDataFromDataProvider() {
		return new Object[][] { new Object[] { "admlkj", "ad567" }, new Object[] { "hgfjk", "kjhy458" } };
	}
}
