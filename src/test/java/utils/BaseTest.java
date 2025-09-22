package utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;
import io.github.bonigarcia.wdm.WebDriverManager;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.chrome.ChromeDriver;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.testng.annotations.*;
import java.io.FileInputStream;
import java.io.IOException;
import java.time.Duration;
import java.util.Properties;
import java.util.concurrent.TimeUnit;

// BaseTest class provides setup and teardown functionality for tests, including WebDriver and ExtentReports initialization.
public class BaseTest {
    // WebDriver instance to control the browser across all tests
    public static WebDriver driver;

    // Properties object for reading configuration properties
    public static Properties properties = new Properties();

    // WebDriverWait instance for implementing explicit waits
    protected static WebDriverWait explicitWait;

    // Extent report-related fields for generating test reports
    public static ExtentSparkReporter sparkReporter;
    public static ExtentReports extent;
    public static ExtentTest extentTest;

    // @BeforeSuite method to set up the test environment before any test suite runs
    @BeforeSuite
    public void setup() throws IOException {
        // Load configuration properties from a file
        FileInputStream configFile = new FileInputStream("src/main/resources/config.properties");
        properties.load(configFile);

        // Set WebDriver system property using the value from the configuration file
        System.setProperty(
                "web driver.chrome.driver", properties.getProperty("webdriver.chrome.driver")
        );

        String baseUrl = properties.getProperty("url");
        String browser = properties.getProperty("browser");

        // Set up ChromeDriver using WebDriverManager
        WebDriverManager.chromedriver().setup();

        // Configure the ExtentSparkReporter for generating HTML reports
        sparkReporter = new ExtentSparkReporter("./reports/extent.html");
        sparkReporter.config().setEncoding("utf-8");
        sparkReporter.config().setDocumentTitle("Automation Reports");
        sparkReporter.config().setReportName("Automation Test Results");
        sparkReporter.config().setTheme(Theme.STANDARD);

        // Initialize the ExtentReports instance and attach the Spark reporter
        extent = new ExtentReports();
        extent.setSystemInfo("Website", "Swag Labs");
        extent.setSystemInfo("Browser", "Chrome");
        extent.attachReporter(sparkReporter);

        // Initialize the WebDriver and configure settings
        driver = new ChromeDriver();
        explicitWait = new WebDriverWait(driver, Duration.ofSeconds(10));
        driver.manage().window().maximize();
        System.out.println("Before suite");
    }

    // @AfterSuite method to clean up resources after all tests in the suite are completed
    @AfterSuite
    public void teardown() {
        System.out.println("After suite");

        // Check if the WebDriver instance is not null and then quit the browser
        if (driver != null) {
            driver.quit();

            // Flush the ExtentReports to write the test results
            extent.flush();
        }
    }
}
