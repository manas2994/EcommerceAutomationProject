 package TestCases;

import org.testng.annotations.Test;

import PageObject.BrowserWindow;
import PageObject.HomePage;
import testBase.BaseClass;

public class TC3_WindowHandles extends BaseClass {

	@Test
	public void BrowserWindowHandles() {
		try {
		HomePage hp=new HomePage(driver);
		hp.AlertFrmWindwClk();
		hp.BrowserWindw();
		
		BrowserWindow bw=new BrowserWindow(driver);
		bw.newTabBtnClk();
		}
		catch (InterruptedException e) {
            System.out.println("Thread was interrupted: " + e.getMessage());
            Thread.currentThread().interrupt(); // Reset the interrupt status if needed
        }
//	System.out.print("NewTab="+getBrowserWindwHandle);
		
		
	}
}
