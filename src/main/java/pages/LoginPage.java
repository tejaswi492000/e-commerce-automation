package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// LoginPage class represents the login page of the application.
// It contains methods to interact with the login form fields and submit the login credentials.
public class LoginPage {
    // WebDriver instance to control the browser
    private WebDriver driver;

    // WebDriverWait instance for explicit waits
    private WebDriverWait explicitWait;

    // WebElement for the username field, which will be initialized when needed
    private WebElement usernameField;

    // Locator for the password field
    private By passwordField = By.id("password");

    // Locator for the submit button
    private By submitButton = By.id("login-button");

    // Constructor to initialize WebDriver and WebDriverWait instances
    public LoginPage(WebDriver driver, WebDriverWait explicitWait) {
        this.driver = driver;
        this.explicitWait = explicitWait;
    }

    // Method to enter the username in the username field
    public void enterUserName(String username) {
        // Wait for the username field to be visible, then enter the username
        usernameField = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("user-name")));
        usernameField.sendKeys(username);
    }

    // Method to enter the password in the password field
    public void enterPassword(String password) {
        // Locate the password field and enter the password
        driver.findElement(passwordField).sendKeys(password);
    }

    // Method to click the submit button to log in
    public void clickSubmit() {
        // Locate and click the submit button
        driver.findElement(submitButton).click();
    }
}
