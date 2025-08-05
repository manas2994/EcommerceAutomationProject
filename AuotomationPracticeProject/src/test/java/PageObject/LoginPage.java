package PageObject;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;



public class LoginPage extends BasePage {
	
	WebDriver driver;
	
	 public LoginPage(WebDriver driver){
		super(driver);
		
		
	}
	  @FindBy(xpath="//a[normalize-space()='Login']") WebElement LoginPage;
	  
	  @FindBy(xpath="//input[@id='email']") WebElement email;
	  
	  @FindBy(xpath="//*[@id=\"password\"]") WebElement passWrd;
	  
	  
	 public void login() {
		 LoginPage.click();
		 
	 }
	  void  email(String email1) {
		  email.sendKeys(email1);
	  }
	   void passwrd() {
		   passWrd.sendKeys(null);
	   }

}
