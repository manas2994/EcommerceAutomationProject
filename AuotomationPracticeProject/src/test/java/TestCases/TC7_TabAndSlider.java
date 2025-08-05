package TestCases;

import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.TabAndSlider;
import testBase.BaseClass;

public class TC7_TabAndSlider extends BaseClass {

	/*
	 * @Test(groups= {"Regression"}) public void TabSlider() { HomePage hp=new
	 * HomePage(driver); hp.frameWidgets(); hp.slider();
	 * 
	 * TabAndSlider ts=new TabAndSlider(driver); ts.practiseslider();
	 * 
	 * 
	 * }
	 */
	@Test(groups = { "smoke" })
	public void Tab() {
		HomePage hp = new HomePage(driver);
		hp.frameWidgets();
		hp.tab();

		TabAndSlider ts = new TabAndSlider(driver);
		ts.practiseTabElement();

	}
}
