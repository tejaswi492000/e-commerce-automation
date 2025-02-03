package tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.ProductPage;
import utils.BaseTest;

import java.time.Duration;

// Class for the Cart Test page extends BaseTest functionality
public class CartTest extends BaseTest {

    // Test for the CheckOut page
    @Test
    public void testCheckOut() {
        try {
        CartPage cartPage = new CartPage(driver,explicitWait);
        // Clicking the cart icon in the top right corner
        cartPage.clickCartIcon();
        Thread.sleep(2000);

        // Clicking the checkout after verifying the product details in Cart page
        cartPage.clickCheckout();

        // Assertion for the Successful verifying the product details in the cart Page
        WebElement checkOutElement = new WebDriverWait(driver, Duration.ofSeconds(10,10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id(properties.getProperty("checkout_firstName_id"))));
        Assert.assertTrue(checkOutElement.isDisplayed(), "Cart Test successful");
        // extent report generation for passed test
        extentTest = extent.createTest("Successful Test");
        extentTest.log(Status.PASS,"Cart Test Successful");
        System.out.println("Cart Test passed");
        } catch (Exception e) {

            // Assertion for the failing of product added in the cart
            // extent report for failed test
        extentTest = extent.createTest("Failed Test");
        extentTest.log(Status.FAIL,"Cart Test Failed");
        System.out.println("Cart Test Failed");
        Assert.assertTrue(false);
        }
    }
}
