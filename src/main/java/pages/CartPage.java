package pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;

public class CartPage {
    WebDriver driver;

    @FindBy(xpath = "//div[@class = 'inventory_item_name']")
    WebElement nombreDeItemEnCarrito;

    @FindBy(id = "checkout")
    WebElement btnCheckout;

    public CartPage (WebDriver driver) {
        this.driver = driver;
        PageFactory.initElements(driver, this);
    }

    public boolean isVisibleNombreDeItemEnCarrito(String expectedItemName) {
        return nombreDeItemEnCarrito.getText().equals(expectedItemName);
    }

    public void clickBtnCheckout() {
        btnCheckout.click();
    }
}
