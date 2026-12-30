package com.dyad.qa.pages;

import com.dyad.qa.utils.TestData.Customer;
import com.dyad.qa.utils.WaitUtils;
import org.openqa.selenium.By;

public class RegistrationPage extends BasePage {
    private final By registerLink = By.linkText("Register");
    private final By male = By.id("gender-male");
    private final By firstName = By.id("FirstName");
    private final By lastName = By.id("LastName");
    private final By email = By.id("Email");
    private final By password = By.id("Password");
    private final By confirmPassword = By.id("ConfirmPassword");
    private final By registerButton = By.id("register-button");
    private final By result = By.cssSelector(".result");

    public void register(Customer customer) {
        click(registerLink);
        WaitUtils.visible(firstName);
        driver.findElement(male).click();
        driver.findElement(firstName).sendKeys(customer.firstName());
        driver.findElement(lastName).sendKeys(customer.lastName());
        driver.findElement(email).sendKeys(customer.email());
        driver.findElement(password).sendKeys(customer.password());
        driver.findElement(confirmPassword).sendKeys(customer.password());
        click(registerButton);
        WaitUtils.textPresent(result, "Your registration completed");
    }
    public String successMessage() { return text(result); }
    public boolean registeredEmailVisible(String customerEmail) {
        return driver.findElements(By.linkText(customerEmail)).stream().anyMatch(e -> e.isDisplayed());
    }
}
