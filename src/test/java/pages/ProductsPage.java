package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {
    WebDriver driver;

    By addtocartbutton = By.name("add-to-cart-sauce-labs-backpack");
    By addtocartbutton2 = By.name("add-to-cart-sauce-labs-bolt-t-shirt");
    By shoppingcarticon = By.id("shopping_cart_container");
    By continueShoppingBtn = By.id("continue-shopping");

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }


    public void clickcontinueshoppingbutton() {
        driver.findElement(continueShoppingBtn).click();
    }

    public void clickaddtocart2() {
        driver.findElement(addtocartbutton2).click();
    }
    public void clickaddtocart() {
        driver.findElement(addtocartbutton).click();
    }
    public void clikshoppingcarticon() {
        driver.findElement(shoppingcarticon).click();
    }
}
