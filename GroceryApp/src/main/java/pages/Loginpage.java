package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

import utilities.WaitUtilities;

public class Loginpage {

	public WebDriver driver;
	
	WaitUtilities wu=new WaitUtilities();

	public Loginpage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);
		
	}
	@FindBy(name="username")WebElement userName;
	public void TypeUserName(String uName) {
		userName.sendKeys(uName);
	}
	@FindBy(name="password")WebElement passWord;
	public void TypePassword(String Pass) {
		passWord.sendKeys(Pass);
	}
	@FindBy(tagName="button")WebElement loginButton;
	public void ClickLoginButton() {
		wu.waitUntilElementToBeClickable(driver, loginButton);
		loginButton.click();
	}
	@FindBy(linkText="Dashboard")WebElement dashboard;
	public boolean varifyDashboardDisplayed() {
		return dashboard.isDisplayed();
	}
	@FindBy(xpath="//b[text()='7rmart supermarket']")WebElement loginText;
	public String varifyLoginTextIsDisplayed() {
		return loginText.getText();
	}
	
}
	
