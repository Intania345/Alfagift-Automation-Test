package pages;

import org.openqa.selenium.By;
import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class loginPage {

    static AppiumDriver driver;

    public loginPage(AppiumDriver driver){

        loginPage.driver = driver;
    }

    private final By nomorHPField = By.xpath("//*[@text=\"Nomor HP/No. kartu member\"]");
    private final By passwordField = By.xpath("//*[@text=\"Password\"]");
    private final By masukButton = By.xpath("//*[@text=\"MASUK\"]");
    private final By nextButton = By.xpath("//*[@text=\"Selanjutnya\"]");
    private final By titleModal = By.xpath("//*[@text=\"Pesan\"]");
    private final By textModal = By.xpath("//*[@text=\"Nomor handphone yang Anda masukkan belum terdaftar. Mohon periksa kembali.\"]");
    private final By okModal = By.xpath("//*[@text=\"OK\"]");


    public void goToLoginPage(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(masukButton));
        driver.findElement(masukButton).click();
    }

    public void login(String nomorHP, String password){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(30));
        wait.until(ExpectedConditions.presenceOfElementLocated(nomorHPField));
        driver.findElement(nomorHPField).sendKeys(nomorHP);
        driver.findElement(passwordField).sendKeys(password);
        driver.findElement(nextButton).click();
    }

    public void errorValidation(){
        WebDriverWait wait = new WebDriverWait(driver, Duration.ofSeconds(40));
        wait.until(ExpectedConditions.presenceOfElementLocated(titleModal));
        driver.findElement(titleModal).isDisplayed();
        driver.findElement(textModal).isDisplayed();
        driver.findElement(okModal).isDisplayed();
    }

}
