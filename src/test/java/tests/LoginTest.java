package tests;

import com.aventstack.extentreports.Status;
import org.openqa.selenium.By;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.Assert;
import org.testng.annotations.Test;
import pages.HomePage;
import pages.LoginPage;
import utils.BaseTest;

import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;

// class for the Login Test extends BaseTest functionality
public class LoginTest extends BaseTest {
    Properties properties = new Properties();

    // test for the valid login or not with the credentials from properties file
    @Test
    public void testValidLogin() throws IOException, InterruptedException {
        try {
        HomePage homePage = new HomePage(driver);
        LoginPage loginPage = new LoginPage(driver,explicitWait);

        // open website mentioned in the properties file
        homePage.openWebSite();

        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);

        // sending the username in the username field
        loginPage.enterUserName(properties.getProperty("user_name"));

        // sending the password in the password field
        loginPage.enterPassword(properties.getProperty("password"));
        Thread.sleep(1000);

        // clicking the login button for the login verification
        loginPage.clickSubmit();

        // Assertion for the successful login verification with the productElement
        WebElement productElement = new WebDriverWait(driver, Duration.ofSeconds(10))
                .until(ExpectedConditions.visibilityOfElementLocated(By.id(properties.getProperty("product_id"))));
        Assert.assertTrue(productElement.isDisplayed(), "Login was successful");

        // extent report generation for passed test
        extentTest = extent.createTest("Successful Test");
        extentTest.log(Status.PASS,"Login test SuccessFul");
        System.out.println("Login test passed");
        } catch (Exception e) {

            // Assertion for failed login (invalid credentials)
            // extent report generation for failed test
            extentTest = extent.createTest("Failed Test");
            extentTest.log(Status.FAIL,"Login Test Failed");
            System.out.println("Login test failed due to incorrect credentials");
            Assert.fail("Login Test Failed");
        }
    }
}
