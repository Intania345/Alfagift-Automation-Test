package pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class CheckoutPage {

    static AppiumDriver driver;

    private final By checkoutPageTitle = By.xpath("//android.widget.TextView[@text=\"CHECKOUT: INFORMATION\"]");
    private final By firstNameField = By.xpath("//android.widget.EditText[@content-desc=\"test-First Name\"]");
    private final By lastNameField = By.xpath("//android.widget.EditText[@content-desc=\"test-Last Name\"]");
    private final By postalCodeField = By.xpath("//android.widget.EditText[@content-desc=\"test-Zip/Postal Code\"]");
    private final By continueButon = By.xpath("//android.view.ViewGroup[@content-desc=\"test-CONTINUE\"]");

    private final By backpackItemQty = By.xpath("(//android.widget.TextView[@text=\"1\"])[1]");
    private final By backpackItemName = By.xpath("//android.widget.TextView[@text=\"Sauce Labs Backpack\"]");
    private final By backpackItemPrice = By.xpath("//android.widget.TextView[@text=\"$29.99\"]");
    private final By bikelikeItemQty = By.xpath("(//android.widget.TextView[@text=\"1\"])[2]");
    private final By bikelikeItemName = By.xpath("//android.widget.TextView[@text=\"Sauce Labs Bike Light\"]");
    private final By bikelikeItemPrice = By.xpath("//android.widget.TextView[@text=\"$9.99\"]");
    private final By paymentInfoText = By.xpath("//android.widget.TextView[@text=\"Payment Information:\"]");
    private final By sauceCardText = By.xpath("//android.widget.TextView[@text=\"SauceCard #31337\"]");
    private final By shippingInfoText = By.xpath("//android.widget.TextView[@text=\"Shipping Information:\"]");
    private final By shipperInfoText = By.xpath("//android.widget.TextView[@text=\"FREE PONY EXPRESS DELIVERY!\"]");
    private final By totalPriceText = By.xpath("//android.widget.TextView[@text=\"Item total: $39.98\"]");
    private final By taxPriceText = By.xpath("//android.widget.TextView[@text=\"Tax: $3.20\"]");
    private final By amountTotalPriceText = By.xpath("//android.widget.TextView[@text=\"Total: $43.18\"]");
    private final By finishButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-FINISH\"]");

    private final By completeText = By.xpath("//android.widget.TextView[@text=\"CHECKOUT: COMPLETE!\"]");
    private final By thankYouText = By.xpath("//android.widget.TextView[@text=\"THANK YOU FOR YOU ORDER\"]");
    private final By detailText = By.xpath("//android.widget.TextView[@text=\"Your order has been dispatched, and will arrive just as fast as the pony can get there!\"]");
    private final By successImage = By.xpath("//android.widget.ScrollView[@content-desc=\"test-CHECKOUT: COMPLETE!\"]/android.view.ViewGroup/android.widget.ImageView");
    private final By backHomeButton = By.xpath("//android.view.ViewGroup[@content-desc=\"test-BACK HOME\"]");

    public CheckoutPage(AppiumDriver driver) {
        CheckoutPage.driver = driver;
    }

    public void fillOutCheckoutInformation(String firstName, String lastName, String postalCode) {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(35));
        wait.until(ExpectedConditions.presenceOfElementLocated(checkoutPageTitle));
        driver.findElement(checkoutPageTitle).isDisplayed();
        driver.findElement(firstNameField).sendKeys(firstName);
        driver.findElement(lastNameField).sendKeys(lastName);
        driver.findElement(postalCodeField).sendKeys(postalCode);
        wait.until(ExpectedConditions.presenceOfElementLocated(continueButon));
        driver.findElement(continueButon).isDisplayed();
        driver.findElement(continueButon).click();
    }

    public void VerifyCheckOutReviewPage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(backpackItemQty));
        driver.findElement(backpackItemQty).isDisplayed();
        driver.findElement(backpackItemName).isDisplayed();
        driver.findElement(backpackItemPrice).isDisplayed();
        driver.findElement(bikelikeItemQty).isDisplayed();
        driver.findElement(bikelikeItemName).isDisplayed();
        driver.findElement(bikelikeItemPrice).isDisplayed();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"Payment Information:\"));"));
        wait.until(ExpectedConditions.presenceOfElementLocated(paymentInfoText));
        driver.findElement(paymentInfoText).isDisplayed();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().text(\"Shipping Information:\"));"));
        wait.until(ExpectedConditions.presenceOfElementLocated(sauceCardText));
        driver.findElement(sauceCardText).isDisplayed();
        driver.findElement(shippingInfoText).isDisplayed();
        driver.findElement(shipperInfoText).isDisplayed();
        driver.findElement(totalPriceText).isDisplayed();
        driver.findElement(taxPriceText).isDisplayed();
        driver.findElement(amountTotalPriceText).isDisplayed();
        driver.findElement(AppiumBy.androidUIAutomator("new UiScrollable(new UiSelector().scrollable(true))" + ".scrollIntoView(new UiSelector().description(\"test-FINISH\"));"));
        wait.until(ExpectedConditions.presenceOfElementLocated(finishButton));
        driver.findElement(finishButton).isDisplayed();
    }

    public void ClickFinishButton() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(finishButton));
        driver.findElement(finishButton).click();
    }

    public void VerifyCheckOutCompletePage() {
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(completeText));
        driver.findElement(completeText).isDisplayed();
        driver.findElement(thankYouText).isDisplayed();
        driver.findElement(detailText).isDisplayed();
        driver.findElement(successImage).isDisplayed();
        wait.until(ExpectedConditions.presenceOfElementLocated(backHomeButton));
        driver.findElement(backHomeButton).isDisplayed();
    }
}



























