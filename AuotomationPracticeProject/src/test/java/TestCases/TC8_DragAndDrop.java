package TestCases;

import org.testng.annotations.Test;

import PageObject.Adverisement;
import PageObject.DragAndDrop;
import PageObject.HomePage;
import PageObject.TabAndSlider;
import testBase.BaseClass;

public class TC8_DragAndDrop extends BaseClass{
	
	@Test
	public void ImageDragAndDropThrash() {
		HomePage hp = new HomePage(driver);
		 hp.dragAndDrop();
			/*
			 * Adverisement ad=new Adverisement(driver); ad.closeAdvertisement();
			 */
		 DragAndDrop dd=new DragAndDrop(driver);
         dd.imgDragDrop();		 

	}

}
