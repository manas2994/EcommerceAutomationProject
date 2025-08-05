package TestCases;

import org.testng.annotations.Test;

import PageObject.DatePicker;
import PageObject.HomePage;
import testBase.BaseClass;

public class TC6_DatePicker extends BaseClass {

	@Test
	public void datePick() {
		
		HomePage hp=new HomePage(driver);
		hp.frameWidgets();
		hp.practiseDate();
		
		DatePicker dp=new DatePicker(driver);
		dp.SelectDateAndTime();
		
	}
}
