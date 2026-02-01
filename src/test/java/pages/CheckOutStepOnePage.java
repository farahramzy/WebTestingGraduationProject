package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutStepOnePage {
    WebDriver driver;

    By firstnamefield = By.id("first-name");
    By lastnamefield = By.id("last-name");
    By zipcodefield = By.id("postal-code");
    By continuebutton = By.id("continue");

    public CheckOutStepOnePage(WebDriver driver) {
        this.driver = driver;
    }


    public void enterfirstname(String firstname) {
        driver.findElement(firstnamefield).sendKeys(firstname);
    }

    public void enterlastname(String lastname) {
        driver.findElement(lastnamefield).sendKeys(lastname);
    }
    public void enterzipcode(String zipcode) {
        driver.findElement(zipcodefield).sendKeys(zipcode);
    }

    public void clickcontinuebutton() {
        driver.findElement(continuebutton).click();
    }

}
