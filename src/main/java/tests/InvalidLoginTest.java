package tests;

import org.testng.Assert;
import org.testng.annotations.Test;
import pages.LoginPage;
import utils.BaseTest;
public class InvalidLoginTest extends BaseTest{

    //Validación de Login Inválido
    @Test
    public void testInvalidLoginLockedOutUser() throws InterruptedException {
        driver.get("https://www.saucedemo.com/");

        LoginPage loginPage = new LoginPage(driver);

        loginPage.iniciarSesion("locked_out_user", "secret_sauce");
        Thread.sleep(2000);
        String mensajeEsperado = "Epic sadface: Sorry, this user has been locked out.";
        Thread.sleep(2000);
        String mesajeActual = loginPage.getLabelMensajeError();
        Thread.sleep(2000);
        Assert.assertEquals(mesajeActual, mensajeEsperado, "El mensaje de error no coincide con lo esperado.");
    }
}
