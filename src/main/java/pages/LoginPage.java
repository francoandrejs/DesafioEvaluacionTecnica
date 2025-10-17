package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class LoginPage {
    WebDriver driver;

    @FindBy(id = "user-name")
    WebElement inputUsuario;

    @FindBy(id = "password")
    WebElement inputContraseña;

    @FindBy(id = "login-button")
    WebElement btnLogin;

    @FindBy(xpath = "//h3[@data-test= 'error']")
    WebElement labelMensajeError;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void iniciarSesion(String username, String password) {
        inputUsuario.sendKeys(username);
        inputContraseña.sendKeys(password);
        btnLogin.click();
    }

    public String getLabelMensajeError() {
        return labelMensajeError.getText();
    }
}
