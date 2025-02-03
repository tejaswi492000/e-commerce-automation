package tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.JavascriptExecutor;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.ProductPage;
import utils.BaseTest;

import java.time.Duration;

// Class for the Products Test which extends BaseTest functionality
public class ProductTest extends BaseTest {

    // Test whether the desired product added to the cart or not
    @Test
    public void testAddProductToCart() {
        try {
        ProductPage productPage = new ProductPage(driver);

        // Scroll down by 1000 pixels vertically
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);

        // Clicking the add to cart button of the selected product
        productPage.clickAddToCart();

        // Assertion for successful clicking of add to cart button of the desired product with cart page
        WebElement cartElement = new WebDriverWait(driver, Duration.ofSeconds(10,10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.xpath(properties.getProperty("cart_container_xpath"))));
        Assert.assertTrue(cartElement.isDisplayed(), "Product Test successful");
        // extent report generation for passed test
        extentTest = extent.createTest("Successful Test");
        extentTest.log(Status.PASS, "Product Added to Cart Test Successful");
        System.out.println("Product Test passed");
    } catch (Exception e) {
            // Assertion for failed test of adding the product to cart
            // extent report generation for failed test
        extentTest = extent.createTest("Failed Test");
        extentTest.log(Status.FAIL,"Product Test Failed");
        System.out.println("Product Test Failed");
        Assert.assertTrue(false);
        }

    }
}
