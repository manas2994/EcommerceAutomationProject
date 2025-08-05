package TestCases;

import org.testng.annotations.Test;

import PageObject.Frames;
import PageObject.HomePage;
import testBase.BaseClass;

public class TC5_FrameWindow extends BaseClass {
	
	@Test
  public void frameWindw() {
		HomePage hp=new HomePage(driver);
		hp.AlertFrmWindwClk();
		 hp.framePractise();
		   
			
		 Frames fr=new Frames(driver); 
			 fr.nestedFrame();
			 fr.mainWindow();
			 
			 
		
	}

}
