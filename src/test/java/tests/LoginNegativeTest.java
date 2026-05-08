package tests;

import org.openqa.selenium.By;

import org.testng.Assert;
import org.testng.annotations.Test;

import base.BaseTest;

import pages.LoginPage;

import utils.ScreenshotUtil;

public class LoginNegativeTest extends BaseTest {

    @Test
    public void invalidLoginTest() throws Exception {

        // Create Login Page Object
        LoginPage loginPage =
                new LoginPage(driver);

        // Perform Invalid Login
        loginPage.login(
                "wrong_user",
                "wrong_password");

        // Capture Error Message
        String errorMessage =
                driver.findElement(
                By.cssSelector("h3[data-test='error']"))
                .getText();

        // Assertion
        Assert.assertTrue(
                errorMessage.contains(
                "Username and password"));

        // Capture Screenshot
        ScreenshotUtil.captureScreenshot(
                driver,
                "InvalidLogin");

        System.out.println(
                "Invalid Login Verified");
    }
}