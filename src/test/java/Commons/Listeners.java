package Commons;

import com.aventstack.extentreports.MediaEntityBuilder;
import io.qameta.allure.Allure;
import org.testng.ITestListener;
import org.testng.ITestResult;
import org.testng.Reporter;
import Utilities.testUtils;
import utils.BaseTest;

import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.util.Properties;

// Listeners class implements the ITestListener interface to listen to test events.
// It provides custom actions for different test events, such as taking screenshots on test failure.
public class Listeners extends testUtils implements ITestListener {

    Properties properties = new Properties();
    // Method called when a test starts. Sets the report title and logs the test name.
    @Override
    public void onTestStart(ITestResult result) {
        // Call the default implementation of onTestStart
        ITestListener.super.onTestStart(result);

        // Set a custom title for the report
        System.setProperty("org.uncommons.reportng.title", "The Test Generation Report");

        // Log the test method name
        Reporter.log("Method name is - " + result.getName());

        // Print a message to the console
        System.out.println("Test is Starting");
    }

    // Method called when a test succeeds. Logs the test status.
    @Override
    public void onTestSuccess(ITestResult result) {
        // Call the default implementation of onTestSuccess
        ITestListener.super.onTestSuccess(result);

        // Log the status of test execution
        Reporter.log("Status of execution is - " + result.getStatus());
    }

    // Method called when a test fails. Captures a screenshot and adds a link to the report.
    @Override
    public void onTestFailure(ITestResult result) {
        // Call the default implementation of onTestFailure
        ITestListener.super.onTestFailure(result);
        // Print a message indicating test failure
        System.out.println("Test failed - Screenshot Capture");

        // Attempt to capture a screenshot using the getScreenshot() method
        try {
            // Capture screenshot
            String screenshotPath = getScreenshot();

            // Capture screenshot as Base64
            String base64Screenshot = getBase64Screenshot();

            // Attach Base64 screenshot to Extent Report
            BaseTest.extentTest.fail("Test failed. Screenshot below:",
                    MediaEntityBuilder.createScreenCaptureFromBase64String(base64Screenshot).build());

            // Attach screenshot to Allure Reports
            Allure.addAttachment("Failure Screenshot", new FileInputStream(screenshotPath));

        } catch (IOException e) {
            e.printStackTrace();
        }

        FileInputStream configFile = null;
        try {
            configFile = new FileInputStream("src/main/resources/config.properties");
        } catch (FileNotFoundException e) {
            throw new RuntimeException(e);
        }
        try {
            properties.load(configFile);
        } catch (IOException e) {
            throw new RuntimeException(e);
        }

        // Disable HTML escaping in the report to allow links
        System.setProperty("org.uncommons.reportng.escape-output", "false");

        // Add a link to the screenshot in the report
        Reporter.log(properties.getProperty("report_path"));
    }

    // Method called when a test is skipped. Default implementation is used.
    @Override
    public void onTestSkipped(ITestResult result) {
        ITestListener.super.onTestSkipped(result);
    }
}
