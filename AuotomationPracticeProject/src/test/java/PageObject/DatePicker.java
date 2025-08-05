package PageObject;

import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class DatePicker extends BasePage   {
	
	public DatePicker(WebDriver driver) {
	
		super(driver);
	}

	 @FindBy(xpath="//input[@id='datetimepicker2']")
	 WebElement SelectDateAndTime;
	
	 @FindBy(xpath="/html[1]/body[1]/div[3]/div[1]/div[1]/div[1]/select[1]")
	 WebElement selectMonth;
	
	 @FindBy(xpath="/html[1]/body[1]/div[3]/div[1]/div[1]/div[1]/div[1]/input[1]")
	 WebElement selectYear;
	
	
	 @FindBy(xpath="//div[@class=\"flatpickr-calendar hasTime animate arrowLeft open arrowBottom\"]//div[@class=\"flatpickr-months\"]//span[@class=\"arrowUp\"]")
	 WebElement arrowUp;
	 

	 @FindBy(xpath="/html[1]/body[1]/div[3]/div[1]/div[1]/div[1]/div[1]/span[2]")
	 WebElement arrowDown;
	 
	 JavascriptExecutor js = (JavascriptExecutor) driver;
public void SelectDateAndTime() {
	
	SelectDateAndTime.click();
;
		
		  Select month=new Select(selectMonth); 
		  month.selectByVisibleText("January");
		 
	String year="1990";
	int year1=Integer.parseInt(year);
	arrowDown.click();
	String displayYear=selectYear.getText();
	System.out.print("displayYear="+displayYear);
	 int  displayYear1=Integer.parseInt(displayYear);
	while(true)
	{
       
    if (year1<displayYear1) 
    {
    	arrowDown.click();
    	if(String.valueOf(year1).equals(Integer.toString(displayYear1)) ) {
    		Select month1=new Select(selectMonth);
			 month.selectByVisibleText("January"); 
    	    break;
    		
    	}
    	
    	else if(year1>displayYear1) {
    		arrowUp.click();
        	if(String.valueOf(year1).equals(Integer.toString(displayYear1)) ) {
        		Select month2=new Select(selectMonth);
				 month.selectByVisibleText("January"); 
        	    break;
    	}
    }
		
	}
	
	
}

}}