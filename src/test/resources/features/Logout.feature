Feature: Successful logout functionality

  Scenario: Verify user can logout successfully
    Given the user is on the login page
    When the user logs in the website with username "standard_user" and password "secret_sauce"
    And the user clicks on the menu button
    And the user selects the logout button
    Then the user should be redirected to the login page
    And the user session should be terminated
