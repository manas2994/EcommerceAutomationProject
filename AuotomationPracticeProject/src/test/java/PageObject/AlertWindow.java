package PageObject;

import java.time.Duration;

import org.openqa.selenium.Alert;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

public class AlertWindow extends BasePage {
	
	//WebDriver driver;
	
	public AlertWindow(WebDriver driver) {
		super(driver);

	}
	@FindBy(xpath = "//button[@onclick=\"myPromp()\"]")
	WebElement practiseAlertBtn;
	
	public void practiseAlertBtn() throws InterruptedException {
		practiseAlertBtn.click(); 
		Thread.sleep(1000);
		/*
		 * WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10)); Alert
		 * myalert = wait.until(ExpectedConditions.alertIsPresent());
		 * myalert.sendKeys("Welcome");
		 */
		
		
Alert myAlert=driver.switchTo().alert();
myAlert.sendKeys("Welcome");  
myAlert.accept();
}
}