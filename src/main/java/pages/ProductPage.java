package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

// ProductPage class represents the product page of the application.
// It provides methods to interact with elements on the product page, such as adding items to the cart.
public class ProductPage {
    // WebDriver instance to control the browser
    private WebDriver driver;

    Properties properties = new Properties();

    // Locator for the "Add to Cart" button of a specific product
    private By addToCartButton;

    // Constructor to initialize the WebDriver instance
    public ProductPage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to click the "Add to Cart" button
    public void clickAddToCart() throws IOException {
        // Locate and click the "Add to Cart" button for the specified product
        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);
        addToCartButton = By.id(properties.getProperty("product_id"));
        driver.findElement(addToCartButton).click();
    }
}
