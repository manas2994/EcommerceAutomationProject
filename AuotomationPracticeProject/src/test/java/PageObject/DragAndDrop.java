package PageObject;

import org.openqa.selenium.Point;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;

public class DragAndDrop extends BasePage{
	
	public DragAndDrop(WebDriver driver)
	{
		super(driver);
	}
     
	@FindBy(xpath="//img[@alt=\"The peaks of High Tatras\"]")
	WebElement highTatras1;
	
	@FindBy(xpath="//img[@alt=\"The chalet at the Green mountain lake\"]")
	WebElement highTatras2;
	
	@FindBy(xpath="//img[@alt=\"Planning the ascent\"]")
	WebElement highTatras3;
	
	@FindBy(xpath="//img[@alt=\"On top of Kozi kopka\"]")
	WebElement highTatras4;
	
	
	public void imgDragDrop() {
		
		Point img1Cordinate=highTatras1.getLocation();
		System.out.print(img1Cordinate);
		
	}
}





