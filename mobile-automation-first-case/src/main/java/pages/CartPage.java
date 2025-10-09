package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CartPage {

    static AppiumDriver driver;

    private final By backpackTotalItem = By.xpath("(//android.widget.TextView[@text=\"1\"])[1]");
    private final By backpackTitleItem = By.xpath("//android.widget.TextView[@text=\"Sauce Labs Backpack\"]");
    private final By backpackPrice = By.xpath("//android.widget.TextView[@text=\"$29.99\"]");
    private final By backpackRemoveButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-REMOVE\"]");

    private final By bikelikeTotalItem = By.xpath("(//android.widget.TextView[@text=\"1\"])[2]");
    private final By bikelikeTitleItem = By.xpath("//android.widget.TextView[@text=\"Sauce Labs Bike Light\"]");
    private final By bikelikePrice = By.xpath("//android.widget.TextView[@text=\"$9.99\"]");
    private final By bikelikeRemoveButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-REMOVE\"]");
    private final By checkOutButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-CHECKOUT\"]");

    public CartPage(AppiumDriver driver) {
        CartPage.driver = driver;
    }

    public void VerifyCartPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(20));
        wait.until(ExpectedConditions.presenceOfElementLocated(backpackTotalItem));
        driver.findElement(backpackTotalItem).isDisplayed();
        driver.findElement(backpackTitleItem).isDisplayed();
        driver.findElement(backpackPrice).isDisplayed();
        driver.findElement(backpackRemoveButton).isDisplayed();
        driver.findElement(bikelikeTotalItem).isDisplayed();
        driver.findElement(bikelikeTitleItem).isDisplayed();
        driver.findElement(bikelikePrice).isDisplayed();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().description(\"test-CHECKOUT\"));"));
        wait.until(ExpectedConditions.presenceOfElementLocated(bikelikeRemoveButton));
        driver.findElement(bikelikeRemoveButton).isDisplayed();
        wait.until(ExpectedConditions.presenceOfElementLocated(checkOutButton));
        driver.findElement(checkOutButton).isDisplayed();
    }

    public void ClickCheckOutButton() {
        driver.findElement(checkOutButton).click();
    }

}



