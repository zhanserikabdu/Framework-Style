Feature: UC-3

  Scenario: Test Login form with credentials by passing Username & Password
    Given the user is on the Login page
    When type "standard_user" into username field
      And type "secret_sauce" into password field
      And hit the Login button
    Then validation the tittle Swag Labs in the dashboard
