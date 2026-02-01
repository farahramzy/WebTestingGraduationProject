package stepdefinitions;

import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.openqa.selenium.WebDriver;
import org.testng.Assert;
import pages.ProductsPage;
import pages.LoginPage;
import utils.DriverFactory;

public class AddFirstProductToCartSteps {
    WebDriver driver = DriverFactory.getDriver();
    LoginPage loginPage = new LoginPage(driver);
    ProductsPage productsPage = new ProductsPage(driver);

    @Given("the user is on the Swag Labs products page")
    public void the_user_is_on_the_swag_labs_products_page() {
        loginPage.open();
        loginPage.enterUsername("standard_user");
        loginPage.enterPassword("secret_sauce");
        loginPage.clickLogin();
    }


    @When("the user adds a product to cart")
    public void the_user_adds_a_product_to_cart(){
        productsPage.clickaddtocart();
    }

    @When("the user clicks on Cart icon to view cart")
    public void the_user_clicks_on_Cart_icon_to_view_cart() {
        productsPage.clikshoppingcarticon();
    }


    @Then("Product 1 should appear in the cart")
    public void Product_1_should_appear_in_the_cart() {
        Assert.assertTrue(driver.getCurrentUrl().contains("cart"));
    }

    @Then("the Name {string} should be displayed")
    public void the_Name_should_be_displayed(String name) {
        Assert.assertEquals(
                driver.findElement(org.openqa.selenium.By.className("inventory_item_name")).getText(),
                name
        );
    }
    @Then("the Price {string} should be displayed")
    public void the_Price_should_be_displayed(String price) {
        Assert.assertEquals(
                driver.findElement(org.openqa.selenium.By.className("inventory_item_price")).getText(),
                price
        );
    }

}
