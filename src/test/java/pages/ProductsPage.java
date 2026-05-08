package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class ProductsPage {

    WebDriver driver;

    // Constructor
    public ProductsPage(WebDriver driver) {
        this.driver = driver;
    }

    // Locators
    By addToCartButton =
            By.id("add-to-cart-sauce-labs-backpack");

    By cartIcon =
            By.className("shopping_cart_link");

    By cartBadge =
            By.className("shopping_cart_badge");

    // Methods
    public void addProductToCart() {

        driver.findElement(addToCartButton).click();
    }

    public void openCart() {

        driver.findElement(cartIcon).click();
    }

    public String getCartCount() {

        return driver.findElement(cartBadge).getText();
    }
}