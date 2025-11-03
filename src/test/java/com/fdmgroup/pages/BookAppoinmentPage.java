package com.fdmgroup.pages;

import java.time.Duration;
import java.util.List;

import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;
import org.openqa.selenium.support.ui.WebDriverWait;

import com.fdmgroup.data.DataFile;
import com.fdmgroup.stepdefinition.Hooks;

public class BookAppoinmentPage {

    private final WebDriver driver;
    private final WebDriverWait wait;
    private final JavascriptExecutor js;

    public BookAppoinmentPage() {
        this.driver = Hooks.driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        this.js = (JavascriptExecutor) driver;
        PageFactory.initElements(driver, this);
    }

    @FindBy(xpath = "//span[contains(text(),'Book an appointment')]")
    private WebElement bookAppointmentLink;

    @FindBy(xpath = "//div[contains(text(),'Book an appointment')]")
    private WebElement appointmentPageHeader;

    @FindBy(xpath = "//button//*[contains(text(),'Yes, I’m an existing customer')]")
    private WebElement existingCustomerOption;

    @FindBy(xpath = "//button//*[contains(text(),'No, I’m a new customer')]")
    private WebElement newCustomerOption;

    @FindBy(xpath = "//button//*[contains(text(),'Personal Banking')]")
    private WebElement personalBankingButton;

    @FindBy(xpath = "//button[contains(.,'Bank Account')]")
    private WebElement bankAccountOption;

    @FindBy(xpath = "//label[contains(.,'Open a new account')]")
    private WebElement openNewAccountRadio;

    @FindBy(xpath = "//button[contains(.,'Continue')]")
    private WebElement continueButton;

    @FindBy(xpath = "//label[contains(.,'Savings account')]")
    private WebElement savingsAccountCheckbox;

    @FindBy(xpath = "//input[@placeholder='Search']")
    private WebElement postalCodeInput;

    @FindBy(xpath = "//div[@class='pac-item'][1]")
    private WebElement firstAddressSuggestion;

    @FindBy(xpath = "(//div[contains(@class,'branch-item')])[1]")
    private WebElement firstBranchItem;

    // keep the existing dateField locator for compatibility; calendar code may use a different id
    @FindBy(xpath = "//input[@placeholder='MM/DD/YYYY']")
    private WebElement dateField;

    @FindBy(xpath = "//select[@id='oab-time-picker']")
    private WebElement timeSlotDropdown;

    @FindBy(xpath = "//button[@id='signIn']")
    private WebElement signInButton;

    @FindBy(xpath = "//div[@id='UsernameTextField__errors-usernameInput']")
    private WebElement ErrorMessage;

    public void navigateToHomePage() throws InterruptedException {
        driver.navigate().to(DataFile.scotiaBank);
        driver.manage().window().maximize();
        Thread.sleep(2000);
    }

    public void scrollToBookAppointmentLink() throws InterruptedException {
        js.executeScript("arguments[0].scrollIntoView({behavior:'smooth',block:'center'});", bookAppointmentLink);
        Thread.sleep(2000);
    }

    public void clickBookAppointmentLink() throws InterruptedException {
        Thread.sleep(2000);
        bookAppointmentLink.click();
        System.out.println("debug: clicked on Book an appointment link");
    }

    public void verifyAppointmentPageHeader() throws InterruptedException {
        Thread.sleep(2000);
        if (appointmentPageHeader.isDisplayed()) {
            System.out.println("Navigated to Book an Appointment page successfully.");
        } else {
            System.out.println("Failed to navigate to Book an Appointment page.");
        }
    }

    public void clickExistingCustomerOption() throws InterruptedException {
        Thread.sleep(2000);
        existingCustomerOption.click();
    }

    public void verifyLoginForm() throws InterruptedException {
        Thread.sleep(1500);
        signInButton.click();
        Thread.sleep(500);
        if (ErrorMessage.isDisplayed() == true) {
            System.out.println("Login form with Username and Password is visible.");
        } else {
            System.out.println("Login form is not visible.");
        }
    }

    // ----- Scenario 2: New Customer -----

    public void clickNewCustomerOption() throws InterruptedException {
        Thread.sleep(2000);
        newCustomerOption.click();
        System.out.println("Clicked No, I'm a new customer.");
    }

