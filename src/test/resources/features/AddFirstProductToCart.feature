Feature: Add First Product to Cart functionality

  Scenario: Verify that first product is added to cart successfully
    Given the user is on the Swag Labs products page
    When the user adds a product to cart
    And the user clicks on Cart icon to view cart
    Then Product 1 should appear in the cart
    And the Name "Sauce Labs Backpack" should be displayed
    And the Price "$29.99" should be displayed
