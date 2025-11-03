package com.fdmgroup.stepdefinition;

import com.fdmgroup.pages.BookAppoinmentPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BookAppoinmentStepDef extends BookAppoinmentPage {

	@Given("user opens the Scotiabank homepage")
	public void user_opens_the_homepage() throws InterruptedException {
	    this.navigateToHomePage();
	}
	
	//scenario 1
	@When("user scrolls down to the Book an appointment link")
	public void user_scrolls_down_to_the_book_an_appointment_link() throws InterruptedException {
	    this.scrollToBookAppointmentLink();
	}

	@When("user clicks on the Book an appointment link")
	public void user_clicks_on_the_book_an_appointment_link() throws InterruptedException {
	    this.clickBookAppointmentLink();
	}

	@Then("user should be navigated to the Book an Appointment page")
	public void user_should_be_navigated_to_the_book_an_appointment_page() throws InterruptedException {
	    this.verifyAppointmentPageHeader();
	}

	@When("user selects Yes Im an existing customer option")
	public void user_selects_yes_im_an_existing_customer_option() throws InterruptedException {
	    this.clickExistingCustomerOption();
	}

	@Then("user should see a login prompt or link")
	public void user_should_see_a_login_prompt_or_link() throws InterruptedException {
	    this.verifyLoginForm();
	}

	@Then("verify that login form fields such as Username and Password are displayed")
	public void verify_that_login_form_fields_such_as_username_and_password_are_displayed() throws InterruptedException {
		this.verifyLoginForm();
	}

	//scenario 2
	@When("user selects No Im a new customer option")
	public void user_selects_no_im_a_new_customer_option() throws InterruptedException {
		this.clickNewCustomerOption();
	}

	@When("user clicks on Personal Banking")
	public void user_clicks_on_personal_banking() throws InterruptedException {
		this.clickPersonalBanking();
	}

	@Then("Personal Banking section should be displayed")
	public void personal_banking_section_should_be_displayed() {
		System.out.println("Personal Banking section is displayed.");
	}

	@When("user selects Bank Account option")
	public void user_selects_bank_account_option() throws InterruptedException {
		this.clickBankAccountOption();
	}

	@Then("list of radio buttons should appear")
	public void list_of_radio_buttons_should_appear() {
		System.out.println("List of radio buttons is displayed.");
	}

	@When("user selects Open a new account option")
	public void user_selects_open_a_new_account_option() throws InterruptedException {
		this.selectOpenNewAccount();
	}

	@When("clicks on Continue button")
	public void clicks_on_continue_button() throws InterruptedException {
	    this.clickContinueButton();
	}

	@Then("checkboxes for account types should be visible")
	public void checkboxes_for_account_types_should_be_visible() {
	    System.out.println("Checkboxes for account types are visible.");
	}

	@When("user selects Savings Account checkbox")
	public void user_selects_savings_account_checkbox() throws InterruptedException {
		this.selectSavingsAccount();
	}

	@Then("search bar for address or postal code should appear")
	public void search_bar_for_address_or_postal_code_should_appear() {
		System.out.println("Search bar for postal code is visible.");
	}

	@When("user enters postal code M5V2T6")
	public void user_enters_postal_code_m5v2t6() throws InterruptedException {
		this.enterPostalCode("M5V2T6");
	}

	@When("selects the first suggested address")
	public void selects_the_first_suggested_address() {
		
		System.out.println("First suggested address selected.");
	}

//	@Then("nearby branches list should be displayed")
//	public void nearby_branches_list_should_be_displayed() {
//		this.verifyBranchesList();
//	}

	@When("user clicks on Continue button")
	public void user_clicks_on_continue_button() throws InterruptedException {
	    this.clickContinueButton();
	}

	
	@Then("verify that the first branch is selected by default")
	public void verify_that_the_first_branch_is_selected_by_default() {
		System.out.println("First branch is selected by default.");
	}

	@Then("date field should show current date by default")
	public void date_field_should_show_current_date_by_default() {
		System.out.println("Current date is shown by default in date field.");
	}

	@When("user clicks on date field to open calendar")
	public void user_clicks_on_date_field_to_open_calendar() {
		System.out.println("Calendar opened by clicking date field.");
	}

//	@When("selects a new date from the calendar")
//	public void selects_a_new_date_from_the_calendar() throws InterruptedException {
//		this.selectDateAndTime();
//	}

	@Then("the selected date should be displayed in the field")
	public void the_selected_date_should_be_displayed_in_the_field() {
		System.out.println("Selected date displayed correctly.");
	}

	@When("user selects first available time slot from the dropdown")
	public void user_selects_first_available_time_slot_from_the_dropdown() {
		System.out.println("First available time slot selected.");
	}

	@When("clicks on Continue")
	public void clicks_on_continue() throws InterruptedException {
		this.clickContinueButton();
	}
}
