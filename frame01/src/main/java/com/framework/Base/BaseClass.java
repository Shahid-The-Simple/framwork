package com.framework.Base;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.LockSupport;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.edge.EdgeDriver;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class BaseClass {

	protected static Properties prop;
	protected ChromeDriver driver;
	
	@BeforeSuite
	public void loadconfig() throws IOException {
		//load configuration file
				prop = new Properties();
				FileInputStream fis = new FileInputStream("C:\\shahid\\shahidWS\\Exinent automation\\frame01\\resources\\config.properties");
				prop.load(fis);
	}
	
	@BeforeMethod
	public void setup() throws IOException {
		System.out.println("Test case execution started");
		launchBrowser();
		configureBrowser();
		
	}
	//initialize browser defined in configuration file
		public void launchBrowser() {
		String browser = prop.getProperty("browser");
		
		if(browser.equalsIgnoreCase("chrome")) {
			//System.setProperty("webdriver.chrome.driver", "C:\\Users\\Shahid\\Downloads\\chromedriver-win64 (2)\\chromedriver-win64\\chromedriver.exe");
			driver = new ChromeDriver();
			System.out.println("Chrome browser launched");
		}
		else if(browser.equalsIgnoreCase("firefox")) {
			//System.setProperty("webdriver.gecko.driver", "path_to_geckodriver");
			driver = new ChromeDriver();
			System.out.println("Edge browser launched");
		}
		else {
			System.out.println("No browser defined in config file");
		}
		}
		//Implicit wait
		public void configureBrowser() {
		driver.manage().timeouts().implicitlyWait(java.time.Duration.ofSeconds(10));
		
		//Maximize window
		driver.manage().window().maximize();
		
		//Open URL
		driver.get(prop.getProperty("url"));
		
	}
	
	@AfterMethod
	public void tearDown() {
		try {
			driver.quit();
		} catch (Exception e) {
			System.out.println("Driver not closed: " + e.getMessage());
		}
	}
	// Getter method for prop
		public static Properties getProp() {
			return prop;
		}

		// Driver setter method
		public void setDriver(ChromeDriver driver) {
			this.driver = driver;
		}

		// Static wait for pause
		public void staticWait(int seconds) {
			LockSupport.parkNanos(TimeUnit.SECONDS.toNanos(seconds));
		}
	
}
