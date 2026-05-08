package tests;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;
import pages.LoginPage;
import pages.ProductsPage;
import pages.CheckoutPage;

public class CheckoutTest extends BaseTest {

    @Test
    public void checkoutWorkflowTest() {

        // Login
        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        // Add Product
        ProductsPage productsPage =
                new ProductsPage(driver);

        productsPage.addProductToCart();

        productsPage.openCart();

        // Checkout
        CheckoutPage checkoutPage =
                new CheckoutPage(driver);

        checkoutPage.clickCheckout();

        checkoutPage.enterFirstName("Arifa");

        checkoutPage.enterLastName("Zareen");

        checkoutPage.enterPostalCode("517001");

        checkoutPage.clickContinue();

        checkoutPage.clickFinish();

        // Verification
        String successText =
                checkoutPage.getSuccessMessage();

        Assert.assertTrue(
                successText.contains("Thank you"));

        System.out.println(
                "Checkout Completed Successfully");
    }
}