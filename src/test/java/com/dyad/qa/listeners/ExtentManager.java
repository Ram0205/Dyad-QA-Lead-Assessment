package com.dyad.qa.listeners;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import java.nio.file.Files;
import java.nio.file.Path;

public final class ExtentManager {
    private static ExtentReports extent;
    private ExtentManager() {}
    public static synchronized ExtentReports getInstance() {
        if (extent == null) {
            try { Files.createDirectories(Path.of("reports")); }
            catch (Exception e) { throw new RuntimeException("Cannot create reports directory", e); }
            ExtentSparkReporter spark = new ExtentSparkReporter("reports/extent-report.html");
            spark.config().setDocumentTitle("Dyad QA Automation Results");
            spark.config().setReportName("Scenario 5 - Wishlist to Cart Validation");
            extent = new ExtentReports();
            extent.attachReporter(spark);
            extent.setSystemInfo("Framework", "Java + Selenium + TestNG + POM");
            extent.setSystemInfo("Application", "Tricentis Demo Web Shop");
        }
        return extent;
    }
}
