package com.dyad.qa.pages;

import org.openqa.selenium.By;

public class HeaderPage extends BasePage {
    private final By logoutLink = By.linkText("Log out");
    private final By loginLink = By.linkText("Log in");
    public void logout() { click(logoutLink); }
    public boolean isLoggedOut() {
        return driver.findElements(loginLink).stream().anyMatch(e -> e.isDisplayed())
                && driver.findElements(logoutLink).stream().noneMatch(e -> e.isDisplayed());
    }
}
