package loginScript;

import java.io.IOException;

import org.testng.annotations.Test;

import demoPackage.Base;
import pages.HomePage;
import pages.Loginpage;
import pages.ManagePagesPage;
import pages.ManageProductPage;
import utilities.ExcelUtilities;
import utilities.RandomDataUtility;

public class ManagePagesTest extends Base{
	@Test(description="User is trying to add new page")
	public void varifyWhetherUserIsAbleToAddNewPage() throws IOException {
		Loginpage lp = new Loginpage(driver);
		String uName = ExcelUtilities.readStringData(0,0,"LoginData");
		String pass = ExcelUtilities.readStringData(0,1,"LoginData");
		lp.TypeUserName(uName);
		lp.TypePassword(pass);
		lp.ClickLoginButton();
		
		HomePage hp = new HomePage(driver);
		hp.ClickMoreInfoMP();
		
		ManagePagesPage mpp = new ManagePagesPage(driver);
		mpp.ClickNewMPP();
		
		RandomDataUtility r = new RandomDataUtility();
	}
	@Test(description = "User is trying to search new page")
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
