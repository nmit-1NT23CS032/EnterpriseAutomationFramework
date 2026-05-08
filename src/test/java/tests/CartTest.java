package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CartPage;

public class CartTest extends BaseTest {

    @Test
    public void addToCartTest() {

        // Login
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        // Products Page
        ProductsPage productsPage =
                new ProductsPage(driver);

        // Add product to cart
        productsPage.addProductToCart();

        // Verify cart count
        String cartCount =
                productsPage.getCartCount();

        Assert.assertEquals(cartCount, "1");

        // Open cart
        productsPage.openCart();

        // Cart Page
        CartPage cartPage =
                new CartPage(driver);

        // Verify product is displayed
        Assert.assertTrue(
                cartPage.isProductDisplayed());

        System.out.println(
                "Product Added Successfully");
    }
}