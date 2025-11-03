Feature: Book an Appointment
  In order to schedule a banking appointment online
  As a Scotiabank customer or new visitor
  I want to use the Book an Appointment tool from the Personal Banking homepage

  Background:
    Given user is on the Scotiabank Personal Banking home page
    When user scrolls down to the Book an appointment link
    And user clicks on the Book an appointment link
    Then user should be navigated to the Book an Appointment page
    When user selects No, "I'm a new customer option"
    And user clicks on Personal Banking
    And user selects Bank Account option
    And user selects Open a new account option
    And user clicks on Continue button
    And user selects Savings Account checkbox
    And user clicks on Continue button
    And user enters postal code M5V 2T6
    And selects the first suggested address
    And user clicks on Continue button
    And user selects a date and a time slot
    And user clicks on Continue button
    Then user should see the personal details form

  Scenario Outline: Validate personal details form with different data sets
    When user enters "<FirstName>" in the First Name field
    And user enters "<LastName>" in the Last Name field
    And user enters "<PhoneNumber>" in the Phone Number field
    And user enters "<Email>" in the Email field
    And user clicks on "Continue" button
    Then validation message "<ExpectedMessage>" should appear for invalid fields

    Examples:
      | FirstName | LastName | PhoneNumber | Email               | ExpectedMessage                               |
      |            |          |              |                     | Please fill in all required fields.           |
      | demo      | tester   | 4161234      | demo@testmail.com  | Please enter a valid phone number.            |
      | dummy       | test    | 4169876543   | dummy@testmail.com   | Appointment confirmation page should display. |