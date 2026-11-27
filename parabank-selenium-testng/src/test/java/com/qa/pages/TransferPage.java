package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class TransferPage extends BasePage {

    public TransferPage(WebDriver driver) {
        super(driver);
    }

    public void transfer(String amount) {
        waitForOptions(By.id("fromAccountId"));
        waitForOptions(By.id("toAccountId"));
        type(By.id("amount"), amount);
        click(By.cssSelector("input[value='Transfer']"));
    }

    public String resultTitle() {
        return text(By.cssSelector("#showResult h1"));
    }
}
