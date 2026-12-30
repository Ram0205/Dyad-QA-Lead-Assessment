package com.dyad.qa.tests;

import com.dyad.qa.driver.DriverFactory;
import com.dyad.qa.pages.SearchPage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.openqa.selenium.OutputType;
import org.openqa.selenium.TakesScreenshot;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

import java.io.File;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.StandardCopyOption;

public class BaseTest {

    SearchPage searchPage;

    @BeforeSuite
    public void setUp() {
        DriverFactory.createDriver();
        DriverFactory.getDriver().get(com.dyad.qa.config.Config.baseUrl());

    }

    @AfterMethod(alwaysRun = true)
    public void tearDown(ITestResult result) {
        try {
            if (!result.isSuccess() && DriverFactory.getDriver() instanceof TakesScreenshot screenshotDriver) {
                Files.createDirectories(Path.of("reports/screenshots"));
                File source = screenshotDriver.getScreenshotAs(OutputType.FILE);
                String fileName = result.getMethod().getMethodName() + "-" + System.currentTimeMillis() + ".png";
                Files.copy(source.toPath(), Path.of("reports/screenshots", fileName), StandardCopyOption.REPLACE_EXISTING);

            }
        } catch (Exception e) {

        } finally {
            DriverFactory.quitDriver();

        }
    }
}
