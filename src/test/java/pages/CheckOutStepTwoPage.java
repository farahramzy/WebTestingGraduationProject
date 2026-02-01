package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CheckOutStepTwoPage {
    WebDriver driver;

    By itemTotal = By.className("summary_subtotal_label");
    By finishButton = By.id("finish");

    public CheckOutStepTwoPage(WebDriver driver) {
        this.driver = driver;
    }
    public void clickfinishbutton() {
        driver.findElement(finishButton).click();
    }
    public double getDisplayedItemTotal() {
        return Double.parseDouble(
                driver.findElement(itemTotal)
                        .getText()
                        .replace("Item total: $", "")
        );
    }
}
