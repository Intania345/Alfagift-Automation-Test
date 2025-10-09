package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;


public class LoginPage {

    static AppiumDriver driver;

    public LoginPage(AppiumDriver driver){
        LoginPage.driver = driver;
    }

    private final By usernameField = By.xpath("//android.widget.EditText[@content-desc=\"test-Username\"]");
    private final By passwordField = By.xpath("//android.widget.EditText[@content-desc=\"test-Password\"]");
    private final By loginButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-LOGIN\"]");

    public void login(String username, String password){
        driver.findElement(usernameField).sendKeys(username);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(loginButton).click();
    }
}
