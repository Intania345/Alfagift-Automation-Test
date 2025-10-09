package stepDefinitions;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.After;
import io.cucumber.java.Before;
import io.cucumber.java.en.Given;
import io.cucumber.java.en.Then;
import io.cucumber.java.en.When;
import org.junit.Assert;
import pages.loginPage;
import utility.config;

public class alfagiftSteps {

    static AppiumDriver driver;

    private loginPage login;

    @Before
    public void setup() throws Exception {
        driver = config.getDriver();
        login = new loginPage(driver);
    }

    @Given("Launch the app and go to login page")
    public void Launch_the_app_and_go_to_login_page(){
        Assert.assertNotNull(driver);
        login.goToLoginPage();
    }

    @When("Login with unregistered account")
    public void Login_with_unregistered_account(){
        login.login("080000000000", "Abc12345##");
    }

    @Then("Get error validation")
    public void Get_error_validation(){
        login.errorValidation();
    }

    @After
    public void teardown() {
        config.quitDriver();
    }
}
