package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import pages.ProductsPage;
import utils.BaseTest;
public class OrderProductsTest extends BaseTest{

    //Ordenamiento de Productos
    @Test
    public void ordenamientoDeProductos() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);
        ProductsPage productsPage = new ProductsPage(driver);

        loginPage.iniciarSesion("standard_user", "secret_sauce");
        Thread.sleep(2000);
        Assert.assertTrue(productsPage.isVisibleTituloProducts(), "No se encuentra titulo 'Products'");
        Thread.sleep(2000);
        productsPage.ordenarPrecioDeMayorAMenor();
        Thread.sleep(2000);
        double primerPrecio = productsPage.obtenerPrecioPrimerProducto();
        double ultimoPrecio = productsPage.obtenerPrecioUltimoProducto();
        Thread.sleep(2000);
        Assert.assertTrue(primerPrecio > ultimoPrecio, "El orden de precios no es correcto.");
    }
}
