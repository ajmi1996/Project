package pages;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;


public class ManageDeliveryBoyPage {
	public WebDriver driver;

	public ManageDeliveryBoyPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	//@FindBy(xpath="//a[contains(text(),'New')]")WebElement cNew;
	@FindBy(xpath="//a[normalize-space()='New']")WebElement cNew;
	public void ClickNew() {
		cNew.click();
	}
	@FindBy(id="name")WebElement tName;
	public void EnterName(String name) {
		tName.sendKeys(name);
	}
	@FindBy(id="email")WebElement eMail;
	public void EnterEmail(String email) {
		eMail.sendKeys(email);
	}
	@FindBy(id="phone")WebElement phoneNumber;
	public void EnterPhoneNumber(String phno) {
		phoneNumber.sendKeys(phno);
	}
	@FindBy(id="address")WebElement address;
	public void EnterAddress(String add) {
		address.sendKeys(add);
	}
	@FindBy(id="username")WebElement userName;
	public void EnterUserName(String usrname) {
		userName.sendKeys(usrname);
	}
	@FindBy(id="password")WebElement passworD;
	public void EnterPassworD(String pas) {
		passworD.sendKeys(pas);
	}
	@FindBy(xpath="//button[contains(text(),'Save')]")WebElement save;
	public void ClickSaveDB() {
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		js.executeScript("arguments[0].click();", save);
	}
	
	@FindBy(xpath="//h5[contains(text(), 'Alert!')]")WebElement alertDB;
	public boolean varifyAlertDBIsDisplayed() {
		return alertDB.isDisplayed();
	}
	
	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement search;
	public void ClickSearchDB() {
		search.click();
	}
	@FindBy(id="un")WebElement sName;
	public void EnterSName(String name) {
		sName.sendKeys(name);
	}
	@FindBy(id="ut")WebElement sEmail;
	public void EnterSEmail(String semail) {
		sEmail.sendKeys(semail);
	}
	@FindBy(id="ph")WebElement sPhoneNumber;
	public void EnterSPhoneNumber(String sphno) {
		sPhoneNumber.sendKeys(sphno);
	}
	@FindBy(name="Search")WebElement sSearch;
	public void EnterSearchButton() {
		sSearch.click();
	}
	
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement sname;
	public String VarifyDBNameIsDisplayed() {
		return sname.getText();
	}
	
}
