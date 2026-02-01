package pages;

import org.junit.Assert;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class checkoutcompletePage {

    WebDriver driver;
    By successmsg = By.className("complete-header");

    public checkoutcompletePage(WebDriver driver) {
        this.driver = driver;
    }

    public void verifyUserIsOnCheckoutCompletePage() {
        Assert.assertTrue(driver.getCurrentUrl().contains("checkout-complete"));
    }
}
