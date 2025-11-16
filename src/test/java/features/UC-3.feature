Feature: UC-3

  Scenario: Test Login form with credentials by passing Username & Password
    When Type "standard_user" into username field
    When Type "secret_sauce" into password field
    And Hit the Login button
    Then Validation the tittle Swag Labs in the dashboard
