package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class BillPayPage extends BasePage {

    public BillPayPage(WebDriver driver) {
        super(driver);
    }

    public void pay(String payee, String account, String amount) {
        type(By.name("payee.name"), payee);
        type(By.name("payee.address.street"), "20 Lake Road");
        type(By.name("payee.address.city"), "Kandy");
        type(By.name("payee.address.state"), "Central");
        type(By.name("payee.address.zipCode"), "20000");
        type(By.name("payee.phoneNumber"), "0812223344");
        type(By.name("payee.accountNumber"), account);
        type(By.name("verifyAccount"), account);
        type(By.name("amount"), amount);
        click(By.cssSelector("input[value='Send Payment']"));
    }

    public String resultTitle() {
        return text(By.cssSelector("#billpayResult h1"));
    }
}