    public void clickPersonalBanking() throws InterruptedException {
        Thread.sleep(2000);
        personalBankingButton.click();
        System.out.println("Clicked on Personal Banking option.");
    }

    public void clickBankAccountOption() throws InterruptedException {
        Thread.sleep(2000);
        bankAccountOption.click();
        System.out.println("Clicked on Bank Account option.");
    }

    public void selectOpenNewAccount() throws InterruptedException {
        Thread.sleep(2000);
        openNewAccountRadio.click();
        System.out.println("Selected Open a new account option.");
    }

    public void clickContinueButton() throws InterruptedException {
        Thread.sleep(2000);
        continueButton.click();
        System.out.println("Clicked Continue button.");
    }

    public void selectSavingsAccount() throws InterruptedException {
        Thread.sleep(2000);
        savingsAccountCheckbox.click();
        System.out.println("Selected Savings Account checkbox.");
    }

    public void enterPostalCode(String postalCode) throws InterruptedException {
        Thread.sleep(3000);
        postalCodeInput.sendKeys(postalCode);
        Thread.sleep(5000);
        firstAddressSuggestion.click();
        Thread.sleep(5000);
        System.out.println("Entered postal code and selected first address suggestion.");
        clickContinueButton();
        Thread.sleep(5000);
    }

    public void verifyBranchesList() {
        if (firstBranchItem.isDisplayed()) {
            System.out.println("Nearby branches are displayed. First branch selected by default.");
        } else {
            System.out.println("Branch list not displayed properly.");
        }
    }

    // New: calendar selection method adapted from CalendarHandler (uses explicit waits and Select)
    public void selectDate(String monthName, String year, String day) throws InterruptedException {
        // Try to open date picker using known id first; fall back to the placeholder input
        By dateInputBy = By.id("oab-start-input");
        if (driver.findElements(dateInputBy).isEmpty()) {
            dateInputBy = By.xpath("//input[@placeholder='MM/DD/YYYY']");
        }

        wait.until(ExpectedConditions.elementToBeClickable(dateInputBy));
        WebElement dateInput = driver.findElement(dateInputBy);
        dateInput.click();

        // Wait for month and year selects to be visible
        By monthSelectBy = By.xpath("//select[@aria-label='select month']");
        By yearSelectBy = By.xpath("//select[@aria-label='select year']");

        wait.until(ExpectedConditions.visibilityOfElementLocated(monthSelectBy));
        wait.until(ExpectedConditions.visibilityOfElementLocated(yearSelectBy));

        WebElement monthDropdown = driver.findElement(monthSelectBy);
        WebElement yearDropdown = driver.findElement(yearSelectBy);

        Select monthSelect = new Select(monthDropdown);
        Select yearSelect = new Select(yearDropdown);

        // Select desired month and year
        monthSelect.selectByVisibleText(monthName);
        yearSelect.selectByVisibleText(year);

        // small pause to allow calendar to refresh
        Thread.sleep(1000);

        // Locate all active date buttons
        List<WebElement> dates = driver.findElements(
            By.xpath("//table[contains(@class,'canvas-calendar__dates')]//button[not(@disabled)]")
        );

        for (WebElement dateElem : dates) {
            if (dateElem.getText().trim().equals(day)) {
                wait.until(ExpectedConditions.elementToBeClickable(dateElem));
                dateElem.click();
                break;
            }
        }

        // Click OK button to confirm date selection
        By okButtonBy = By.xpath("//button[.//span[text()='Ok']]");
        wait.until(ExpectedConditions.elementToBeClickable(okButtonBy));
        driver.findElement(okButtonBy).click();

        // wait for date picker to disappear
        wait.until(ExpectedConditions.invisibilityOfElementLocated(okButtonBy));
    }

    // Updated: parameterized selectDateAndTime that delegates to selectDate
    public void selectDateAndTime(String monthName, String year, String day) throws InterruptedException {
        selectDate(monthName, year, day);

        // after selecting date, open time dropdown if present
        try {
            wait.until(ExpectedConditions.elementToBeClickable(timeSlotDropdown));
            timeSlotDropdown.click();
            System.out.println("Selected new date and time slot.");
        } catch (Exception e) {
            System.out.println("Time slot dropdown not available or clickable: " + e.getMessage());
        }
    }

}