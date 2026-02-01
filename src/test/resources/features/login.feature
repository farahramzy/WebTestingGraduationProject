Feature: Login functionality

  Scenario: Verify that user can log in successfully
    Given the user is on the Swag Labs login page
    When the user enters a valid username "standard_user"
    And the user enters a valid password "secret_sauce"
    And the user clicks the Login button
    Then the user should be redirected to the Products page
    And the title "Products" should be displayed
