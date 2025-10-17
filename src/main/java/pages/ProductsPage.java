package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.Select;

import java.util.List;

public class ProductsPage {
    WebDriver driver;

    @FindBy(xpath = "//span[contains(., 'Products')]")
    WebElement tituloProducts;

    @FindBy(id = "add-to-cart-sauce-labs-backpack")
    WebElement btnAñadirAlCarrito;

    @FindBy(xpath = "//a[@class = 'shopping_cart_link']")
    WebElement btnCarrito;

    @FindBy(xpath = "//select[@class= 'product_sort_container']")
    WebElement dropDownFiltros;

    @FindBy(xpath = "//div[@class= 'inventory_item_price']")
    List<WebElement> precioProducto;

    public ProductsPage(WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isVisibleTituloProducts() {
        return tituloProducts.isDisplayed();
    }

    public void ClickBtnAñadirProductoAlCarrito() {
        btnAñadirAlCarrito.click();
    }

    public void clickBtnCarrito() {
        btnCarrito.click();
    }

    public void ordenarPrecioDeMayorAMenor() {
        Select select = new Select(dropDownFiltros);
        select.selectByVisibleText("Price (high to low)");
    }

    public double obtenerPrecioPrimerProducto() {
        String priceText = precioProducto.get(0).getText().replace("$", "");
        return Double.parseDouble(priceText);
    }

    public double obtenerPrecioUltimoProducto() {
        int lastIndex = precioProducto.size() - 1;
        String priceText = precioProducto.get(lastIndex).getText().replace("$", "");
        return Double.parseDouble(priceText);
    }
}
