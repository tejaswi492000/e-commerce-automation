Feature: Shopping Cart

  Scenario: User views the cart and proceeds to checkout
    Given User is on the cart page
    When User clicks the checkout button
    Then User should be redirected to the checkout page
