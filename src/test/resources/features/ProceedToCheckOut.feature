Feature: Successful checkout functionality

  Scenario: Verify successful checkout
    Given the user added two products to the cart
    When the user records the prices of products in the cart page
    And the user clicks on checkout icon
    And the user enters firstname "Farah"
    And the user enters lastname "Ramzy"
    And the user enters zipcode "11511"
    And the user clicks on continue icon
    And the item total should equal the sum of the product prices in cart page
    And Click Finish to complete the purchase
    Then A confirmation message "Thank you for your order!" should be displayed
    And user is redirected to Checkout Complete page
