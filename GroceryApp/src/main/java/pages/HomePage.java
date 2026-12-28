package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

public class HomePage {
	public WebDriver driver;

	public HomePage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath="//a[normalize-space()='Admin']")WebElement admin;
	public void ClickAdminButton() {
		admin.click();
	}
	
	@FindBy(linkText="Logout")WebElement logout;
	public void ClickLogoutButton() {
		logout.click();
	}
	@FindBy(xpath="//div[@class='row']//div[2]/div/a")WebElement moreInfoLink;
	//@FindBy(xpath="//div[contains(@class, 'small-box bg-info')]" + "[.//p[normalize-space()='Admin Users']]" + "//a[contains(@class, 'small-box-footer')]")WebElement moreInfoLink;
	public void ClickMoreInfo() {
		moreInfoLink.click();
	}
	
	@FindBy(xpath="//div[@class='row']//div[8]/div/a")WebElement moreInfoLinkDB;
	public void ClickMoreInfoDB() {
		moreInfoLinkDB.click();
	}
	@FindBy(xpath="//div[@class='row']//div[4]/div/a")WebElement moreInfoLinkMP;
	public void ClickMoreInfoMP() {
		moreInfoLinkMP.click();
	}
	
}

