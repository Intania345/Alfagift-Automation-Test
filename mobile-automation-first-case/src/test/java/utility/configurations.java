package utility;

import io.appium.java_client.AppiumDriver;
import org.openqa.selenium.remote.DesiredCapabilities;
// import io.appium.java_client.android.AndroidDriver;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.MalformedURLException;
import java.net.URI;
import java.net.URL;

public class configurations {

    static AppiumDriver driver;

    public static AppiumDriver getDriver() throws Exception {
        DesiredCapabilities cap = new DesiredCapabilities();

        String deviceName = System.getProperty("deviceName");
        String deviceId = System.getProperty("uuid");
        String androidVersion = System.getProperty("platformVersion");

        if (deviceId == null || deviceId.isEmpty()) {
            deviceId = getConnectedDevice();
        }
        if (deviceName == null || deviceName.isEmpty()) {
            deviceName = deviceId;
        }
        if (androidVersion == null || androidVersion.isEmpty()) {
            androidVersion = getAndroidVersion(deviceId);
        }

        cap.setCapability("autoGrantPermissions", true);
        cap.setCapability("noReset", false);
        cap.setCapability("deviceName", deviceName);
        cap.setCapability("uuid", deviceId);
        cap.setCapability("platformName", "Android");
        cap.setCapability("platformVersion", androidVersion);
        cap.setCapability("appPackage", "com.swaglabsmobileapp");
        cap.setCapability("appActivity", "com.swaglabsmobileapp.MainActivity");
        cap.setCapability("automationName", "UIAutomator2");
        cap.setCapability("adbExecTimeout", 100000);

        URL url = URI.create("http://127.0.0.1:4723").toURL();
        driver = new AppiumDriver(url, cap);

        System.out.println("Device Name: " + deviceName);
        System.out.println("uuid: " + deviceId);
        System.out.println("Platform Version: " + androidVersion);

        Thread.sleep(20000);

        return driver;
    }

    private static String getConnectedDevice() throws Exception {
        Process process = Runtime.getRuntime().exec("adb devices");
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String line;
        while ((line = reader.readLine()) != null) {
            if (line.endsWith("device") && !line.startsWith("List")) {
                return line.split("\\t")[0];
            }
        }
        return "emulator-5554";
    }

    private static String getAndroidVersion(String deviceId) throws Exception {
        Process process = Runtime.getRuntime().exec("adb -s " + deviceId + " shell getprop ro.build.version.release");
        BufferedReader reader = new BufferedReader(new InputStreamReader(process.getInputStream()));
        String version = reader.readLine();
        return (version != null && !version.isEmpty()) ? version.trim() : "12";
    }

    public static void quitDriver() {
        if (driver != null) {
            driver.quit();
            driver = null;
        }
    }

}
