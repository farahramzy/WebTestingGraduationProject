package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class LockedOutUserSteps {
    WebDriver driver;
    LoginPage loginPage;
    @Given("the user is on the login page on swag labs website")
    public void the_user_is_on_the_login_page_on_swag_labs_website() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }
    @When("the user logs in with username {string} and password {string}")
    public void the_user_logs_in_the_website_with_username_and_password(String username,String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }

    @Then("an error message should be displayed {string}")
    public void an_error_message_should_be_displayed(String expectedMessage) {
        String actualMessage = loginPage.getErrorMessage();
        Assert.assertEquals(actualMessage, expectedMessage, "Error message mismatch");
    }

}
