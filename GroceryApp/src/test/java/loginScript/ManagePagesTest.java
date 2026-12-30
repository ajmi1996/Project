package loginScript;

import java.io.IOException;

import org.testng.Assert;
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
		hp.ClickMoreInfoMPages();
		
		ManagePagesPage mpp = new ManagePagesPage(driver);
		mpp.ClickNewMPP();
		
		String title = ExcelUtilities.readStringData(1,0,"ManagePagesData");
		String description = ExcelUtilities.readStringData(1,1,"ManagePagesData");
		String page = ExcelUtilities.readStringData(1,2,"ManagePagesData");
		/*RandomDataUtility r = new RandomDataUtility();
		String title=r.GenerateRandomTitle();
		String description=r.GenerateRandomDescription();
		String page=r.GenerateRandomPage();*/
		
		mpp.EnterTitle(title);
		mpp.EnterDescription(description);
		mpp.EnterPage(page);
		mpp.ClickSaveMPP();
		
		//https://groceryapp.uniqassosiates.com/admin/page/add
		String actualResult = driver.getCurrentUrl();
		String expectedResult="https://groceryapp.uniqassosiates.com/admin/page/add";
		
		Assert.assertEquals(actualResult, expectedResult,"Fatal error is displayed");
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
		hp.ClickMoreInfoMPages();
		
		ManagePagesPage mpp = new ManagePagesPage(driver);
		mpp.ClickSearchMPP();
		
		String title = ExcelUtilities.readStringData(1,0,"ManagePagesData");	
		
		//mpp.EnterSearchTitle(sTitle);
		//mpp.EnterSearchBoxMPP(sSearch);
		
	
		
		String actualResult = mpp.VarifySearchIsDisplayed();
		String expectedResult = "newpage";
		Assert.assertEquals(actualResult, expectedResult,"Search result is not displayed");
		
}
}
