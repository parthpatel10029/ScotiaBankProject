Feature: View Bank Account Offers
  In order to learn about Scotiabank account types
  As a website visitor
  I want to view different bank account offers and their details

	@BookAppointment
  Scenario: View details of The Ultimate Package account
    Given user is on the Scotiabank Personal Banking home page
    When user scrolls to the "Bank Accounts" section
    And  user clicks on Bank Accounts button
    Then user should see all different types of bank accounts
    And clicks on "The Ultimate Package"
    Then the page should display details about "The Ultimate Package"
    
    
    @BookAppointment
    Scenario: Navigate back to home page from The Ultimate Package page
    Given user is on The Ultimate Package account details page
    When user clicks on the Scotiabank logo in the top banner
    Then user should be redirected to the Scotiabank Personal Banking home page
    And the home page link should be visible in the URL