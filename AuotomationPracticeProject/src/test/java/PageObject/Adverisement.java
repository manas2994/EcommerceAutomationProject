package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class Adverisement extends BasePage {
	

	public Adverisement(WebDriver driver) {
	  super(driver);
	}

	 @FindBy(xpath="//div[@id='dismiss-button']//div//*[name()='svg']")
	 WebElement closeBtn;
	 
	 public void closeAdvertisement() {
		 
		 
		 System.out.print("Advertisement");
		// Set<String> allWindowHandles = driver.getWindowHandles();
		 String mainWindowHandle = driver.getWindowHandle();
		 driver.switchTo().window(mainWindowHandle);
		 closeBtn.click();
	 }
	  
}
