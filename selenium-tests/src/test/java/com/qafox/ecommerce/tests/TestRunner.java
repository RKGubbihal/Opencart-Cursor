package com.qafox.ecommerce.tests;

import com.qafox.ecommerce.tests.utils.TestReportUtil;
import com.qafox.ecommerce.tests.utils.ScreenshotUtil;
import org.testng.ITestResult;
import org.testng.annotations.AfterMethod;
import org.testng.annotations.AfterSuite;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.BeforeSuite;

public class TestRunner extends BaseTest {
    
    @BeforeSuite
    public void setUpSuite() {
        System.out.println("=== Starting E-commerce Selenium Test Suite ===");
        TestReportUtil.initializeReport();
        ScreenshotUtil.cleanupOldScreenshots(7); // Clean up screenshots older than 7 days
    }
    
    @BeforeMethod
    public void setUpTest(org.testng.ITestContext context) {
        String testName = context.getName();
        System.out.println("Starting test: " + testName);
        TestReportUtil.createTest(testName, "E-commerce UI Test");
        TestReportUtil.addCategory("UI Testing");
        TestReportUtil.addAuthor("Selenium Test Framework");
    }
    
    @AfterMethod
    public void tearDownTest(ITestResult result) {
        String testName = result.getName();
        String methodName = result.getMethod().getMethodName();
        
        if (result.getStatus() == ITestResult.SUCCESS) {
            TestReportUtil.logPass("Test '" + methodName + "' passed successfully");
            System.out.println("✅ Test passed: " + methodName);
        } else if (result.getStatus() == ITestResult.FAILURE) {
            TestReportUtil.logFail("Test '" + methodName + "' failed: " + result.getThrowable().getMessage());
            System.out.println("❌ Test failed: " + methodName);
            
            // Take screenshot on failure
            String screenshotPath = ScreenshotUtil.takeScreenshot(driver, methodName, "FAILED");
            if (screenshotPath != null) {
                TestReportUtil.addScreenshot(screenshotPath, "Failure Screenshot");
            }
        } else if (result.getStatus() == ITestResult.SKIP) {
            TestReportUtil.logSkip("Test '" + methodName + "' was skipped");
            System.out.println("⏭️ Test skipped: " + methodName);
        }
        
        System.out.println("Completed test: " + testName);
    }
    
    @AfterSuite
    public void tearDownSuite() {
        TestReportUtil.flushReport();
        System.out.println("=== E-commerce Selenium Test Suite Completed ===");
        System.out.println("Test reports saved in: " + TestReportUtil.getReportDirectory());
        System.out.println("Screenshots saved in: " + ScreenshotUtil.getScreenshotDirectory());
    }
}
