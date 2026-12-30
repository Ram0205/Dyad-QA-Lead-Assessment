package com.dyad.qa.pages;

import com.dyad.qa.driver.DriverFactory;
import com.dyad.qa.utils.WaitUtils;
import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;

public abstract class BasePage {
    protected final WebDriver driver = DriverFactory.getDriver();
    protected void click(By locator) { WaitUtils.click(locator); }
    protected String text(By locator) { return WaitUtils.visible(locator).getText().trim(); }
    protected void openPath(String path) { driver.get(com.dyad.qa.config.Config.baseUrl() + path); }
}
