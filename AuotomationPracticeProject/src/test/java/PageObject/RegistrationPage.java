
  package PageObject;
  
  import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver; import org.openqa.selenium.WebElement;
import org.openqa.selenium.devtools.idealized.Javascript;
import org.openqa.selenium.support.FindBy;
  
 
  
  public class RegistrationPage extends BasePage {
  
  WebDriver driver;
  
  public RegistrationPage(WebDriver driver) { super(driver);
  
  }
  
  @FindBy(xpath="//input[@id='firstname']") WebElement firstName;
  
  @FindBy(xpath="//input[@id='lastname']") WebElement lastName;
  
  @FindBy(xpath="//input[@id='username']") WebElement usrName;
  
  @FindBy(xpath="//input[@id='password']") WebElement passWrd;
  
  @FindBy(xpath="//input[@value='Register']") WebElement registerBtn;
  
  @FindBy(xpath="//a[normalize-space()='Back to Login']") WebElement bckToLogin;
  
 
  
  public void firsdtName(String fname) {
	   
	   firstName.sendKeys(fname);
   }
  
  public  void lastName(String lname) {
    	lastName.sendKeys(lname);
    	}
  public  void usrName(String usrname) {
    	usrName.sendKeys(usrname);
    	}
  public  void passWord(String passwrd) {
    	usrName.sendKeys(passwrd);
    	}
  public  void registerBtn() {
	 
    	registerBtn.click();
    	}
  }
 