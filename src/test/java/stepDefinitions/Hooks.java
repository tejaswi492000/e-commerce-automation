package stepDefinitions;

import io.cucumber.java.After;
import io.cucumber.java.Scenario;
import org.apache.commons.io.FileUtils;
import utils.BaseTest;
import Utilities.testUtils;
import java.io.File;
import java.io.IOException;

public class Hooks extends BaseTest {

    @After
    public void takeScreenshotOnFailure(Scenario scenario) {
        if (scenario.isFailed()) {
            try {
                // ✅ Capture Screenshot and Get File Path
                testUtils utils = new testUtils();
                String screenshotPath = utils.getScreenshot(); // This returns the actual file path

                // ✅ Ensure Screenshot File Exists
                File screenshotFile = new File(screenshotPath);
                byte[] fileContent = FileUtils.readFileToByteArray(screenshotFile);
                if (screenshotFile.exists()) {

                    // ✅ Attach Screenshot to Cucumber Report (Correct Method)
                    scenario.attach(fileContent, "image/png", "Failure Screenshot");

                    // ✅ Attach Screenshot to Extent Reports (Correct Method)
//                    extentTest.addScreenCaptureFromPath(screenshotPath);

                    System.out.println("Screenshot successfully saved at: " + screenshotPath);

                } else {
                    System.out.println("Screenshot not found at: " + screenshotPath);
                }

            } catch (IOException e) {
                e.printStackTrace();
            }
        }
    }
}
