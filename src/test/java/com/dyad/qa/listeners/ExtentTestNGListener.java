package com.dyad.qa.listeners;

import com.aventstack.extentreports.ExtentTest;
import org.testng.*;
import org.testng.xml.XmlSuite;

import java.util.List;

public class ExtentTestNGListener implements ITestListener, ISuiteListener {
    private static final ThreadLocal<ExtentTest> TEST = new ThreadLocal<>();
    public static ExtentTest currentTest() { return TEST.get(); }

    @Override public void onStart(ISuite suite) { ExtentManager.getInstance(); }
    @Override public void onFinish(ISuite suite) { ExtentManager.getInstance().flush(); }
    @Override public void onTestStart(ITestResult result) {
        TEST.set(ExtentManager.getInstance().createTest(result.getMethod().getMethodName()));
        TEST.get().assignCategory(result.getTestClass().getName());
    }
    @Override public void onTestSuccess(ITestResult result) { TEST.get().pass("Test passed"); TEST.remove(); }
    @Override public void onTestFailure(ITestResult result) {
        TEST.get().fail(result.getThrowable());
        TEST.remove();
    }
    @Override public void onTestSkipped(ITestResult result) { TEST.get().skip(result.getThrowable()); TEST.remove(); }
}
