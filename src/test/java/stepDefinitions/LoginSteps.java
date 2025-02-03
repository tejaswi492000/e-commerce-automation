package stepDefinitions;

import io.cucumber.java.en.*;
import pages.LoginPage;
import utils.BaseTest;

public class LoginSteps extends BaseTest { // Extend BaseTest
    LoginPage loginPage;

    @Given("User is on the login page")
    public void user_is_on_login_page() {
        driver.get(properties.getProperty("website_url")); // Load from config.properties
        loginPage = new LoginPage(driver, explicitWait);
    }

    @When("User enters valid username {string} and password {string}")
    public void user_enters_valid_credentials(String username, String password) throws InterruptedException {
        loginPage.enterUserName(username);
        loginPage.enterPassword(password);
        Thread.sleep(1000);
    }

    @And("User clicks on the login button")
    public void user_clicks_login_button() {
        loginPage.clickSubmit();
    }

    @Then("User should be redirected to the home page")
    public void user_should_be_redirected() {
        String expectedUrl = properties.getProperty("website_url") + "/inventory.html";
        assert driver.getCurrentUrl().equals(expectedUrl);
    }
}
