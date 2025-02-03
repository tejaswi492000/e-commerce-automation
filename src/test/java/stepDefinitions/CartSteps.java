package stepDefinitions;

import io.cucumber.java.en.*;
import pages.CartPage;
import utils.BaseTest;

public class CartSteps extends BaseTest { // Extend BaseTest
    CartPage cartPage;

    @Given("User is on the cart page")
    public void user_is_on_cart_page() throws Exception {
        cartPage = new CartPage(driver, explicitWait);
        Thread.sleep(2000);
        cartPage.clickCartIcon();
    }

    @When("User clicks the checkout button")
    public void user_clicks_the_checkout_button() {
        cartPage.clickCheckout();
    }

    @Then("User should be redirected to the checkout page")
    public void user_should_be_redirected_to_the_checkout_page() {
        String expectedUrl = properties.getProperty("website_url") + "/checkout-step-one.html";
        assert driver.getCurrentUrl().equals(expectedUrl);
    }
}
