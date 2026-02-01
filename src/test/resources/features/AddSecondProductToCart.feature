Feature: Add second product to cart

  Scenario: Verify that second product is added to cart successfully
    Given the user is on the Swag Labs cart page
    When the user clicks Continue Shopping
    And the user adds the product "Sauce Labs Bolt T-Shirt" to the cart
    And the user clicks on the Cart icon
    Then both products should be displayed in the cart
