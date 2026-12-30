package loginScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import demoPackage.Base;
import pages.AdminUsersPage;
import pages.HomePage;
import pages.Loginpage;
import utilities.ExcelUtilities;
import utilities.RandomDataUtility;

public class AdminUsersTest extends Base{
@Test(description="User is trying to add new admin user")
public void varifyWhetherUserIsAbleToAddNewAdminUsers() throws IOException {
	Loginpage lp = new Loginpage(driver);
	String uName = ExcelUtilities.readStringData(0,0,"LoginData");
	String pass = ExcelUtilities.readStringData(0,1,"LoginData");
	lp.TypeUserName(uName);
	lp.TypePassword(pass);
	lp.ClickLoginButton();
	
	HomePage hp = new HomePage(driver);
	hp.ClickMoreInfo();
	
	AdminUsersPage au = new AdminUsersPage(driver);
	au.ClickNewButton();
	//String usName = ExcelUtilities.readStringData(1,0,"AdminUsersData");
	//String password = ExcelUtilities.readStringData(1,1,"AdminUsersData");
	RandomDataUtility r = new RandomDataUtility();
	String usName = r.GenerateRandomUserName();
	String password = r.GenerateRandomPassword();
	au.EnterUserName(usName);
	au.EnterPassword(password);
	au.SelectUserType();
	au.ClickSaveButton();
	
	boolean alertMessage = au.varifyAlertIsDisplayed();
	Assert.assertTrue(alertMessage, "User already created");
	
}
@Test(description="User is trying to search admin user")
public void varifyWhetherUserIsAbleToSearchAdminUsers() throws IOException {
	Loginpage lp = new Loginpage(driver);
	String uName = ExcelUtilities.readStringData(0,0,"LoginData");
	String pass = ExcelUtilities.readStringData(0,1,"LoginData");
	lp.TypeUserName(uName);
	lp.TypePassword(pass);
	lp.ClickLoginButton();
	
	HomePage hp = new HomePage(driver);
	hp.ClickMoreInfo();
	
	AdminUsersPage au = new AdminUsersPage(driver);
	au.ClickSearchButton();	
	String usNa = ExcelUtilities.readStringData(0,0,"AdminUsersData");
	au.TrUserNameS(usNa);
	au.UserTypeD();
	au.ClickSearchBtn();
	
	String actualResult = au.varifyUserNameIsDisplayed();
	String expectedResult="Ajmi";
	Assert.assertEquals(actualResult, expectedResult, Constant.VALID_CRED_ERRORAdminUserSearch);
	/*
	String actualResult = au.varifyUserTYpeIsDisplayed();
	String expectedResult="Staff";
	Assert.assertEquals(actualResult, expectedResult, "User type Found");
	*/
}
}
