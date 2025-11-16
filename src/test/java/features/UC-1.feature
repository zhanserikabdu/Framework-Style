Feature: UC-1

  Scenario: Test Login form with empty credentials
    When Type "Zhanserik" into username field
    When Type "Abdu" into password field
    And Clear the username input
    And Clear the password input
    And Hit the Login button
    Then Check the error messages: Username is required


