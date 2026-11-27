package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class LoginPage extends BasePage {

    public LoginPage(WebDriver driver) {
        super(driver);
    }

    public void goToRegister() {
        click(By.linkText("Register"));
    }

    public void login(String username, String password) {
        type(By.name("username"), username);
        type(By.name("password"), password);
        click(By.cssSelector("input[value='Log In']"));
    }

    public boolean isLoginFormShown() {
        return visible(By.name("username")).isDisplayed();
    }
}
