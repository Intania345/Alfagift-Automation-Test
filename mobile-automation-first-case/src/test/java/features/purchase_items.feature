Feature: Purchase Sauce Labs Items

  Scenario: User can purchase Sauce Labs Items
    Given The app is launched and user can login to app
    When  User select items
    And   User verify carts page and proceed to checkout
    And   User fill out the checkout information
    And   User finish the checkout step
    Then  The order is placed successfully
