package TestCases;

import java.time.Duration;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.commons.lang3.RandomUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;
import org.testng.annotations.Test;

import PageObject.HomePage;
import PageObject.RegistrationPage;
import testBase.BaseClass;

public class TC1_AccountRegistrationPage extends BaseClass {

	
	@Test
	public void testRegistration() {
		System.out.print("test");

		/// logger.info("***STARTIMG TC01 REGISTRATION***");

		HomePage hp = new HomePage(driver);
		// logger.info("***CLICKING ON FORMLINK***");
		hp.formClick();
		// logger.info("***CLICKING ON REGISTERLINK***");
		hp.registerClick();
		System.out.print("register  link");

		RegistrationPage rp = new RegistrationPage(driver);
		System.out.print("registration start");
		rp.firsdtName(randomeString());
		rp.lastName(randomeString());
		rp.usrName(randomeString() + "@gmail.com");
		rp.passWord("Qwerty@12");
		rp.registerBtn();
		// logger.error("Test Failed" +e.getMessage());

	}

	
}
