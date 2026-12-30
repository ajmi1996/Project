package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import utilities.PageUtility;

public class AdminUsersPage {
	public WebDriver driver;
	
	PageUtility pu = new PageUtility();

	public AdminUsersPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	
	@FindBy(xpath="//a[normalize-space()='New']")WebElement clickNew;
	public void ClickNewButton() {
		clickNew.click();
	}
	@FindBy(id="username")WebElement userName;
	public void EnterUserName(String usName) {
		userName.sendKeys(usName);
	}
	@FindBy(id="password")WebElement passWord;
	public void EnterPassword(String password) {
		passWord.sendKeys(password);
	}
	@FindBy(id="user_type")WebElement UserType;
	public void SelectUserType() {
		
		pu.selectDragDropWithValue(UserType, "staff");
		//Select s = new Select(UserType);
		//s.selectByValue("staff");
		
	}
	@FindBy(name="Create")WebElement clickSave;
	public void ClickSaveButton() {
		clickSave.click();
	}
	
	@FindBy(xpath="//h5[contains(text(), 'Alert!')]")WebElement alert;
	public boolean varifyAlertIsDisplayed() {
		return alert.isDisplayed();
	}
	
	@FindBy(xpath="//a[normalize-space()='Search']")WebElement clickSearch;
	public void ClickSearchButton() {
		clickSearch.click();
	}
	@FindBy(id="un")WebElement userN;
	public void TrUserNameS(String usNa) {
		userN.sendKeys(usNa);
	}
	@FindBy(id="ut")WebElement UserTypeU;
	public void UserTypeD() {
		pu.selectDragDropWithValue(UserTypeU, "staff");
		//Select s = new Select(UserTypeU);
		//s.selectByValue("staff");
		
	}
	//@FindBy(xpath="//a[normalize-space()='sr']")WebElement clickSearchBtn;
	//@FindBy(xpath="//button[contains(text(), 'Save')]")WebElement clickSearchBtn;
	@FindBy(name="Search")WebElement SearchBtn;
	public void ClickSearchBtn() {
		SearchBtn.click();
	}
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement usname;

	public String varifyUserNameIsDisplayed() {
		return usname.getText();
	}
	/* Assert equals
	@FindBy(name="ut")WebElement usType;
	public String varifyUserTYpeIsDisplayed() {
		return usType.getText();
	}
	*/
}

