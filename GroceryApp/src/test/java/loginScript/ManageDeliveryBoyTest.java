package loginScript;

import java.io.IOException;

import org.testng.Assert;
import org.testng.annotations.Test;

import constant.Constant;
import demoPackage.Base;
import pages.HomePage;
import pages.Loginpage;
import pages.ManageDeliveryBoyPage;
import utilities.ExcelUtilities;
import utilities.RandomDataUtility;

public class ManageDeliveryBoyTest extends Base{

	@Test(description="User is trying to add new delivery boy")
	public void varifyWhetherUserIsAbleToAddNewDeliveryBoy() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0,0,"LoginData");
		String pass = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.TypeUserName(uName);
		lp.TypePassword(pass);
		lp.ClickLoginButton();
		
		HomePage hp = new HomePage(driver);
		hp.ClickMoreInfoDB();
		
		ManageDeliveryBoyPage mp = new ManageDeliveryBoyPage(driver);
		mp.ClickNew();
		/*
		String name = ExcelUtilities.readStringData(0,0,"ManageDeliveryBoyData");
		String email = ExcelUtilities.readStringData(0,1,"ManageDeliveryBoyData");
		String phno = ExcelUtilities.readStringData(0,2,"ManageDeliveryBoyData");
		String add = ExcelUtilities.readStringData(0,3,"ManageDeliveryBoyData");
		String usrname = ExcelUtilities.readStringData(0,4,"ManageDeliveryBoyData");
		String pas = ExcelUtilities.readStringData(0,5,"ManageDeliveryBoyData");
		*/	
		RandomDataUtility r = new RandomDataUtility();
		String name = r.GenerateRandomUserName();
		String email = r.GenerateRandomEmail();
		String phno = r.GeneratePhoneNumber();
		String add = r.GenerateRandomAddress();
		String usrname = r.GenerateRandomUserName();
		String pas = r.GenerateRandomPassword();
		
		mp.EnterName(name);
		mp.EnterEmail(email);
		mp.EnterPhoneNumber(phno);
		mp.EnterAddress(add);
		mp.EnterUserName(usrname);
		mp.EnterPassworD(pas);
		mp.ClickSaveDB();
		
		boolean alertMessage = mp.varifyAlertDBIsDisplayed();
		Assert.assertTrue(alertMessage, "Unable to add new delivery boy");
		
	}
	@Test(description="User is trying to search delivery boy")
	public void varifyWhetherUserIsAbleToSearchDeliveryBoy() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0,0,"LoginData");
		String pass = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.TypeUserName(uName);
		lp.TypePassword(pass);
		lp.ClickLoginButton();
		
		HomePage hp = new HomePage(driver);
		hp.ClickMoreInfoDB();
		
		ManageDeliveryBoyPage mp = new ManageDeliveryBoyPage(driver);
		mp.ClickSearchDB();
		String name = ExcelUtilities.readStringData(0,0,"ManageDeliveryBoyData");
		String semail = ExcelUtilities.readStringData(0,1,"ManageDeliveryBoyData");
		String sphno = ExcelUtilities.readStringData(0,2,"ManageDeliveryBoyData");
		
		mp.EnterSName(name);
		mp.EnterSEmail(semail);
		mp.EnterSPhoneNumber(sphno);
		mp.EnterSearchButton();
		
		String actualResult = mp.VarifyDBNameIsDisplayed();
		String expectedResult="JackGeorge";
		Assert.assertEquals(actualResult, expectedResult, Constant.VALID_CRED_ERRORManageDeliveryBoy);
	}
		
}
