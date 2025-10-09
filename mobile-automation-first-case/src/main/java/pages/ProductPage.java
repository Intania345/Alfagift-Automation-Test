package pages;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductPage {

    static AppiumDriver driver;

    private final By backpackProduct = By.xpath("//android.widget.TextView[@content-desc=\"test-Item title\" and @text=\"Sauce Labs Backpack\"]");
    private final By bikelikeProduct = By.xpath("//android.widget.TextView[@content-desc=\"test-Item title\" and @text=\"Sauce Labs Bike Light\"]");
    private final By backpackPrice = By.xpath("//android.widget.TextView[@content-desc=\"test-Price\" and @text=\"$29.99\"]");
    private final By bikelikePrice = By.xpath("//android.widget.TextView[@content-desc=\"test-Price\" and @text=\"$9.99\"]");
    private final By backpackAddToCartButton = By.xpath("(//android.view.ViewGroup[@content-desc=\"test-ADD TO CART\"])[1]");
    private final By bikelikeAddToCartButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-ADD TO CART\"]");
    private final By backpackRemoveButton = By.xpath("(//android.view.ViewGroup[@content-desc=\"test-REMOVE\"])[1]");
    private final By bikelikeRemoveButton = By.xpath("(//android.view.ViewGroup[@content-desc=\"test-REMOVE\"])[2]");
    private final By totalItemCart = By.xpath("//android.widget.TextView[@text=\"2\"]");
    private final By itemCartButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-Cart\"]");

    public ProductPage(AppiumDriver driver) {
        ProductPage.driver = driver;
    }

    public void SelectProduct() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(backpackProduct));
        driver.findElement(backpackProduct).isDisplayed();
        driver.findElement(bikelikeProduct).isDisplayed();
        driver.findElement(backpackPrice).isDisplayed();
        driver.findElement(bikelikePrice).isDisplayed();
        wait.until(ExpectedConditions.presenceOfElementLocated(backpackAddToCartButton));
        driver.findElement(backpackAddToCartButton).click();
        wait.until(ExpectedConditions.presenceOfElementLocated(bikelikeAddToCartButton));
        driver.findElement(bikelikeAddToCartButton).click();
    }

    public void VerifyAfterAddedToCart() {
        driver.findElement(backpackRemoveButton).isDisplayed();
        driver.findElement(bikelikeRemoveButton).isDisplayed();
        driver.findElement(totalItemCart).isDisplayed();
        driver.findElement(itemCartButton).isDisplayed();
    }

    public void ClickCartButton() {
        driver.findElement(itemCartButton).click();
    }

}











