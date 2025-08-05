package TestCases;

import org.openqa.selenium.WebDriver;
import org.testng.annotations.Test;

import PageObject.AlertWindow;
import PageObject.HomePage;
import testBase.BaseClass;

public class TC4_AlertWindow extends BaseClass {

	
	@Test
	public void alertWindow() throws InterruptedException {
		HomePage hp=new HomePage(driver);
		hp.AlertFrmWindwClk();
		hp.practiseAlertWindw();
		
		AlertWindow alertWd=new AlertWindow(driver);
		alertWd.practiseAlertBtn();
		}

}
