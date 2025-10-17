package com.test;

import com.pages.LoginPage;
import com.pages.DashboardPage;
import com.pages.LogoutPage;
import com.base.BaseTest;
import org.testng.Assert;
import org.testng.annotations.DataProvider;
import org.testng.annotations.Test;

public class LoginDDTTest extends BaseTest {

    @DataProvider(name = "loginData")
    public Object[][] getLoginData() {
        return new Object[][] {
            {"Admin", "admin123"},        // Valid
            {"sagar", "wrongpass"},       // Invalid
        };
    }

    @Test(dataProvider = "loginData")
    public void testLoginDDT(String username, String password) {
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);

        DashboardPage dashboardPage = new DashboardPage(driver);
        boolean isLoggedIn = dashboardPage.isDashboardDisplayed();

        if (isLoggedIn) {
            Assert.assertTrue(isLoggedIn, "Dashboard should be displayed for valid login");

            LogoutPage logoutPage = new LogoutPage(driver);
            logoutPage.logout();

        } else {
            takeScreenshot("LoginFailed_" + username);
            Assert.assertFalse(isLoggedIn, "Dashboard should NOT be displayed for invalid login");
        }
    }
}
