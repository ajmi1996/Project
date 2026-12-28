package utilities;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.ui.Select;

public class PageUtility {
	
	public void selectDragDropWithValue(WebElement element, String value) {

		Select object=new Select(element);

		object.selectByValue(value);

		}

	//index
	public void selectDragDropWithIndex(WebElement element, String value) {

		Select object=new Select(element);

		object.selectByIndex(Integer.parseInt(value));

		}
	//visible text
	public void selectDragDropWithVisibleText(WebElement element, String value) {

		Select object=new Select(element);

		object.selectByVisibleText(value);

		}
	
	//1. javascript Executer  
	//Click using javascript , Scroll using javascript
	
	public void clickUsingJavaScript(WebDriver driver, WebElement element) {
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		
		js.executeScript("arguments[0].click();", element);
	}
	public void scrollUsingJavaScript(WebDriver driver, WebElement element) {
		
		JavascriptExecutor js =(JavascriptExecutor) driver;
		//js.executeScript("window.scrollBy(0,350)","");
		
		js.executeScript("arguments[0].scrollIntoView();", element);
	}
	
	// 2. mouse actions 
	//right click, double click, drag and drop, mouse hover as seperate methods
	
	public void rightClick(WebDriver driver, WebElement element, String value) {
		
		Actions a=new Actions(driver);
		
		a.contextClick().build().perform();
	}
	public void doubleClick(WebDriver driver, WebElement element) {
		
		Actions a=new Actions(driver);
		
		a.doubleClick(element).build().perform();
	}
	public void dragAndDrop(WebDriver driver, WebElement source, WebElement target) {
		
		Actions a=new Actions(driver);
		
		a.dragAndDrop(source, target).build().perform();
	}
	public void mouseHover(WebDriver driver, WebElement element) {
		
		Actions a=new Actions(driver);
		
		a.moveToElement(element).build().perform();
	}
}
