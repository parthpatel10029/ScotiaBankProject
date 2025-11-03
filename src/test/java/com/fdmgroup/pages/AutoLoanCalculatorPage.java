package com.fdmgroup.pages;

import java.time.Duration;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.interactions.Actions;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fdmgroup.stepdefinition.Hooks;

public class AutoLoanCalculatorPage {

	WebDriver driver;
	//WebElement iframe = Hooks.driver.findElement(By.xpath("//iframe[contains(@src,'auto-loan-calculator')]"));
    WebDriverWait wait;
    Actions actions;
    JavascriptExecutor js;

    public AutoLoanCalculatorPage() {
        this.driver = Hooks.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.actions = new Actions(driver);
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }
    
    
    
    /*@FindBy(xpath = "//div[contains(@ng-controller,'monthlyPaymentCalcController')]")
    private WebElement sectionElement;*/
    
    @FindBy(xpath = "//span[contains(text(),'Loans & Lines of Credit')]")
	private WebElement loansMenu;

	@FindBy(xpath = "//ul//*[contains(text(),'Auto loan payment calculator')]")
	private WebElement autoLoanCalculatorLink;

//	@FindBy(xpath = "//iframe[contains(@src,'auto-loan-payment-calculator')]")
//	private WebElement loanCalculatorIframe;
//    
	
	@FindBy(xpath = "//iframe[@title='Auto loan payment calculator']")
	private WebElement loanCalculatorIframe;
	
    @FindBy(xpath = "//div[contains(@class,'embed-responsive embed-scrollable embed-responsive-1by1')]")
    private WebElement sectionElement;
    
    @FindBy(xpath ="//*[@id=\"slider-input-mpc-cp\"]")
    private WebElement vehiclePriceInput;
    
    @FindBy(xpath ="//*[@id=\"slider-input-mpc-dp\"]")
    WebElement downPaymentInput;
    
    @FindBy(xpath ="//*[contains(text(),\"We can’t calculate your payment amount based on the numbers you provided.\")]")
    WebElement errorMessageLocator;
	
    
    
    public void hoverOverLoansMenu() throws InterruptedException {
       
            By loansMenu = By.xpath("//span[contains(text(),'Loans & Lines of Credit')]");
            WebElement menuElement = wait.until(ExpectedConditions.visibilityOfElementLocated(loansMenu));
            
            
            // Scroll into view (sometimes fixed headers hide it)
            js.executeScript("arguments[0].scrollIntoView(true);", menuElement);
            Thread.sleep(1000); // small stability delay

            // Perform hover using Actions class
            actions.moveToElement(menuElement).perform();
            Thread.sleep(2000); // wait for any dropdown to appear
            
            System.out.println("Hovered over 'Loans & Lines of Credit' menu option successfully.");
    	
//    	wait.until(ExpectedConditions.visibilityOf(loansMenu));
//		js.executeScript("arguments[0].scrollIntoView(true);", loansMenu);
//		Thread.sleep(1000);
//		actions.moveToElement(loansMenu).perform();
//		Thread.sleep(1500);
//        
    }

    
    
    
    public void clickAutoLoanCalculatorLink() throws InterruptedException {
        
//           WebElement calculatorLink = driver.findElement(By.xpath("//ul//*[contains(text(),\"Auto loan payment calculator\")]"));
//            WebElement linkElement = wait.until(ExpectedConditions.elementToBeClickable(calculatorLink));
//
//            linkElement.click();
//
//            wait.until(ExpectedConditions.urlContains("auto-loan-calculator"));
//            System.out.println("Clicked on 'Auto Loan Payment Calculator' link and navigated successfully.");
    	
    	wait.until(ExpectedConditions.elementToBeClickable(autoLoanCalculatorLink));
		autoLoanCalculatorLink.click();
		Thread.sleep(3000);
		wait.until(ExpectedConditions.urlContains("auto-loan-payment-calculator"));
    	
    	
        } 
    
    
    
    public void verifyNavigationToCalculatorPage() {
    			try {
			String currentUrl = driver.getCurrentUrl();
			if (currentUrl.contains("auto-loan-payment-calculator")) {
				System.out.println("Successfully navigated to the Auto Loan Payment Calculator page.");
			} else {
				System.out.println("Navigation to Auto Loan Payment Calculator page failed. Current URL: " + currentUrl);
			}
		} catch (Exception e) {
			System.out.println("Error verifying navigation to Auto Loan Calculator page: " + e.getMessage());
		}
	}
    
    
    public void verifyPageTitle() {
			String pageTitle = driver.getCurrentUrl();
			if (pageTitle.contains("auto-loan-payment-calculator")) {
				System.out.println("User is on the correct page: " + pageTitle);
			} else {
				System.out.println("User is not on the correct Page: " + pageTitle);
			}
		} 
		
