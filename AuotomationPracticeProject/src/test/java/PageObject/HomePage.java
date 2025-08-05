
package PageObject;

import java.util.Set;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class HomePage extends BasePage {

	WebDriver driver;
	JavascriptExecutor js = (JavascriptExecutor) driver;

	public HomePage(WebDriver driver) {
		super(driver);

		this.js = (JavascriptExecutor) driver;
	}

	@FindBy(xpath = "//button[normalize-space()='Forms']")
	WebElement formClk;

	@FindBy(xpath = "//a[normalize-space()='Login']")
	WebElement loginClk;

	@FindBy(xpath = "//a[normalize-space()='Register']")
	WebElement RegisterClk;

	@FindBy(xpath = "//a[normalize-space()=\"Practice Form\"]")
	WebElement practiceClk;

	@FindBy(xpath = "//button[normalize-space()=\"Alerts, Frames & Windows\"]")
	WebElement AlertFrmWindwClk;

	@FindBy(xpath = "//a[normalize-space()=\"Browser Windows\"]")
	WebElement BrowserWindw;

	@FindBy(xpath = "//a[normalize-space()=\"Alerts\"]")
	WebElement practiseAlert;

	@FindBy(xpath = "//a[normalize-space()=\"Nested Frames\"]")
	WebElement framePractises;

	@FindBy(xpath = "//button[normalize-space()=\"Widgets\"]")
	WebElement practiseWidgets;

	@FindBy(xpath = "//a[normalize-space()=\"Date Picker\"]")
	WebElement practiseDatePicker;

	@FindBy(xpath = "//a[normalize-space()=\"Slider\"]")
	WebElement practiseSlider;

	@FindBy(xpath = "//a[normalize-space()=\"Tabs\"]")
	WebElement practiseTab;

	@FindBy(xpath = "//a[normalize-space()=\"DragAndDrop\"]")
	WebElement sqaDragDrop;
//a[normalize-space()="Browser Windows"]

	public void formClick() {

		js.executeScript("arguments[0].click();", formClk);
		// formClk.click();

	}

	public void registerClick() {

		js.executeScript("arguments[0].click();", RegisterClk);

	}

	public void practiceFormClick() {

		js.executeScript("arguments[0].click();", practiceClk);
	}

	public void BrowserWindw() {

		js.executeScript("arguments[0].click();", BrowserWindw);
	}

	public void AlertFrmWindwClk() {

		js.executeScript("arguments[0].click();", AlertFrmWindwClk);
		// formClk.click();
	}

	public void practiseAlertWindw() {
		practiseAlert.click();

	}

	public void framePractise() {
		/* js.executeScript("arguments[0].click();", framePractises); */
		framePractises.click();
	}

	public void frameWidgets() {
		practiseWidgets.click();
	}

	public void practiseDate() {
		js.executeScript("arguments[0].click();", practiseDatePicker);
    }

	public void slider() {
		practiseSlider.click();
	}

	public void tab() {
		js.executeScript("arguments[0].click();", practiseTab);

	}

	public void dragAndDrop() {
		//String mainWindowHandle = driver.getWindowHandle();
		js.executeScript("arguments[0].click();", sqaDragDrop);
		
	}
}
