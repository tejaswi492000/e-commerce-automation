package runners;

import io.cucumber.testng.AbstractTestNGCucumberTests;
import io.cucumber.testng.CucumberOptions;

@CucumberOptions(
        features = "src/test/resources/features/Ecommerce.feature",
        glue = "stepDefinitions",
        tags = "@E2E",
        plugin = {
                "pretty",
                "html:target/cucumber-reports/cucumber.html",
                "json:target/cucumber-reports/cucumber.json",
                "com.aventstack.extentreports.cucumber.adapter.ExtentCucumberAdapter:target/cucumber-extent-reports/"
        },
        monochrome = true
)
public class TestNGRunner extends AbstractTestNGCucumberTests {
}
