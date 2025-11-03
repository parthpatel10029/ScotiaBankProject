Feature: Book an Appointment
 
    @BookAppointment
    Scenario: Existing customer is asked to log in when booking an appointment
	Given user opens the Scotiabank homepage
    When user scrolls down to the Book an appointment link
    And user clicks on the Book an appointment link
    Then user should be navigated to the Book an Appointment page
    When user selects Yes Im an existing customer option
    Then user should see a login prompt or link
    And verify that login form fields such as Username and Password are displayed
    
    
    
    @BookAppointment
    Scenario: New customer books appointment for opening a new Savings Account
    Given user is on the Scotiabank Personal Banking home page
    When user scrolls down to the Book an appointment link
    And user clicks on the Book an appointment link
    Then user should be navigated to the Book an Appointment page
    When user selects No Im a new customer option
    And user clicks on Personal Banking
    Then Personal Banking section should be displayed

    When user selects Bank Account option
    Then list of radio buttons should appear

    When user selects Open a new account option
    And clicks on Continue button
    Then checkboxes for account types should be visible

    When user selects Savings Account checkbox
    And clicks on Continue button
    Then search bar for address or postal code should appear

   When user enters postal code M5V2T6
   And selects the first suggested address
   #Then nearby branches list should be displayed
   #And verify that the first branch is selected by default

  		#When  user clicks on Continue button
  		Then date field should show current date by default

    When user clicks on date field to open calendar
    And selects a new date from the calendar
    Then the selected date should be displayed in the field

    When user selects first available time slot from the dropdown
    And clicks on Continue
    
