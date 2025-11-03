Feature: Auto Loan Payment Calculator

 Background:
    Given user is on the Scotiabank Personal Banking home page

	@BookAppointment
  Scenario: Verify that user can navigate to Auto Loan Payment Calculator using hover
    When user hovers mouse over the "Loans & Lines of Credit" menu option
    And user clicks on the Auto Loan Payment Calculator link from the dropdown
    Then user should be navigated to the Auto Loan Payment Calculator page
    And the page title should contain "Auto Loan Payment Calculator"

  @BookAppointment
  Scenario Outline: Verify validation message when down payment exceeds vehicle price
   Given user is on the Auto Loan Payment Calculator page
    When user scrolls down to the calculator section
    And user enters "<vehiclePrice>" as vehicle price
    And user enters "<downPayment>" as down payment
    Then an error message "<expectedMessage>" should appear below the calculator

    Examples:
      | vehiclePrice | downPayment | expectedMessage                                   |
      | 25000        | 30000       | We can’t calculate your payment amount based on the numbers you provided. Please try again. |
      | 40000        | 45000       | We can’t calculate your payment amount based on the numbers you provided. Please try again. |