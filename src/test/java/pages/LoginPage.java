package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class LoginPage {

    WebDriver driver;

    By usernameField = By.id("user-name");
    By passwordField = By.id("password");
    By loginButton = By.id("login-button");
    By hamburgerMenu = By.id("react-burger-menu-btn");
    By logoutSidebarLink = By.id("logout_sidebar_link");
    By errorMessage = By.cssSelector("h3[data-test='error']");



    public LoginPage(WebDriver driver) {
        this.driver = driver;
    }

    public void open() {
        driver.get("https://www.saucedemo.com/");
    }

    public void enterUsername(String username) {
        driver.findElement(usernameField).sendKeys(username);
    }

    public void enterPassword(String password) {
        driver.findElement(passwordField).sendKeys(password);
    }

    public void clickLogin() {
        driver.findElement(loginButton).click();
    }
    public void clickHamburgerMenu() {
        driver.findElement(hamburgerMenu).click();
    }
    public void clicklogout() {
       WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(10));
      wait.until(ExpectedConditions.elementToBeClickable(logoutSidebarLink));

        driver.findElement(logoutSidebarLink).click();
    }
    public String getErrorMessage() {
        return driver.findElement(errorMessage).getText();
    }

}
