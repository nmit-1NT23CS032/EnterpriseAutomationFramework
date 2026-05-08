package tests;

import org.testng.Assert;

import org.testng.annotations.Test;

import com.aventstack.extentreports.ExtentReports;

import com.aventstack.extentreports.ExtentTest;

import base.BaseTest;

import pages.LoginPage;

import utils.ExtentManager;

public class LoginTest extends BaseTest {

    @Test
    public void validLoginTest() {

        ExtentReports extent =
                ExtentManager.getInstance();

        ExtentTest test =
                extent.createTest(
                "Valid Login Test");

        LoginPage loginPage =
                new LoginPage(driver);

        loginPage.login(
                "standard_user",
                "secret_sauce");

        String currentUrl =
                driver.getCurrentUrl();

        Assert.assertTrue(
                currentUrl.contains(
                "inventory"));

        test.pass(
                "Login Successful");

        extent.flush();

        System.out.println(
                "Login Successful");
    }
}