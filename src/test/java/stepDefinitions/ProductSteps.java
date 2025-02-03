package stepDefinitions;

import io.cucumber.java.en.*;
import org.openqa.selenium.JavascriptExecutor;
import pages.ProductPage;
import utils.BaseTest;

public class ProductSteps extends BaseTest { // Extend BaseTest
    ProductPage productPage;

    @Given("User is on the home page")
    public void user_is_on_home_page() throws InterruptedException {
        productPage = new ProductPage(driver);
        JavascriptExecutor js = (JavascriptExecutor) driver;
        js.executeScript("window.scrollBy(0,1000)");
        Thread.sleep(2000);
    }

    @When("User adds a product to the cart")
    public void user_adds_a_product_to_the_cart() throws Exception {
        productPage.clickAddToCart();
    }

    @Then("Product should be added successfully")
    public void product_should_be_added_successfully() {
        // Verification logic if needed
        System.out.println("Product should be added successfully");
    }
}
