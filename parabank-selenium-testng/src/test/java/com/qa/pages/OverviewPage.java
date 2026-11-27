package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class OverviewPage extends BasePage {

    public OverviewPage(WebDriver driver) {
        super(driver);
    }

    public boolean hasAccounts() {
        return visible(By.cssSelector("#accountTable tbody tr td a")).isDisplayed();
    }
}
