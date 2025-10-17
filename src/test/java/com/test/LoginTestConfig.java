package com.test;

import com.base.BaseTest_config;
import com.pages.DashboardPage;
import com.pages.LoginPage;
import com.pages.LogoutPage;
import org.testng.annotations.Test;

public class LoginTestConfig extends BaseTest_config {

    @Test
    public void testValidLogin() throws InterruptedException {
        String username = config.getProperty("username");
        String password = config.getProperty("password");

        LoginPage loginPage = new LoginPage(driver);
        loginPage.login(username, password);
        //DashboardPage dashboardPage = new DashboardPage(driver);
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.logout();
    }
}

