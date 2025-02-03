package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

// CartPage class represents the shopping cart page of the application.
// It provides methods to interact with elements such as the cart icon and checkout button.
public class CartPage  {
    // WebDriver instance to control the browser
    private WebDriver driver;

    Properties properties = new Properties();

    // WebDriverWait instance for explicit waits
    private WebDriverWait explicitWait;

    // WebElement for the checkout button, which is initialized when needed
    private WebElement checkoutButton;

    // Locator for the cart icon in the page header
    private By cartIcon;

    // Constructor to initialize WebDriver and WebDriverWait instances
    public CartPage(WebDriver driver, WebDriverWait explicitWait) {
        this.driver = driver;
        this.explicitWait = explicitWait;
    }

    // Method to click the cart icon, opening the cart page
    public void clickCartIcon() throws IOException {
        // Locate and click the cart icon element
        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);
        cartIcon = By.xpath(properties.getProperty("cartIcon_id"));
        driver.findElement(cartIcon).click();
    }

    // Method to click the checkout button
    public void clickCheckout() {
        // Wait until the checkout button is clickable, then click it
        checkoutButton = explicitWait.until(ExpectedConditions.elementToBeClickable(By.id("checkout")));
        checkoutButton.click();
    }
}
