package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class InvalidLoginSteps {
    WebDriver driver;
    LoginPage loginPage;

    @Given("the user is on the login page of swag labs")
    public void the_user_is_on_the_login_page_of_swag_labs() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("the user logs in with invalid username {string} and password {string}")
    public void the_user_logs_in_with_invalid_username_and_password(String username,String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
    }

    @When("the user clicks the Login button in login page")
    public void the_user_clicks_the_login_button_in_login_page() {
        loginPage.clickLogin();
    }

    @Then("an error message should be displayed saying {string}")
    public void an_error_message_should_be_displayed_saying(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message mismatch");
    }
}
