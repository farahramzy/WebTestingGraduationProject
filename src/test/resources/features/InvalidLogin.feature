Feature: Invalid Login

  Scenario: Verify error message for invalid login credentials
    Given the user is on the login page of swag labs
    When the user logs in with invalid username "wrong_user" and password "wrong_pass"
    And the user clicks the Login button in login page
    Then an error message should be displayed saying "Epic sadface: Username and password do not match any user in this service"
