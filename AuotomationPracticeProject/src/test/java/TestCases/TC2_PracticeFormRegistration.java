package TestCases;

import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.PracticeLogin;
import testBase.BaseClass;

public class TC2_PracticeFormRegistration extends BaseClass{
	
	
	
	@Test
	public void practiceRegistration() {
		
		System.out.print("Test");
		HomePage hp=new HomePage(driver);
		System.out.print("Inside Home est");
		hp.formClick();
		hp.practiceFormClick();
		
		PracticeLogin pl=new PracticeLogin(driver);
		pl.pFirstName(randomeString());
		pl.pEmail(randomeString()+"@gmail.com");
		pl.plGender("gender");
		
		
		pl.plTele(randomNumeric());
		
		pl.DateOfBirth();
		pl.practiceLoginSubject();
		pl.practiceLoginHobbies();
		pl.practPictureLogin();
		pl.practAddressLogin();
		pl.practStateLogin();
		pl.practStateLogin();
		pl.practCityLogin();
		pl.practSubmitBtnLogin();
		
	}
	
	

}
