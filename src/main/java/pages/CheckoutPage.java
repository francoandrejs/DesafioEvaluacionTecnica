package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CheckoutPage {
    WebDriver driver;

    @FindBy(id = "first-name")
    WebElement inputNombre;

    @FindBy(id = "last-name")
    WebElement inputApellido;

    @FindBy(id = "postal-code")
    WebElement inputCodigoPostal;

    @FindBy(id = "continue")
    WebElement btnContinue;

    public CheckoutPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public void llenarFormularioDeCompra(String firstName, String lastName, String postalCode) {
        inputNombre.sendKeys(firstName);
        inputApellido.sendKeys(lastName);
        inputCodigoPostal.sendKeys(postalCode);
        btnContinue.click();
    }
}
