package org.example.pages;

import io.appium.java_client.AppiumDriver;

import org.openqa.selenium.By;
import org.openqa.selenium.interactions.PointerInput;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;
import java.util.Collections;


import org.openqa.selenium.interactions.Sequence;

public class ProductDetailPage {

    private AppiumDriver driver;
    private WebDriverWait wait;

    public ProductDetailPage(AppiumDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(15));
    }

    // Localizadores
    private By plusButton = By.id("com.saucelabs.mydemoapp.android:id/plusIV");

    // Validando que existe el icono del carrito
    private By cartIcon = By.id("com.saucelabs.mydemoapp.android:id/cartIV");

    private void scrollDown() {
        int width = driver.manage().window().getSize().width;
        int height = driver.manage().window().getSize().height;

        int startX = width / 2;
        int startY = (int) (height * 0.75);
        int endY = (int) (height * 0.25);

        PointerInput finger = new PointerInput(PointerInput.Kind.TOUCH, "finger");
        Sequence swipe = new Sequence(finger, 1);

        swipe.addAction(finger.createPointerMove(Duration.ZERO, PointerInput.Origin.viewport(), startX, startY));
        swipe.addAction(finger.createPointerDown(PointerInput.MouseButton.LEFT.asArg()));
        swipe.addAction(finger.createPointerMove(Duration.ofMillis(800), PointerInput.Origin.viewport(), startX, endY));
        swipe.addAction(finger.createPointerUp(PointerInput.MouseButton.LEFT.asArg()));

        driver.perform(Collections.singletonList(swipe));
    }



    public void addUnits(int units) {

        // ID real del botón Add to cart
        By addToCartButton = By.id("com.saucelabs.mydemoapp.android:id/cartBt");

        // Scroll hasta encontrarlo
        for (int i = 0; i < 4; i++) {
            try {
                if (driver.findElement(addToCartButton).isDisplayed()) break;
            } catch (Exception e) {
                scrollDown();
            }
        }

        // Aumentar unidades si corresponde
        for (int i = 1; i < units; i++) {
            wait.until(ExpectedConditions.elementToBeClickable(plusButton)).click();
        }

        // Click al botón Add to cart
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButton)).click();
    }



    public boolean cartIconIsVisible() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(cartIcon));
            return true;
        } catch (Exception e) {
            return false;
        }
    }
}
