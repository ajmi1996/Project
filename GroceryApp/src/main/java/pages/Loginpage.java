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
	public Loginpage TypeUserName(String uName) {
		userName.sendKeys(uName);
		return this;
	}
	@FindBy(name="password")WebElement passWord;
	public Loginpage TypePassword(String Pass) {
		passWord.sendKeys(Pass);
		return this;
	}
	@FindBy(tagName="button")WebElement loginButton;
	public HomePage ClickLoginButton() {
		wu.waitUntilElementToBeClickable(driver, loginButton);
		loginButton.click();
		return new HomePage(driver);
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
	
