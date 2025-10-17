package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.*;
import utils.BaseTest;

public class PurchaseTest extends BaseTest {

    @Test
    public void testCompletePurchaseFlow() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);
        CheckoutPage checkoutPage = new CheckoutPage(driver);
        CheckoutOverviewPage overviewPage = new CheckoutOverviewPage(driver);
        ConfirmationPage confirmationPage = new ConfirmationPage(driver);

        loginPage.iniciarSesion("standard_user", "secret_sauce");
        Thread.sleep(2000);
        Assert.assertTrue(productsPage.isVisibleTituloProducts(), "No se encuentra titulo 'Products'");
        Thread.sleep(2000);
        productsPage.ClickBtnAñadirProductoAlCarrito();
        Thread.sleep(2000);
        productsPage.clickBtnCarrito();
        Thread.sleep(2000);
        Assert.assertTrue(cartPage.isVisibleNombreDeItemEnCarrito("Sauce Labs Backpack"), "Producto no está en el carrito.");
        Thread.sleep(2000); // espera 2 segundos
        cartPage.clickBtnCheckout();
        Thread.sleep(2000); // espera 2 segundos
        checkoutPage.llenarFormularioDeCompra("Juanito", "Pérez", "123456");
        Thread.sleep(2000); // espera 2 segundos
        overviewPage.clickBtnFinish();
        Thread.sleep(2000); // espera 2 segundos
        String mensajeEsperado = "Thank you for your order!";
        Thread.sleep(2000); // espera 2 segundos
        Assert.assertEquals(confirmationPage.getMensajeConfirmacion(), mensajeEsperado, "Mensaje de confirmación no es correcto.");
    }
}
