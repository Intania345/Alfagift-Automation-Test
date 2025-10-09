package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.And;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.CartPage;
import pages.CheckoutPage;
import pages.LoginPage;
import pages.ProductPage;
import utility.configurations;


public class PurchaseItemsStep {

    static AppiumDriver driver;

    private LoginPage login;
    private ProductPage product;
    private CartPage cart;
    private CheckoutPage checkout;

    @Before
    public void setup() throws Exception {
        driver = configurations.getDriver();
        login = new LoginPage(driver);
        product = new ProductPage(driver);
        cart = new CartPage(driver);
        checkout = new CheckoutPage(driver);
    }

    @Given("The app is launched and user can login to app")
    public void The_app_is_launched_and_user_can_login_to_app(){
        Assert.assertNotNull(driver);
        login.login("standard_user", "secret_sauce");
    }

    @When("User select items")
    public void User_select_items(){
        product.SelectProduct();
        product.VerifyAfterAddedToCart();
        product.ClickCartButton();
    }

    @And("User verify carts page and proceed to checkout")
    public void User_verify_carts_page_and_proceed_to_checkout(){
        cart.VerifyCartPage();
        cart.ClickCheckOutButton();
    }

    @And("User fill out the checkout information")
    public void User_fill_out_the_checkout_information(){
        checkout.fillOutCheckoutInformation("udin", "saepudin", "12345");
    }

    @And("User finish the checkout step")
    public void User_finish_the_checkout_step(){
        checkout.VerifyCheckOutReviewPage();
        checkout.ClickFinishButton();
    }

    @Then("The order is placed successfully")
    public void The_order_is_placed_successfully(){
        checkout.VerifyCheckOutCompletePage();
    }

    @After
    public void teardown() {
        configurations.quitDriver();
    }

}
