package PageObject;

import java.util.Set;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class BrowserWindow extends BasePage{
	
	public BrowserWindow(WebDriver driver){
		
		super(driver);
	}
	@FindBy(xpath="//button[normalize-space()=\"New Tab\"]")
	WebElement newTabBtnClk;
	
	@FindBy(xpath="//button[normalize-space()=\"New Window\"]")
	WebElement newWindwBtnClk;
	
	@FindBy(xpath="//button[normalize-space()=\"New Window Message\"]")
	WebElement newWindwMsgBtnClk;
	
	public void newTabBtnClk() throws InterruptedException {
	String mainWindwHandle=	driver.getWindowHandle();
	newTabBtnClk.click(); 
	
	
	
	  JavascriptExecutor js = (JavascriptExecutor) driver; WebElement
	  newTab=driver.findElement(By.xpath("//h1[normalize-space()=\"New Tab\"]"));
	  String newTabText= "return  document.newTab.innerText";
	  String newTabTextSample=(String) js.executeScript(newTabText);
	  System.out.print("newTabText=" +newTabTextSample );
	 
           

	Thread.sleep(1000);
	newWindwBtnClk.click();
	Thread.sleep(1000);
	newWindwMsgBtnClk.click();
	
	
	Set<String> allWindowHandles = driver.getWindowHandles();
	
	for(String handle:allWindowHandles) {
		System.out.print("AllHandle= "+handle);
	}
	
	
	
	}
	
	
	
	
	

}
