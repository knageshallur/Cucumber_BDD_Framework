Feature: login feature

  Scenario: validate the user login success with valid credentials
    Given the user has to be in the login page
    When the user enters email in email text field
    And the user enters password in password field
    And the user click on login button
    Then the the user should be successfully in to the application
