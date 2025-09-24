Feature: Login Functionality

    @login1
  Scenario: Valid login
    Given user is on login page
    When user enters valid credentials
    Then user should be redirected to the home page