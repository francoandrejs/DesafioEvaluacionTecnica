package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.CartPage;
import pages.LoginPage;
import pages.ProductsPage;
import utils.BaseTest;

public class LoginTest extends BaseTest {

    //Agregar items al carrito
    @Test
    public void testAddItemToCart() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);
        CartPage cartPage = new CartPage(driver);

        loginPage.iniciarSesion("standard_user", "secret_sauce");
        Thread.sleep(2000);
        Assert.assertTrue(productsPage.isVisibleTituloProducts(), "No se encuentra titulo 'Products'");
        Thread.sleep(2000);
        productsPage.ClickBtnAñadirProductoAlCarrito();
        Thread.sleep(2000);
        productsPage.clickBtnCarrito();
        Thread.sleep(2000);
        Assert.assertTrue(cartPage.isVisibleNombreDeItemEnCarrito("Sauce Labs Backpack"), "El producto no está en el carrito.");
    }
}
