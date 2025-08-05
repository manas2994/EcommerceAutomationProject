package testBase;

import java.io.File;
import java.time.Duration;
import java.util.concurrent.TimeUnit;

import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.chrome.ChromeOptions;
import org.openqa.selenium.edge.EdgeDriver;
import org.openqa.selenium.edge.EdgeOptions;
import org.openqa.selenium.remote.DesiredCapabilities;
import org.testng.annotations.AfterClass;
import org.testng.annotations.BeforeClass;
import org.testng.annotations.Parameters;

import com.beust.jcommander.Parameter;



public class BaseClass {
	
	 public  WebDriver driver;
	 // public Logger logger;
	  
	  @BeforeClass  
	//  @Parameters({"browser"}) 
	 public void  setup() throws InterruptedException {
	  
	  
//	  logger=LogManager.getLogger(this.getClass());
	  System.out.println("setup method");

	  		//https://www.tutorialspoint.com/selenium/practice/date-picker.php
	  Thread.sleep(5000);	 
	  
			ChromeOptions options = new ChromeOptions(); 
		// extension_path = "./Extensions/uBlock";
		
		
		  options.addArguments("--no-sandbox");
		  options.addArguments("--disable-dev-shm-usage");
		  options.addArguments("--remote-allow-origins=*");
	    options.setBinary("E:/chromedriver_win32/LICENSE.chromedriver");
		 
		/*
		 * String chromeDriverPath =
		 * WebDriverManager.chromedriver().getDownloadedDriverPath();
		 * options.setBinary(chromeDriverPath );
		 */
		 
		//  options.setExperimentalOption("useAutomationExtension", false);
	
	    
	//	 options.addArguments("--load-extension=C:/Users/Dell/Desktop/uBlock-Chrome-Web-Store.crx");
		
	
	/*
	 * String adBlockExtensionPath
	 * ="./Extensions/AdBlock-—-block-ads-across-the-web-Chrome-Web-Store.crx" ;
	 */
	 
	
	
	  options.addExtensions(new
	  File("./Extensions/AdBlock-—-block-ads-across-the-web-Chrome-Web-Store.crx"))
	  ;
	
	 
	      driver= new  ChromeDriver(options);
	      
		  driver.manage().deleteAllCookies();

		  driver.manage().timeouts().implicitlyWait(Duration.ofSeconds(10));
		  driver.get("https://www.globalsqa.com/demo-site");
		  driver.manage().window().maximize();
		  
	  
		/*
		 * switch(br.toLowerCase()) { case "chrome": driver=new ChromeDriver(); case
		 * "edge" : driver=new EdgeDriver(); //default
		 * System.out.println("Invalid Browser Name"); return; }
		 */
		 
	  
	  }
		
		
		/* @AfterClass public void tearDown() { driver.close(); } */
		 
	
	  
	  // driver=new ChromeDriver(); driver.manage().deleteAllCookies();
	  
	  
	 
	

	  public String randomeString()
		{
			String generatedString=RandomStringUtils.randomAlphabetic(5);
			return generatedString;
		}

	public String randomAlphabet() {
		String ranAlphabet = RandomStringUtils.randomAlphabetic(5);

		return ranAlphabet;

	}

	public String randomNumeric() {
		String generatedTelephone = RandomStringUtils.randomNumeric(10);

		return generatedTelephone;

	}
}
