package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;

import java.util.List;

public class CartPage {
    WebDriver driver;

    By contiueshoppingbutton = By.id("continue-shopping");
    By addtocartbutton = By.id("add-to-cart-sauce-labs-bolt-t-shirt");
    By shoppingcarticon = By.id("shopping_cart_container");
    By checkoutbutton = By.id("checkout");
    By productPrices = By.className("inventory_item_price");

    public CartPage(WebDriver driver) {
        this.driver = driver;
    }



    public void clickcontinueshoppingbutton() {
        driver.findElement(contiueshoppingbutton).click();
    }
    public void clickaddtocartbutton() {
        driver.findElement(addtocartbutton).click();
    }
    public void clickoncarticon() {
        driver.findElement(shoppingcarticon).click();
    }
    public void clickCheckoutbutton() {
        driver.findElement(checkoutbutton).click();
    }
    public double getSumOfProductPrices() {
        List<WebElement> prices =
                driver.findElements(productPrices);

        double sum = 0.0;
        for (org.openqa.selenium.WebElement price : prices) {
            sum += Double.parseDouble(price.getText().replace("$", ""));
        }
        return sum;
    }
    public double calculateCartTotal() {
        List<WebElement> prices = driver.findElements(productPrices);
        double sum = 0.0;
        for (WebElement price : prices) {
            sum += Double.parseDouble(price.getText().replace("$", ""));
        }
        return sum;
    }
}

