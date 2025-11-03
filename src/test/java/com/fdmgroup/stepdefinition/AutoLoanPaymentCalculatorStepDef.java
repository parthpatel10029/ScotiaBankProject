package com.fdmgroup.stepdefinition;

import com.fdmgroup.pages.AutoLoanCalculatorPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class AutoLoanPaymentCalculatorStepDef extends AutoLoanCalculatorPage {

	
	@When("user hovers mouse over the {string} menu option")
	public void user_hovers_mouse_over_the_menu_option(String string) throws InterruptedException {
		this.hoverOverLoansMenu();		
		
	}

	@When("user clicks on the Auto Loan Payment Calculator link from the dropdown")
	public void user_clicks_on_the_auto_loan_payment_calculator_link_from_the_dropdown() throws InterruptedException {
	    this.clickAutoLoanCalculatorLink();
	}

	@Then("user should be navigated to the Auto Loan Payment Calculator page")
	public void user_should_be_navigated_to_the_auto_loan_payment_calculator_page() {
		this.verifyNavigationToCalculatorPage();
	}

	@Then("the page title should contain {string}")
	public void the_page_title_should_contain(String string) {
	    this.verifyPageTitle();
	}


	@Given("user is on the Auto Loan Payment Calculator page")
	public void user_is_on_the_auto_loan_payment_calculator_page() throws InterruptedException {
		this.hoverOverLoansMenu();
		this.clickAutoLoanCalculatorLink();
	    
	}

	@When("user scrolls down to the calculator section")
	public void user_scrolls_down_to_the_calculator_section() throws InterruptedException {
		this.scrollAndSwitchToCalculatorFrame();
	}

	@When("user enters {string} as vehicle price")
	public void user_enters_as_vehicle_price(String vehiclePrice) throws InterruptedException {
	    this.enterVehiclePrice(vehiclePrice);
	}

	@When("user enters {string} as down payment")
	public void user_enters_as_down_payment(String downPayment) throws InterruptedException {
	    this.enterDownPayment(downPayment);
	}

	@Then("an error message {string} should appear below the calculator")
	public void an_error_message_should_appear_below_the_calculator(String expectedMessage) {
	    this.verifyErrorMessage(expectedMessage);
	    this.switchBackToMainPage();
	}

	
	
	
}
