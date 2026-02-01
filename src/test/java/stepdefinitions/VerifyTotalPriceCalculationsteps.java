package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.testng.Assert;
import pages.*;
import utils.DriverFactory;

import java.util.List;

public class VerifyTotalPriceCalculationsteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartspage = new CartPage(driver);
    CheckOutStepOnePage Checkout = new CheckOutStepOnePage(driver);
    CheckOutStepTwoPage checkoutPage2;
    double expectedTotal;

    @Given("the user has added two products to the cart")
    public void the_user_has_added_two_products_to_the_cart() {
        loginPage.open();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        productsPage.clickaddtocart();
        productsPage.clikshoppingcarticon();
    }
    @When("the user records the prices of products in the cart")
    public void the_user_records_the_prices_of_products_in_the_cart() {
        expectedTotal = cartspage.getSumOfProductPrices();
    }
    @When("the user clicks on checkout button")
    public void the_user_clicks_on_checkout_button() {
        cartspage.clickCheckoutbutton();
    }

    @When("the user enters valid firstname {string}")
    public void the_user_enters_valid_firstname(String firstname) {
        Checkout.enterfirstname(firstname);
    }
    @When("the user enters valid lastname {string}")
    public void the_user_enters_valid_lastname(String lastname) {
        Checkout.enterlastname(lastname);
    }
    @When("the user enters valid zipcode {string}")
    public void the_user_enters_valid_zipcode(String zipcode) {
        Checkout.enterzipcode(zipcode);
    }
    @When("the user clicks on continue button")
    public void the_user_clicks_on_continue_button() {
        Checkout.clickcontinuebutton();
        checkoutPage2 = new CheckOutStepTwoPage(driver);

    }


    @Then("the item total should equal the sum of the product prices")
    public void the_item_total_should_equal_the_sum_of_the_product_prices() {

        double actualTotal = checkoutPage2.getDisplayedItemTotal();

        Assert.assertEquals(
                actualTotal,
                expectedTotal,
                "Item total does not match sum of product prices"
        );
    }

}
