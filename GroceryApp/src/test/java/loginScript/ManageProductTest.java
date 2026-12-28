package loginScript;

import java.io.IOException;

import org.testng.annotations.Test;

import demoPackage.Base;
import pages.HomePage;
import pages.Loginpage;
import pages.ManageDeliveryBoyPage;
import pages.ManageProductPage;
import utilities.ExcelUtilities;
import utilities.RandomDataUtility;

public class ManageProductTest extends Base{
	@Test(description="User is trying to add new product")
	public void varifyWhetherUserIsAbleToAddNewProduct() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0,0,"LoginData");
		String pass = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.TypeUserName(uName);
		lp.TypePassword(pass);
		lp.ClickLoginButton();
		
		HomePage hp = new HomePage(driver);
		hp.ClickMoreInfoMP();
		
		ManageProductPage mpp = new ManageProductPage(driver);
		mpp.ClickNewMP();
		
		RandomDataUtility r = new RandomDataUtility();
}
	@Test(description = "User is trying to search new product")
	public void varifyWhetherUserIsAbleToSearchNewProduct() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0,0,"LoginData");
		String pass = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.TypeUserName(uName);
		lp.TypePassword(pass);
		lp.ClickLoginButton();
		
		HomePage hp = new HomePage(driver);
		hp.ClickMoreInfoDB();
}
}
