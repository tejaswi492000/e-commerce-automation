@E2E
Feature: E-commerce Automation End-to-End Test

  @Smoke @Login
  Scenario Outline: User logs in with multiple credentials
    Given User is on the login page
    When User enters valid username "<username>" and password "<password>"
    And User clicks on the login button
    Then User should be redirected to the home page

    Examples:
      | username      | password     |
      | standard_user | secret_sauce |
      | error_user    | secret_sauce |
      | visual_user   | secret_sauce |

  @Regression @Product
  Scenario: User adds a product to the cart
    Given User is on the home page
    When User adds a product to the cart
    Then Product should be added successfully

  @Regression @Cart
  Scenario: User views the cart and proceeds to checkout
    Given User is on the cart page
    When User clicks the checkout button
    Then User should be redirected to the checkout page

  @Critical @Checkout
  Scenario: User completes the checkout process
    Given User is on the checkout page
    When User enters first name "John", last name "Doe", and postal code "123456"
    And User clicks the continue button
    And User clicks the finish button
    Then Order should be placed successfully
