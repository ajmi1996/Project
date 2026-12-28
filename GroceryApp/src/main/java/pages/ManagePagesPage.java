package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class ManagePagesPage {
	public WebDriver driver;

	public ManagePagesPage(WebDriver driver) {
		this.driver= driver;
		PageFactory.initElements(driver, this);	
	}
	@FindBy(xpath="//a[normalize-space()='New']")WebElement newMPP;
	public void ClickNewMPP() {
		newMPP.click();
	}
}
