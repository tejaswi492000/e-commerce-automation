Feature: E-commerce Automation End-to-End Test

  Scenario: User logs in successfully
    Given User is on the login page
    When User enters valid username "standard_user" and password "secret_sauce"
    And User clicks on the login button
    Then User should be redirected to the home page

  Scenario: User adds a product to the cart
    Given User is on the home page
    When User adds a product to the cart
    Then Product should be added successfully

  Scenario: User views the cart and proceeds to checkout
    Given User is on the cart page
    When User clicks the checkout button
    Then User should be redirected to the checkout page

  Scenario: User completes the checkout process
    Given User is on the checkout page
    When User enters first name "John", last name "Doe", and postal code "123456"
    And User clicks the continue button
    And User clicks the finish button
    Then Order should be placed successfully
