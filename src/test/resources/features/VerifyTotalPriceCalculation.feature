Feature: Total Price Calculation functionality

  Scenario: Verify total price is correctly calculated for multiple products
    Given the user has added two products to the cart
    When the user records the prices of products in the cart
    And the user clicks on checkout button
    And the user enters valid firstname "Farah"
    And the user enters valid lastname "Ramzy"
    And the user enters valid zipcode "11511"
    And the user clicks on continue button
    Then the item total should equal the sum of the product prices
