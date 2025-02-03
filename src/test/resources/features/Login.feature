Feature: Login Functionality

  Scenario: Successful Login
    Given User is on the login page
    When User enters valid username "standard_user" and password "secret_sauce"
    And User clicks on the login button
    Then User should be redirected to the home page
