package com.fdmgroup.stepdefinition;

import static org.junit.Assert.assertEquals;

import com.fdmgroup.data.DataFile;
import com.fdmgroup.pages.bankAccountPage;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;

public class BankAccountsTypeDetailsStepDef {
	static bankAccountPage bankAccountPage = new bankAccountPage();
	
	@Given("user is on the Scotiabank Personal Banking home page")
	public void user_is_on_the_scotiabank_personal_banking_home_page() throws InterruptedException {
	    Hooks.driver.navigate().to(DataFile.scotiaBank);
	    Thread.sleep(2000);
	}

	@When("user scrolls to the {string} section")
	public void user_scrolls_to_the_section(String string) throws InterruptedException {
	    bankAccountPage bankAccountPage = new bankAccountPage();
		bankAccountPage.scrollToAccountsSection();
	}

	@When("user clicks on Bank Accounts button")
	public void user_clicks_on_bank_accounts_button() throws InterruptedException {
		bankAccountPage.clickONBankAccountOption();
	}

	@Then("user should see all different types of bank accounts")
	public void user_should_see_all_different_types_of_bank_accounts() {
	    assertEquals(DataFile.BankAccountsSection, Hooks.driver.getCurrentUrl());
	}

	@When("clicks on {string}")
	public void clicks_on(String string) throws InterruptedException {
	    bankAccountPage.scrollToUltimatePackage();
	    Thread.sleep(2000);
	    bankAccountPage.clickOnUltimatePackageOption();
	    
	}

	@Then("the page should display details about {string}")
	public void the_page_should_display_details_about(String string) {
	    assertEquals(DataFile.UltimateBanner,bankAccountPage.getUltimateBannerText());
	}

	
	@Given("user is on The Ultimate Package account details page")
	public void user_is_on_the_ultimate_package_account_details_page() throws InterruptedException {
		Hooks.driver.navigate().to(DataFile.scotiaBank);
	    Thread.sleep(2000);
	    bankAccountPage.scrollToAccountsSection();
	    bankAccountPage.clickONBankAccountOption();
	    bankAccountPage.scrollToUltimatePackage();
	    bankAccountPage.clickOnUltimatePackageOption();
	}

	@When("user clicks on the Scotiabank logo in the top banner")
	public void user_clicks_on_the_scotiabank_logo_in_the_top_banner() {
	    bankAccountPage.clickOnScotiaBankLogo();
	}

	@Then("user should be redirected to the Scotiabank Personal Banking home page")
	public void user_should_be_redirected_to_the_scotiabank_personal_banking_home_page() {
	    assertEquals(DataFile.scotiaBank, Hooks.driver.getCurrentUrl());
	}

	@Then("the home page link should be visible in the URL")
	public void the_home_page_link_should_be_visible_in_the_url() {
	    assertEquals(DataFile.scotiaBank, Hooks.driver.getCurrentUrl());
	}

	
	
	
}
