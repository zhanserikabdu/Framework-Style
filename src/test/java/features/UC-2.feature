Feature: UC-2

  Scenario: Test Login form with credentials by passing Username
    When Type "Zhanserik" into username field
    When Type "Abdu" into password field
    And Clear the password input
    And Hit the Login button
    Then Check the error messages: Password is required