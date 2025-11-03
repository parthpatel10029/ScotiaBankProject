package com.fdmgroup.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fdmgroup.stepdefinition.Hooks;

public class bankAccountPage {

	public bankAccountPage() {
		PageFactory.initElements(Hooks.driver, this);
	}
	
	
	@FindBy(xpath = "//*[@id='nav-item-1']")
	private WebElement accountsSection;
	
	@FindBy(xpath = "//a[@href='/ca/en/personal/bank-accounts/chequing-accounts/ultimate-package.html' and @id]")
	private WebElement ultimatePackageSection;
	
	@FindBy(xpath = "//h1[contains(text(),'Ultimate Package')]")
	private WebElement ultimateBanner;

	@FindBy(xpath = "//a[@class='h--logo']")
	private WebElement scotiaBankLogo;
	
	@FindBy(xpath = "//*[@id='nav-item-1']")
	WebElement bankAccountOption; 
	
	
	
	public void scrollToAccountsSection() throws InterruptedException {
			
		WebDriver driver = Hooks.driver;
		WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Thread.sleep(2000);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='nav-item-1']\"")));
	    
		// Use JavaScriptExecutor to scroll that element into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", accountsSection);
        
        Thread.sleep(1500);
        System.out.println("Scrolled to the Bank Accounts section successfully.");
	}
	
	
	public void scrollToUltimatePackage() throws InterruptedException {
		
		WebDriver driver = Hooks.driver;
		//WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
		
		Thread.sleep(2000);
		//wait.until(ExpectedConditions.visibilityOfElementLocated(By.xpath("//*[@id='nav-item-1']\"")));
		
		// Use JavaScriptExecutor to scroll that element into view
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", ultimatePackageSection);
        
        Thread.sleep(1500);
        System.out.println("Scrolled to the UltimatePackage section successfully.");
	}
	
	
	
	public void clickONBankAccountOption() throws InterruptedException {		
		Thread.sleep(2000);
		bankAccountOption.click();
		System.out.println("Clicked on Bank Account option successfully.");
	}

	
	public void clickOnUltimatePackageOption() throws InterruptedException {
		Thread.sleep(1000);
		ultimatePackageSection.click();
	}


	public String getUltimateBannerText() {
		return ultimateBanner.getText();
	}


	public void clickOnScotiaBankLogo() {
		scotiaBankLogo.click();
		
	}

	
	
	
	
	
	
}
