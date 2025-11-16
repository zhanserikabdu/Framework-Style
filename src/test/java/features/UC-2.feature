Feature: UC-2

  Scenario: Test Login form with credentials by passing Username
    Given the user is on the Login page
    When type "Zhanserik" into username field
      And type "Abdu" into password field
      And clear the password input
      And hit the Login button
    Then check the error messages: Password is required