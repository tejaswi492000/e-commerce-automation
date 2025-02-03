Feature: Product Selection

  Scenario: User adds a product to the cart
    Given User is on the home page
    When User adds a product to the cart
    Then Product should be added successfully
