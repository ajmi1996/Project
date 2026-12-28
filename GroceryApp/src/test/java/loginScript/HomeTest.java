package loginScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import demoPackage.Base;
import pages.HomePage;
import pages.Loginpage;
import utilities.ExcelUtilities;

public class HomeTest extends Base{
@Test(description="User is trying to logout successfully from the homepage")
public void varifyWhetherUserIsAbleToLogout() throws IOException {
	Loginpage lp = new Loginpage(driver);
	String uName = ExcelUtilities.readStringData(0,0,"LoginData");
	String pass = ExcelUtilities.readStringData(0,1,"LoginData");
	lp.TypeUserName(uName);
	lp.TypePassword(pass);
	lp.ClickLoginButton();
	HomePage hp = new HomePage(driver);
	hp.ClickAdminButton();
	hp.ClickLogoutButton();
	String actualResult = lp.varifyLoginTextIsDisplayed();
	String expectedResult="7rmart supermarket";
	//String expectedResult="7rmart supermarke"; > Assertion fail
	Assert.assertEquals(actualResult, expectedResult, "Could not logged out successfully");
	}

}
