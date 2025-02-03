package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.By;

import java.io.FileInputStream;
import java.io.IOException;
import java.util.Properties;

// HomePage class represents the main page of the application.
// It contains methods to interact with elements and functionalities on the home page.
public class HomePage {
    // WebDriver instance used to control the browser
    private final WebDriver driver;

    // Properties object to load configuration values from a properties file
    Properties properties = new Properties();

    // Constructor to initialize the WebDriver instance
    public HomePage(WebDriver driver) {
        this.driver = driver;
    }

    // Method to open the website using the URL stored in the config file
    public void openWebSite() throws IOException {
        // Load configuration file containing the website URL
        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);

        // Use the loaded URL to open the website
        driver.get(properties.getProperty("website_url"));
    }
}