    public void navigateToAutoLoanCalculatorPage() throws InterruptedException {
		
    	this.hoverOverLoansMenu();
    		    this.clickAutoLoanCalculatorLink();   	
    	
		}
  
    /*
    //scrolling and handling iframe
    public void scrollToCalculatorSection() throws InterruptedException {

    	WebDriver driver = Hooks.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        JavascriptExecutor js = (JavascriptExecutor) driver;
    	
        // Scroll into view within the iframe
        js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sectionElement);
        Thread.sleep(1000); // small visual delay
        
    	WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(By.xpath("//iframe[contains(@src, 'auto-loan-payment-calculator')]"))
            );

            // Switch to the iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to Auto Loan Calculator iframe.");

            //  Locate the calculator section inside the iframe
            WebElement sectionElement = wait.until(
                ExpectedConditions.visibilityOfElementLocated(By.xpath("//section[contains(@id,'panel-monthly-payment')]"))
            );

        

            System.out.println("Scrolled to the Auto Loan Calculator section successfully.");

    	//Switch to the iframe
        driver.switchTo().frame(iframe);
        System.out.println("Switched to Auto Loan Calculator iframe.");

			// Scroll into view
    		Thread.sleep(2000); // small stability delay
			js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", sectionElement);
			Thread.sleep(1500); // small delay to see scroll

			System.out.println("Scrolled to the Auto Loan Calculator section successfully.");
		}
 */   
    
    
   /*
    public void scrollToCalculatorSection() throws InterruptedException {
        WebDriver driver = Hooks.driver;
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        JavascriptExecutor js = (JavascriptExecutor) driver;

        try {
        
        
            // Wait for iframe to be present
            WebElement iframe = wait.until(
                ExpectedConditions.presenceOfElementLocated(
                    By.xpath("//iframe[contains(@src,'auto-loan-payment-calculator')]")
                )
            );

            // Scroll iframe into view (so it’s visible on screen)
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", iframe);
            Thread.sleep(1000);

            // Switch to iframe
            driver.switchTo().frame(iframe);
            System.out.println("Switched to Auto Loan Calculator iframe.");

            // Wait for calculator area to load (use visible div inside iframe)
            WebElement calculatorContainer = wait.until(
                ExpectedConditions.visibilityOfElementLocated(
                    By.xpath("//div[contains(@class,'loan-calculator') or contains(@id,'calculator')]")
                )
            );

            // Scroll inside iframe to make calculator visible
            js.executeScript("arguments[0].scrollIntoView({behavior: 'smooth', block: 'center'});", calculatorContainer);
            Thread.sleep(1000);

            System.out.println("Scrolled to the Auto Loan Calculator section successfully.");

        } catch (Exception e) {
            System.out.println("Error while scrolling to calculator section: " + e.getMessage());
        }
    }*/

    //scrollong and switching to iframe
    public void scrollAndSwitchToCalculatorFrame() throws InterruptedException {
		wait.until(ExpectedConditions.presenceOfElementLocated(
				By.xpath("//iframe[contains(@src,'auto-loan-payment-calculator')]")));
		js.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", loanCalculatorIframe);
		Thread.sleep(2000);
		driver.switchTo().frame(loanCalculatorIframe);
		System.out.println("Switched to Auto Loan Calculator iframe successfully.");
	}
    
    
    //calss to enter vehicle price
    public void enterVehiclePrice(String price) throws InterruptedException {
    
    	wait.until(ExpectedConditions.visibilityOf(vehiclePriceInput));
    	vehiclePriceInput.clear();
    	Thread.sleep(1000); // sleep to see the process
    	vehiclePriceInput.sendKeys(price);
    	System.out.println("to check if class is called and to debug");
    
    }
    
    
    
    //class to enter down payment
	public void enterDownPayment(String downPayment) throws InterruptedException {
		
		wait.until(ExpectedConditions.visibilityOf(downPaymentInput));
		downPaymentInput.clear();
		Thread.sleep(1000); // sleep to see the process
		downPaymentInput.sendKeys(downPayment);
		System.out.println("to check if class is called and to debug");
		
	}

	
		//class to verify error message
			public void verifyErrorMessage(String expectedMessage) {
				
		String actualMessage = errorMessageLocator.getText();
		if (actualMessage.equals(expectedMessage)) {
			System.out.println("Error message verification testsuccessfully: " + actualMessage);
		} else {
			System.out.println("Error message verification test failed. Expected: " + expectedMessage + ", but got: " + actualMessage);
		}
	
			}
			
			
		//switch back to main page
				public void switchBackToMainPage() {
		driver.switchTo().defaultContent();
		System.out.println("user back to the main page content.");
	}
			
			
	
	
}
    
    
  
    
