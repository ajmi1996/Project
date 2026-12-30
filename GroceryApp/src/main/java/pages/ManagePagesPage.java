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
	@FindBy(id="title")WebElement titleMPP;
	public void EnterTitle(String title) {
		titleMPP.sendKeys(title);
	}
	@FindBy(xpath="//div[@class='note-editable card-block']")WebElement descriptionMPP;
			public void EnterDescription(String description) {
		descriptionMPP.sendKeys(description);
	}
	@FindBy(id="page")WebElement pageMPP;
	public void EnterPage(String page) {
		pageMPP.sendKeys(page);
	}
	@FindBy(xpath="//button[contains(text(),'Save')]")WebElement saveMPP;
	public void ClickSaveMPP() {
		saveMPP.click();
	}
@FindBy(xpath="//b[normal-space()='Fatel error']")WebElement fatalError;
public String VarifyFatalErrorIsDisplayed() {
	
	return ((WebDriver) fatalError).getCurrentUrl();
	}

	@FindBy(xpath="//a[contains(text(),'Search')]")WebElement searchMPP;
	public void ClickSearchMPP() {
		searchMPP.click();
	}
	@FindBy(name="un")WebElement searchTitle;
	public void EnterSearchTitle(String sTitle) {
		searchTitle.sendKeys(sTitle);
	}
	
	@FindBy(xpath="//button[contains(text(),'Search')]")WebElement searchBoxMPP;
	public void EnterSearchBoxMPP(String sSearch) {
		searchBoxMPP.sendKeys(sSearch);
	}
	@FindBy(xpath="//table[@class='table table-bordered table-hover table-sm']/tbody/tr[1]/td[1]")WebElement searchbtn;
	public String VarifySearchIsDisplayed() {
		return searchbtn.getText();
	}
}
