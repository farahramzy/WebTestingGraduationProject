package stepdefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.DriverFactory;

public class AddSecondProductToCartSteps {

    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartpage = new CartPage(driver);


    @Given("the user is on the Swag Labs cart page")
    public void the_user_is_on_the_swag_labs_cart_page() {
        loginPage.open();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        productsPage.clickaddtocart();
        productsPage.clikshoppingcarticon();
    }

    @When("the user clicks Continue Shopping")
    public void the_user_clicks_continue_shopping() {
        cartpage.clickcontinueshoppingbutton();
    }

    @When("the user adds the product {string} to the cart")
    public void the_user_adds_the_product_to_the_cart(String productName) {
        productsPage.clickaddtocart2();
    }

    @When("the user clicks on the Cart icon")
    public void the_user_clicks_on_the_cart_icon() {
        productsPage.clikshoppingcarticon();
    }

    @Then("both products should be displayed in the cart")
    public void both_products_should_be_displayed_in_the_cart() {
        Assert.assertTrue(
                driver.findElement(By.xpath("//div[text()='Sauce Labs Backpack']")).isDisplayed()
        );

        Assert.assertTrue(
                driver.findElement(By.xpath("//div[text()='Sauce Labs Bolt T-Shirt']")).isDisplayed()
        );
    }
}
