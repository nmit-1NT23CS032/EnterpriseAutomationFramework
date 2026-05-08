package tests;

import java.util.List;

import org.testng.annotations.Test;

import base.BaseTest;

import pages.LoginPage;

import utils.CSVUtils;

public class DataDrivenLoginTest extends BaseTest {

    @Test
    public void loginWithCSVData()
            throws Exception {

        List<String[]> data =
                CSVUtils.readCSV(
                "src/test/resources/testdata.csv");

        for (int i = 1; i < data.size(); i++) {

            String username =
                    data.get(i)[0];

            String password =
                    data.get(i)[1];

            driver.get(
            "https://www.saucedemo.com/");

            LoginPage loginPage =
                    new LoginPage(driver);

            loginPage.login(
                    username,
                    password);

            System.out.println(
                    "Tested with: "
                    + username);
        }
    }
}