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
	public HomePage ClickAdminButton() {
		admin.click();
		return this;
	}
	
	@FindBy(linkText="Logout")WebElement logout;
	public Loginpage ClickLogoutButton() {
		logout.click();
		return new Loginpage(driver);
	}
	@FindBy(xpath="//div[@class='row']//div[2]/div/a")WebElement moreInfoLink;
	//@FindBy(xpath="//div[contains(@class, 'small-box bg-info')]" + "[.//p[normalize-space()='Admin Users']]" + "//a[contains(@class, 'small-box-footer')]")WebElement moreInfoLink;
	public AdminUsersPage ClickMoreInfo() {
		moreInfoLink.click();
		return new AdminUsersPage(driver);
	}
	
	@FindBy(xpath="//div[@class='row']//div[8]/div/a")WebElement moreInfoLinkDB;
	public ManageDeliveryBoyPage ClickMoreInfoDB() {
		moreInfoLinkDB.click();
		return new ManageDeliveryBoyPage(driver);
	}
	@FindBy(xpath="//div[@class='row']//div[1]/div/a")WebElement moreInfoLinkMPages;
	public ManagePagesPage ClickMoreInfoMPages() {
		moreInfoLinkMPages.click();
		return new ManagePagesPage(driver);
	}
	@FindBy(xpath="//div[@class='row']//div[4]/div/a")WebElement moreInfoLinkMP;
	public ManageProductPage ClickMoreInfoMP() {
		moreInfoLinkMP.click();
		return new ManageProductPage(driver);
	}
	
	
}

