package com.fdmgroup.utilities;

import java.util.Properties;
import java.io.FileInputStream;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.firefox.FirefoxDriver;

public class DriverUtilities {

	private static DriverUtilities driverUtilities;
	private WebDriver driver;
	
	private DriverUtilities() {
		// Private constructor to prevent instantiation
		super();
	}
	
	public static DriverUtilities getInstance() {
		if(driverUtilities == null) {
			if(driverUtilities == null) {
				driverUtilities = new DriverUtilities();
			}
		}
		return driverUtilities;
	}
	
	public WebDriver getDriver() {
		
		if(driver == null) {
			createDriver();
		}
		return driver;
	}

	private void createDriver() {
		// TODO Auto-generated method stub
		String driverName = getDriverName();
		switch(driverName) {
		case "chrome":
			this.driver = new ChromeDriver();
			break;
		case "firefox":
			this.driver= new FirefoxDriver();
			default:
			System.out.println("No valid driver found");
				break;
		}
	}

	private String getDriverName() {
		String driverName = "";
		Properties config = new Properties();
		try {
			config.load(new FileInputStream("src/test/resources/config.properties"));
		} catch (Exception e) {
			e.printStackTrace();
		}
		return config.getProperty("browser");
	}
	
	
	
}
