Feature: Login Functionality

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
