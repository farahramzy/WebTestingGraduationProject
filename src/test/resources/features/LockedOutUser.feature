Feature: Locked-out user login

  Scenario: Verify locked-out user error message
    Given the user is on the login page on swag labs website
    When the user logs in with username "locked_out_user" and password "secret_sauce"
    Then an error message should be displayed "Epic sadface: Sorry, this user has been locked out."
