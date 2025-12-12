package org.example.steps;

import io.appium.java_client.AppiumDriver;
import io.cucumber.java.en.*;
import org.example.pages.ProductDetailPage;
import org.example.pages.ProductsPage;
import org.example.utils.DriverFactory;

import static org.junit.Assert.*;

public class PurchaseSteps {

    private AppiumDriver driver;
    private ProductsPage productsPage;
    private ProductDetailPage detailPage;

    @Given("estoy en la aplicación de SauceLabs")
    public void estoy_en_la_aplicacion_de_sauceLabs() {

        driver = DriverFactory.getDriver();

        // Esperamos explícitamente que esté el RecyclerView
        productsPage = new ProductsPage(driver);
        productsPage.waitForProductsLoaded();
    }


    @And("valido que carguen correctamente los productos en la galeria")
    public void valido_galeria() {
        productsPage.waitForProductsLoaded();
    }

    @When("agrego {int} del siguiente producto {string}")
    public void agrego_producto(int unidades, String nombreProducto) {

        // Abriendo el detalle del producto
        productsPage.openProduct(nombreProducto);

        // Creando objeto del producto
        detailPage = new ProductDetailPage(driver);

        // Agregando unidades
        detailPage.addUnits(unidades);
    }

    @Then("valido el carrito de compra actualice correctamente")
    public void valido_carrito() {
        assertTrue("El carrito no se actualizó correctamente",
                detailPage.cartIconIsVisible());
    }
}
