package org.example.pages;

import io.appium.java_client.AppiumBy;
import io.appium.java_client.AppiumDriver;
import io.appium.java_client.android.AndroidDriver;
import org.openqa.selenium.By;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;

public class ProductsPage {

    private AndroidDriver driver;
    private WebDriverWait wait;

    public ProductsPage(AppiumDriver driver) {
        this.driver = (AndroidDriver) driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    private By productList = By.id("com.saucelabs.mydemoapp.android:id/productRV");

    private By productName(String name) {
        return By.xpath("//android.widget.TextView[@resource-id='com.saucelabs.mydemoapp.android:id/titleTV' and @text='" + name + "']");
    }

    private By productImage(String name) {
        return By.xpath("//android.widget.ImageView[@resource-id='com.saucelabs.mydemoapp.android:id/productIV' and @content-desc='" + name + "']");
    }

    public void waitForProductsLoaded() {
        wait.until(ExpectedConditions.presenceOfElementLocated(productList));
    }

    // Realizando Scroll
    private void scrollToProduct(String name) {
        try {
            driver.findElement(
                    AppiumBy.androidUIAutomator(
                            "new UiScrollable(new UiSelector().resourceId(\"com.saucelabs.mydemoapp.android:id/scrollView\"))" +
                                    ".scrollIntoView(new UiSelector().text(\"" + name + "\"));"
                    )
            );
        } catch (Exception ignored) {}
    }


    public void openProduct(String name) {

        //Scrollear hasta encontrar el nombre
        scrollToProduct(name);

        //Confirmando que el nombre existe
        wait.until(ExpectedConditions.visibilityOfElementLocated(productName(name)));

        // Click en la imagen del producto
        wait.until(ExpectedConditions.elementToBeClickable(productImage(name))).click();
    }
}
