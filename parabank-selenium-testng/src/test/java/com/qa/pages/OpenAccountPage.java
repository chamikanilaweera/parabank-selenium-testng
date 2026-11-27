package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.support.ui.Select;

public class OpenAccountPage extends BasePage {

    public OpenAccountPage(WebDriver driver) {
        super(driver);
    }

    public String openSavingsAccount() {
        waitForOptions(By.id("fromAccountId"));
        new Select(visible(By.id("type"))).selectByVisibleText("SAVINGS");
        click(By.cssSelector("input[value='Open New Account']"));
        By newId = By.id("newAccountId");
        wait.until(d -> !d.findElement(newId).getText().isBlank());
        return text(newId);
    }
}
