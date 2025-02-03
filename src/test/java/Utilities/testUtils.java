package Utilities;

import org.apache.commons.io.FileUtils;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;

import java.io.File;
import java.io.IOException;
import java.text.SimpleDateFormat;
import java.util.Date;

import static utils.BaseTest.driver;

public class testUtils {

    // Method to capture a screenshot and return its file path
    public String getScreenshot() throws IOException {
        // Format the timestamp for a unique filename
        String timestamp = new SimpleDateFormat("yyyy-MM-dd_HH-mm-ss").format(new Date());
        String screenshotDir = System.getProperty("user.dir") + "/reports/screenshots/";
        String screenshotPath = screenshotDir + "Failure_" + timestamp + ".png";

        // Ensure the screenshot directory exists
        File directory = new File(screenshotDir);
        if (!directory.exists()) {
            directory.mkdirs(); // Create the directory if it doesn't exist
        }

        // Capture the screenshot
        File screenshotFile = ((TakesScreenshot) driver).getScreenshotAs(OutputType.FILE);

        // Save the screenshot to the reports folder
        FileUtils.copyFile(screenshotFile, new File(screenshotPath));

        System.out.println("Screenshot saved at: " + screenshotPath);
        return screenshotPath;  // Return the actual path for linking in reports
    }

    // Method to capture a screenshot and return it as a Base64 string
    public String getBase64Screenshot() {
        return ((TakesScreenshot) driver).getScreenshotAs(OutputType.BASE64);
    }
}
