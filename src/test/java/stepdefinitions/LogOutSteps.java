package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.LoginPage;
import utils.DriverFactory;

public class LogOutSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
@Given("the user is on the login page")
public void the_user_is_on_the_login_page() {
    loginPage.open();
}
    @When("the user logs in the website with username {string} and password {string}")
    public void the_user_logs_in_the_website_with_username_and_password(String username,String password) {
        loginPage.enterUsername(username);
        loginPage.enterPassword(password);
        loginPage.clickLogin();
    }
    @When("the user clicks on the menu button")
    public void the_user_clicks_the_login_button() {
        loginPage.clickHamburgerMenu();
    }
    @When("the user selects the logout button")
    public void the_user_selects_the_logout_button() {
        loginPage.clicklogout();
    }
    @Then("the user should be redirected to the login page")
    public void the_user_should_be_redirected_to_the_login_page() {
        Assert.assertTrue(
                driver.getCurrentUrl().contains("saucedemo.com"),
                "User is not redirected to the login page"
        );

    }
    @Then("the user session should be terminated")
    public void the_user_session_should_be_terminated() {
        driver.navigate().to("https://www.saucedemo.com/inventory.html");
        Assert.assertTrue(
                driver.findElement(By.id("login-button")).isDisplayed(),
                "Session did not end — user can still access protected pages"
        );
    }

}
