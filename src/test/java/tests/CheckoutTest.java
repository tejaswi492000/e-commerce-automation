package tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.JavascriptExecutor;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CheckOutPage;
import utils.BaseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

// Class for the Checkout Test which extends BaseTest functionality
public class CheckoutTest extends BaseTest {
    Properties properties = new Properties();

    // Test for the adding checkout details
    @Test
    public void testAddCheckoutDetails() throws IOException {
        try{
            CheckOutPage checkOutPage = new CheckOutPage(driver,explicitWait);
            FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
            properties.load(configFile);

            // sending the first_name to the firstname field
            checkOutPage.sendFirstName(properties.getProperty("first_name"));

            // sending the password to the password field
            checkOutPage.sendLastName(properties.getProperty("last_name"));

            // sending the postal_code to the postalCode field
            checkOutPage.sendPostalCode(properties.getProperty("postal_code"));

            // Scroll down to see the continue button
            JavascriptExecutor js = (JavascriptExecutor) driver;
            js.executeScript("window.scrollBy(0,1000)");
            Thread.sleep(2000);

            // Clicking the continue button
            checkOutPage.clickContinue();

            // Clicking the finish button after entering all the checkout details
            checkOutPage.clickFinishButton();

            // extent report for completion of checkout
            extentTest = extent.createTest("Successful Test");
            extentTest.log(Status.PASS, "Checkout Test Successful");
        } catch (Exception e) {
            // Assertion if the test filed
            extentTest = extent.createTest("Failed Test");
            extentTest.log(Status.FAIL,"Checkout Page Test Failed");
            System.out.println("Checkout Page Test Failed");
            Assert.assertTrue(false);
        }

    }
}
