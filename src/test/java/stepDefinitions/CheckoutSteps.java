package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.JavascriptExecutor;
import pages.CheckOutPage;
import utils.BaseTest;

public class CheckoutSteps extends BaseTest { // Extend BaseTest
    CheckOutPage checkOutPage;

    @Given("User is on the checkout page")
    public void user_is_on_checkout_page() {
        checkOutPage = new CheckOutPage(driver, explicitWait);
    }

    @When("User enters first name {string}, last name {string}, and postal code {string}")
    public void user_enters_checkout_details(String firstName, String lastName, String postalCode) throws InterruptedException {
        checkOutPage.sendFirstName(firstName);
        checkOutPage.sendLastName(lastName);
        checkOutPage.sendPostalCode(postalCode);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);
    }

    @And("User clicks the continue button")
    public void user_clicks_continue_button() {
        checkOutPage.clickContinue();
    }

    @And("User clicks the finish button")
    public void user_clicks_finish_button() {
        checkOutPage.clickFinishButton();
    }

    @Then("Order should be placed successfully")
    public void order_should_be_placed_successfully() {
        System.out.println("Order should be placed successfully");
    }
}
