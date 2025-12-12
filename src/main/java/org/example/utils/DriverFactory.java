package org.example.utils;

import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.remote.DesiredCapabilities;

import java.net.URL;

public class DriverFactory {

    private static AppiumDriver driver;

    public static AppiumDriver getDriver() {
        if (driver == null) {
            startDriver();
        }
        return driver;
    }

    private static void startDriver() {
        DesiredCapabilities caps = new DesiredCapabilities();
        caps.setCapability("platformName", "Android");
        caps.setCapability("automationName", "UiAutomator2");
        caps.setCapability("deviceName", "HUAWEI_P10");
        caps.setCapability("udid", "YLM0218105000399");

        caps.setCapability("appPackage", "com.saucelabs.mydemoapp.android");

        // Activity
        caps.setCapability("appActivity", "com.saucelabs.mydemoapp.android.view.activities.SplashActivity");

        // Permitir que Appium espere la siguiente activity
        caps.setCapability("appWaitActivity", "*");

        // Evitamos reinstalaciones
        caps.setCapability("noReset", true);

        // Permisos automáticos
        caps.setCapability("autoGrantPermissions", true);

        try {
            driver = new AndroidDriver(new URL("http://127.0.0.1:4723"), caps);
        } catch (Exception e) {
            throw new RuntimeException(e);
        }
    }
}
