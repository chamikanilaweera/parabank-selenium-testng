package com.qa.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public class RegisterPage extends BasePage {

    public RegisterPage(WebDriver driver) {
        super(driver);
    }

    public void register(String username, String password) {
        type(By.id("customer.firstName"), "Test");
        type(By.id("customer.lastName"), "User");
        type(By.id("customer.address.street"), "10 Main Street");
        type(By.id("customer.address.city"), "Colombo");
        type(By.id("customer.address.state"), "Western");
        type(By.id("customer.address.zipCode"), "00100");
        type(By.id("customer.phoneNumber"), "0771234567");
        type(By.id("customer.ssn"), "123456789");
        type(By.id("customer.username"), username);
        type(By.id("customer.password"), password);
        type(By.id("repeatedPassword"), password);
        click(By.cssSelector("input[value='Register']"));
    }

    public String successMessage() {
        By message = By.xpath("//p[contains(text(),'created successfully')]");
        return text(message);
    }
}
