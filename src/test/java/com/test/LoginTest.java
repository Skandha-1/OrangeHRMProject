package com.test;

import com.base.BaseTest;
import com.pages.*;

import org.testng.annotations.Test;

public class LoginTest extends BaseTest {

    @Test
    public void testCompleteUserFlow() throws InterruptedException {

        
        LoginPage loginPage = new LoginPage(driver);
        loginPage.login("Admin", "admin123");

        
        DashboardPage dashboardPage = new DashboardPage(driver);
        dashboardPage.clickAdminMenu();

        
        AdminPage adminPage = new AdminPage(driver);
        adminPage.openAdminSection();
        adminPage.clickAddButton();

        String employeeName = "Thomas Minh Nguyen";
        String username = "Skandha1456";
        String password = "Jelly@123";
        String confirmPassword = "Jelly@123";

        adminPage.fillUserDetails(employeeName, username, password, confirmPassword);
        adminPage.saveUser();


       
        SearchPage searchPage = new SearchPage(driver); 
        searchPage.searchUser(username, "Admin", "Enabled");

        Thread.sleep(1000);  

        
        EditUserPage editPage = new EditUserPage(driver);
        editPage.editUserStatus("Disabled");

        Thread.sleep(1000); 

        
        searchPage.searchUser(username, "Admin", "Disabled");

        
        DeleteUserPage deletePage = new DeleteUserPage(driver);
        deletePage.deleteUser();

        Thread.sleep(2000); 

        
        LogoutPage logoutPage = new LogoutPage(driver);
        logoutPage.logout();
    }
}
