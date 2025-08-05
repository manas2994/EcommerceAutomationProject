package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Frames extends BasePage {
	
	 public Frames(WebDriver driver) {
		 super(driver);
	 
	 }
	 
	 
	 @FindBy(id="frame1")
	 WebElement Nestedframe;
	 
	 @FindBy(xpath="//a[normalize-space()=\"Selenium Tutorial\"]")
	 WebElement linkSeleniumTutorial;
	 
	 @FindBy(xpath="//h1[normalize-space()=\"Nested Frames\"]")
	 WebElement nestedFrameText;
	

		/* @FindBy(xpath="" */
	  
    public void nestedFrame() {
    	driver.switchTo().frame(Nestedframe);
    	//driver.switchTo().frame(Iframe1);
    	
		linkSeleniumTutorial.click();
		}
    public void mainWindow() {
    	driver.switchTo().defaultContent();
    	String textName=nestedFrameText.getText();
    	System.out.print(textName);
    }
    
}