package PageObject;

import java.util.ArrayList;
import java.util.List;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.ui.Select;

public class PracticeLogin extends BasePage {

	//WebDriver driver;

	public PracticeLogin(WebDriver driver) {

		super(driver);
	}

	@FindBy(xpath = "//input[@id='name']")
	WebElement practFname;

	@FindBy(xpath = "//input[@id=\"email\"]")

	WebElement practEmail;

	@FindBy(xpath = "//input[@id=\"gender\"]")
	List<WebElement> practGender;

	// *[@id="practiceForm"]/div[3]/div/div/div[2]/input
	@FindBy(xpath = "//input[@id=\"mobile\"]")
	WebElement practPhoneNumb;

	@FindBy(xpath = "(//input[@id='dob'])[1]")
	WebElement practDateOfBirth;

	@FindBy(xpath = "//input[@id=\"subjects\"]")
	WebElement practSubject;

	@FindBy(xpath = "//input[@type='checkbox']")
	List<WebElement> practHobbies;

	@FindBy(xpath = "//input[@id=\"picture\"]")
	WebElement practPicture;

	@FindBy(xpath = "//textarea[@id=\"picture\"]")
	WebElement practAddress;

	@FindBy(xpath = "//select[@id=\"state\"]")
	WebElement practState;

	@FindBy(xpath = "//select[@id=\"city\"]")
	WebElement practCity;

	@FindBy(xpath = "//input[@value=\"Login\"]")
	WebElement practSubmitBtn;

	public void pFirstName(String pFname) {
		practFname.sendKeys(pFname);
	}

	public void pEmail(String plEmail) {
		practEmail.sendKeys(plEmail);
	}

	public void plGender(String value) {
		for (WebElement plLogin : practGender) {
			if (plLogin.getAttribute("name").equals(value)) {
				plLogin.click();
				break; // Stop after finding and clicking the correct radio button
			}
		}

	}

	public void plTele(String plTelePh) {
		practPhoneNumb.sendKeys(plTelePh);
	}

	public void DateOfBirth() {
		practDateOfBirth.sendKeys("01/29/1994");
	}

	public void practiceLoginSubject() {
		practSubject.sendKeys("Math");

	}

	public void practiceLoginHobbies() {
		for (int i = 0; i <= practHobbies.size(); i++) {
			if (i == 2) {

				practHobbies.get(i).click();
			}
			System.out.print("size" + practHobbies.size());
		}
	}

	public void practPictureLogin() {
		String filepath = " E:\\Selenium Notes.txt";
		practPicture.sendKeys(filepath);

	}

	public void practAddressLogin() {
		practAddress.sendKeys("90,Cantt Road Udai Ganj ");
	}

	public void practStateLogin() {
		Select state = new Select(practState);
		List<WebElement> option = state.getOptions();
		for (int i = 0; i <= option.size(); i++) {
			if (i == 1) {
				option.get(i).click();

			}
		}
	}

	public void practCityLogin() {
		Select city = new Select(practCity);
		city.selectByValue("Lucknow");
	}

	public void practSubmitBtnLogin() {
		practSubmitBtn.submit();

	}

	public List<String> plGender() {
		List<String> texts = new ArrayList();
		for (WebElement practGen : practGender) {
			texts.add(practGen.getText());
		}
		return texts;
	}
}
