package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class LoginSteps {

    WebDriver driver;
    LoginPage loginPage;

    @Given("the user is on the Swag Labs login page")
    public void the_user_is_on_the_swag_labs_login_page() {
        driver = DriverFactory.getDriver();
        loginPage = new LoginPage(driver);
        loginPage.open();
    }

    @When("the user enters a valid username {string}")
    public void the_user_enters_a_valid_username(String username) {
        loginPage.enterUsername(username);
    }

    @When("the user enters a valid password {string}")
    public void the_user_enters_a_valid_password(String password) {
        loginPage.enterPassword(password);
    }

    @When("the user clicks the Login button")
    public void the_user_clicks_the_login_button() {
        loginPage.clickLogin();
    }

    @Then("the user should be redirected to the Products page")
    public void the_user_should_be_redirected_to_the_products_page() {
        Assert.assertTrue(driver.getCurrentUrl().contains("inventory"));
    }

    @Then("the title {string} should be displayed")
    public void the_title_should_be_displayed(String title) {
        Assert.assertEquals(
                driver.findElement(org.openqa.selenium.By.className("title")).getText(),
                title
        );
    }
}
