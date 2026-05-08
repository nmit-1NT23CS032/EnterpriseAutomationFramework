package pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class CartPage {

    WebDriver driver;

    // Constructor
    public CartPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locator
    By cartItem =
            By.className("inventory_item_name");

    // Method
    public boolean isProductDisplayed() {

        return driver.findElement(cartItem)
                     .isDisplayed();
    }
}