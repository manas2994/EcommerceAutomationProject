package PageObject;

import org.openqa.selenium.Keys;
import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;

public class TabAndSlider extends BasePage {
	
	public TabAndSlider(WebDriver driver){
		super(driver);
		
	}
	@FindBy(xpath="//input[@id=\"ageInputId\"]") 
	WebElement sliderElement;
	
	@FindBy(xpath="//button[@id=\"nav-home-tab\"]") 
	WebElement homeTab;
	
	@FindBy(xpath="//button[@id=\"nav-profile-tab\"]") 
	WebElement profileTab;
	
	
	@FindBy(xpath="//button[@id=\"nav-contact-tab\"]") 
	WebElement contactTab;
	
	public void practiseslider()
	{
		Point sliderCordinate=sliderElement.getLocation();
		System.out.print(sliderCordinate);
		int xsliderLocation=sliderCordinate.getX();
	
		int ysliderLocation=sliderCordinate.getY();
		
		System.out.print("x="+xsliderLocation);
		System.out.print("y="+ysliderLocation);
		/* WebDriver driver; */
		Actions action=new Actions(driver);
		 action.dragAndDropBy(sliderElement, -421,ysliderLocation).perform();
		
	}
	
	public void practiseTabElement() {
		homeTab.click();
		/* homeTab.sendKeys(Keys.TAB); */
		profileTab.sendKeys(Keys.ENTER);
		contactTab.sendKeys(Keys.ENTER);
	}
}
