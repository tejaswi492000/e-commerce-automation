package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

// CheckOutPage class represents the checkout page of the application.
// It provides methods to interact with the checkout form fields and to proceed with the checkout process.
public class CheckOutPage {
    // WebDriver instance to control the browser
    private WebDriver driver;

    // WebDriverWait instance for explicit waits
    private WebDriverWait explicitWait;

    // WebElement for the first name input field, initialized when needed
    private WebElement first_name;

    // Locator for the last name input field
    private By last_name = By.cssSelector("#last-name");

    // Locator for the postal code input field
    private By postal_code = By.id("postal-code");

    // WebElements for the "Continue" and "Finish" buttons, initialized when needed
    private WebElement continue_button;
    private WebElement finish_button;

    // Constructor to initialize WebDriver and WebDriverWait instances
    public CheckOutPage(WebDriver driver, WebDriverWait explicitWait) {
        this.driver = driver;
        this.explicitWait = explicitWait;
    }

    // Method to enter the first name in the first name input field
    public void sendFirstName(String firstName) {
        // Wait for the first name field to be visible, then enter the first name
        first_name = explicitWait.until(ExpectedConditions.visibilityOfElementLocated(By.id("first-name")));
        first_name.sendKeys(firstName);
    }

    // Method to enter the last name in the last name input field
    public void sendLastName(String lastName) {
        // Locate the last name field and enter the last name
        driver.findElement(last_name).sendKeys(lastName);
    }

    // Method to enter the postal code in the postal code input field
    public void sendPostalCode(String postalCode) {
        // Locate the postal code field and enter the postal code
        driver.findElement(postal_code).sendKeys(postalCode);
    }

    // Method to click the "Continue" button to proceed with the checkout
    public void clickContinue() {
        // Wait until the "Continue" button is clickable, then click it
        continue_button = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("continue")));
        continue_button.click();
    }

    // Method to click the "Finish" button to complete the checkout process
    public void clickFinishButton() {
        // Wait until the "Finish" button is clickable, then click it
        finish_button = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("finish")));
        finish_button.click();
    }
}
