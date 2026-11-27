package com.qa.tests;

import com.qa.base.BaseTest;
import com.qa.pages.*;
import org.testng.Assert;
import org.testng.annotations.Test;

public class ParaBankTest extends BaseTest {
    // Hama run ekakama aluth username ekak
    private final String username = "qa" + System.currentTimeMillis();
    private final String password = "Test@123";

    @Test(priority = 1)
    public void registerNewUser() {
        new LoginPage(driver).goToRegister();
        RegisterPage register = new RegisterPage(driver);
        register.register(username, password);
        Assert.assertTrue(register.successMessage().contains("created successfully"));
    }

    @Test(priority = 2, dependsOnMethods = "registerNewUser")
    public void logoutAndLogin() {
        LoginPage login = new LoginPage(driver);
        login.openMenu("Log Out");
        Assert.assertTrue(login.isLoginFormShown());
        login.login(username, password);
        Assert.assertTrue(new OverviewPage(driver).hasAccounts());
    }

    @Test(priority = 3, dependsOnMethods = "logoutAndLogin")
    public void openNewAccount() {
        OpenAccountPage page = new OpenAccountPage(driver);
        page.openMenu("Open New Account");
        String accountId = page.openSavingsAccount();
        Assert.assertTrue(accountId.matches("\\d+"), "Account number: " + accountId);
    }

    @Test(priority = 4, dependsOnMethods = "openNewAccount")
    public void transferFunds() {
        TransferPage page = new TransferPage(driver);
        page.openMenu("Transfer Funds");
        page.transfer("10");
        Assert.assertEquals(page.resultTitle(), "Transfer Complete!");
    }

    @Test(priority = 5, dependsOnMethods = "logoutAndLogin")
    public void payBill() {
        BillPayPage page = new BillPayPage(driver);
        page.openMenu("Bill Pay");
        page.pay("Electricity Board", "12345", "5");
        Assert.assertEquals(page.resultTitle(), "Bill Payment Complete");
    }

    @Test(priority = 6, dependsOnMethods = "logoutAndLogin")
    public void viewAccountsOverview() {
        OverviewPage page = new OverviewPage(driver);
        page.openMenu("Accounts Overview");
        Assert.assertTrue(page.hasAccounts());
    }
}
