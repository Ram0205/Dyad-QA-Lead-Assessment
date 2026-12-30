package com.dyad.qa.utils;

import com.dyad.qa.config.Config;
import com.dyad.qa.driver.DriverFactory;
import org.openqa.selenium.*;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;
import java.time.Duration;

public final class WaitUtils {
    private WaitUtils() {}
    private static WebDriverWait waitFor() {
        return new WebDriverWait(DriverFactory.getDriver(), Duration.ofSeconds(Config.timeoutSeconds()));
    }
    public static WebElement visible(By locator) {
        return waitFor().until(ExpectedConditions.visibilityOfElementLocated(locator));
    }
    public static WebElement clickable(By locator) {
        return waitFor().until(ExpectedConditions.elementToBeClickable(locator));
    }
    public static void click(By locator) {
        clickable(locator).click();
    }
    public static void textPresent(By locator, String text) {
        waitFor().until(ExpectedConditions.textToBePresentInElementLocated(locator, text));
    }
    public static void urlContains(String value) {
        waitFor().until(ExpectedConditions.urlContains(value));
    }
}
