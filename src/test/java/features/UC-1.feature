Feature: UC-1

  Scenario: Test Login form with empty credentials
    Given the user is on the Login page
    When type "Zhanserik" into username field
      And type "Abdu" into password field
      And clear the username input
      And clear the password input
      And hit the Login button
    Then check the error messages: Username is required


