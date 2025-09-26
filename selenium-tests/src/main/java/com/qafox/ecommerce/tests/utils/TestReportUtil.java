package com.qafox.ecommerce.tests.utils;

import com.aventstack.extentreports.ExtentReports;
import com.aventstack.extentreports.ExtentTest;
import com.aventstack.extentreports.Status;
import com.aventstack.extentreports.reporter.ExtentSparkReporter;
import com.aventstack.extentreports.reporter.configuration.Theme;

import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class TestReportUtil {
    
    private static ExtentReports extent;
    private static ExtentTest test;
    private static final String REPORT_DIR = "test-reports";
    private static final DateTimeFormatter TIMESTAMP_FORMAT = DateTimeFormatter.ofPattern("yyyy-MM-dd_HH-mm-ss");
    
    /**
     * Initialize ExtentReports
     */
    public static void initializeReport() {
        if (extent == null) {
            String timestamp = LocalDateTime.now().format(TIMESTAMP_FORMAT);
            String reportPath = REPORT_DIR + "/E-commerce_Test_Report_" + timestamp + ".html";
            
            ExtentSparkReporter sparkReporter = new ExtentSparkReporter(reportPath);
            sparkReporter.config().setTheme(Theme.STANDARD);
            sparkReporter.config().setDocumentTitle("E-commerce Selenium Test Report");
            sparkReporter.config().setReportName("Qafox.com E-commerce Test Results");
            sparkReporter.config().setTimeStampFormat("yyyy-MM-dd HH:mm:ss");
            
            extent = new ExtentReports();
            extent.attachReporter(sparkReporter);
            
            // Add system information
            extent.setSystemInfo("OS", System.getProperty("os.name"));
            extent.setSystemInfo("Java Version", System.getProperty("java.version"));
            extent.setSystemInfo("User", System.getProperty("user.name"));
            extent.setSystemInfo("Browser", "Chrome/Firefox/Edge/Safari");
            extent.setSystemInfo("Application", "Qafox.com E-commerce");
            extent.setSystemInfo("Environment", "Local Development");
            
            System.out.println("Test report initialized: " + reportPath);
        }
    }
    
    /**
     * Create a new test
     * @param testName Name of the test
     * @param testDescription Description of the test
     * @return ExtentTest instance
     */
    public static ExtentTest createTest(String testName, String testDescription) {
        if (extent == null) {
            initializeReport();
        }
        test = extent.createTest(testName, testDescription);
        return test;
    }
    
    /**
     * Log a message to the current test
     * @param status Status of the log
     * @param message Log message
     */
    public static void log(Status status, String message) {
        if (test != null) {
            test.log(status, message);
        }
    }
    
    /**
     * Log an info message
     * @param message Info message
     */
    public static void logInfo(String message) {
        log(Status.INFO, message);
    }
    
    /**
     * Log a pass message
     * @param message Pass message
     */
    public static void logPass(String message) {
        log(Status.PASS, message);
    }
    
    /**
     * Log a fail message
     * @param message Fail message
     */
    public static void logFail(String message) {
        log(Status.FAIL, message);
    }
    
    /**
     * Log a skip message
     * @param message Skip message
     */
    public static void logSkip(String message) {
        log(Status.SKIP, message);
    }
    
    /**
     * Log a warning message
     * @param message Warning message
     */
    public static void logWarning(String message) {
        log(Status.WARNING, message);
    }
    
    /**
     * Add screenshot to the current test
     * @param screenshotPath Path to the screenshot
     * @param title Title for the screenshot
     */
    public static void addScreenshot(String screenshotPath, String title) {
        if (test != null && screenshotPath != null) {
            test.addScreenCaptureFromPath(screenshotPath, title);
        }
    }
    
    /**
     * Add screenshot to the current test with default title
     * @param screenshotPath Path to the screenshot
     */
    public static void addScreenshot(String screenshotPath) {
        addScreenshot(screenshotPath, "Screenshot");
    }
    
    /**
     * Flush the report
     */
    public static void flushReport() {
        if (extent != null) {
            extent.flush();
            System.out.println("Test report flushed successfully");
        }
    }
    
    /**
     * Get the current test instance
     * @return Current ExtentTest instance
     */
    public static ExtentTest getCurrentTest() {
        return test;
    }
    
    /**
     * Set the current test instance
     * @param currentTest ExtentTest instance to set as current
     */
    public static void setCurrentTest(ExtentTest currentTest) {
        test = currentTest;
    }
    
    /**
     * Get the ExtentReports instance
     * @return ExtentReports instance
     */
    public static ExtentReports getExtentReports() {
        return extent;
    }
    
    /**
     * Create a test suite
     * @param suiteName Name of the test suite
     * @param suiteDescription Description of the test suite
     * @return ExtentTest instance for the suite
     */
    public static ExtentTest createTestSuite(String suiteName, String suiteDescription) {
        if (extent == null) {
            initializeReport();
        }
        return extent.createTest(suiteName, suiteDescription);
    }
    
    /**
     * Add test category
     * @param category Category name
     */
    public static void addCategory(String category) {
        if (test != null) {
            test.assignCategory(category);
        }
    }
    
    /**
     * Add test author
     * @param author Author name
     */
    public static void addAuthor(String author) {
        if (test != null) {
            test.assignAuthor(author);
        }
    }
    
    /**
     * Add test device
     * @param device Device name
     */
    public static void addDevice(String device) {
        if (test != null) {
            test.assignDevice(device);
        }
    }
    
    /**
     * Get the report directory path
     * @return Path to the report directory
     */
    public static String getReportDirectory() {
        return REPORT_DIR;
    }
}
