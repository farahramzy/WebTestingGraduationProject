package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.*;
import utils.DriverFactory;

public class ProceedToCheckoutSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = new ProductsPage(driver);
    CartPage cartspage = new CartPage(driver);
    CheckOutStepOnePage Checkout = new CheckOutStepOnePage(driver);
    CheckOutStepTwoPage checkoutPage2;
    checkoutcompletePage checkoutcomplete;
    double expectedTotal;
    double cartTotal;

    @Given("the user added two products to the cart")
    public void the_user_added_two_products_to_the_cart() {
        loginPage.open();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
        productsPage.clickaddtocart();
        productsPage.clikshoppingcarticon();
    }
    @When("the user records the prices of products in the cart page")
    public void the_user_records_the_prices_of_products_in_the_cart_page() {
        expectedTotal = cartspage.getSumOfProductPrices();
    }
    @When("the user clicks on checkout icon")
    public void the_user_clicks_on_checkout_icon() {
        cartspage.clickCheckoutbutton();
    }

    @When("the user enters firstname {string}")
    public void the_user_enters_firstname(String firstname) {
        Checkout.enterfirstname(firstname);
    }
    @When("the user enters lastname {string}")
    public void the_user_enters_lastname(String lastname) {
        Checkout.enterlastname(lastname);
    }
    @When("the user enters zipcode {string}")
    public void the_user_enters_zipcode(String zipcode) {
        Checkout.enterzipcode(zipcode);
    }
    @When("the user clicks on continue icon")
    public void the_user_clicks_on_continue_icon() {
        Checkout.clickcontinuebutton();
        checkoutPage2 = new CheckOutStepTwoPage(driver);

    }

    @When("the item total should equal the sum of the product prices in cart page")
    public void the_item_total_should_equal_the_sum_of_the_product_prices_in_cart_page() {

        double checkoutTotal = checkoutPage2.getDisplayedItemTotal();

        Assert.assertEquals(
                checkoutTotal,
                expectedTotal,
                "Item total does not match cart total!"
        );
    }


    @When("Click Finish to complete the purchase")
    public void Click_Finish_to_complete_the_purchase() {
        checkoutPage2.clickfinishbutton();
        checkoutcomplete = new checkoutcompletePage(driver);

    }

    @Then("A confirmation message {string} should be displayed")
    public void A_confirmation_message_should_be_displayed(String successmsg) {
        Assert.assertEquals(
                driver.findElement(org.openqa.selenium.By.className("complete-header")).getText(),
                successmsg
        );
    }
    @Then("user is redirected to Checkout Complete page")
    public void user_is_redirected_to_checkout_complete_page() {
        checkoutcomplete.verifyUserIsOnCheckoutCompletePage();

    }
}
