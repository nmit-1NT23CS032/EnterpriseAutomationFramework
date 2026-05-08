package pages;

import org.openqa.selenium.By;

import org.openqa.selenium.WebDriver;

import utils.WaitUtils;

public class LoginPage {

    WebDriver driver;

    // Constructor
    public LoginPage(WebDriver driver) {

        this.driver = driver;
    }

    // Locators
    By username =
            By.id("user-name");

    By password =
            By.id("password");

    By loginButton =
            By.id("login-button");

    // Methods
    public void enterUsername(String user) {

        WaitUtils.waitForElement(
                driver,
                username)
                .sendKeys(user);
    }

    public void enterPassword(String pass) {

        WaitUtils.waitForElement(
                driver,
                password)
                .sendKeys(pass);
    }

    public void clickLogin() {

        WaitUtils.waitForElement(
                driver,
                loginButton)
                .click();
    }

    public void login(
            String user,
            String pass) {

        enterUsername(user);

        enterPassword(pass);

        clickLogin();
    }
}