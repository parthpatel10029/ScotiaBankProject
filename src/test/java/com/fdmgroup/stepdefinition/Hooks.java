package com.fdmgroup.stepdefinition;

import org.openqa.selenium.WebDriver;

import com.fdmgroup.data.DataFile;
import com.fdmgroup.pages.bankAccountPage;
import com.fdmgroup.utilities.DriverUtilities;

import io.cucumber.java.AfterAll;
import io.cucumber.java.BeforeAll;

public class Hooks {
	
	static DriverUtilities driverUtilities;
	public static WebDriver driver;
	//static AllOrdersPage allOrdersPage;
	static bankAccountPage clickONBankAccountOption;
	
	
	@BeforeAll
	public static void init() {
	//setting up driver	
	driverUtilities = DriverUtilities.getInstance();
	driver = driverUtilities.getDriver();
		
	//page initialization
	clickONBankAccountOption = new bankAccountPage();
		
	driver.manage().window().maximize();
	
	//navigation
	driver.navigate().to(DataFile.scotiaBank);
	}
	
	
	@AfterAll
	public static void tearDown() {
		
		if(driver != null) {
			driver.quit();
			
		}
	
	}	
	
	
	
	
	
	
	
	
	
}
