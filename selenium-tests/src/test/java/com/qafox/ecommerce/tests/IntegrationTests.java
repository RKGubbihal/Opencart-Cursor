package com.qafox.ecommerce.tests;

import com.qafox.ecommerce.tests.pages.TestIntegrationPage;
import com.qafox.ecommerce.tests.pages.HomePage;
import com.qafox.ecommerce.tests.pages.LoginPage;
import com.qafox.ecommerce.tests.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class IntegrationTests extends BaseTest {
    private TestIntegrationPage testPage;
    private HomePage homePage;
    private LoginPage loginPage;
    private RegisterPage registerPage;

    @BeforeMethod
    public void setUpIntegrationTests() {
        navigateToTestPage();
        testPage = new TestIntegrationPage(driver);
        testPage.waitForPageLoad();
    }

    @Test(description = "Test complete integration test suite")
    public void testCompleteIntegrationSuite() {
        // Run the complete test suite
        testPage.runCompleteTestSuite();

        // Verify all tests passed
        Assert.assertTrue(testPage.areAllTestsSuccessful(), "All integration tests should pass");
        Assert.assertFalse(testPage.hasAnyErrors(), "No integration tests should fail");
    }

    @Test(description = "Test backend connectivity")
    public void testBackendConnectivity() {
        testPage.runBackendConnectivityTest();
        
        Assert.assertTrue(testPage.isBackendTestSuccessful(), "Backend connectivity test should pass");
        String result = testPage.getBackendTestResult();
        Assert.assertTrue(result.contains("✅"), "Backend status should show success");
    }

    @Test(description = "Test authentication endpoints")
    public void testAuthenticationEndpoints() {
        testPage.runAuthenticationTests();
        
        Assert.assertTrue(testPage.isRegistrationTestSuccessful(), "Registration test should pass");
        Assert.assertTrue(testPage.isLoginTestSuccessful(), "Login test should pass");
    }

    @Test(description = "Test product API endpoints")
    public void testProductApiEndpoints() {
        testPage.runProductApiTests();
        
        Assert.assertTrue(testPage.isProductsTestSuccessful(), "Products API test should pass");
        String result = testPage.getProductsTestResult();
        Assert.assertTrue(result.contains("✅"), "Products test result should show success");
    }

    @Test(description = "Test cart API endpoints")
    public void testCartApiEndpoints() {
        testPage.runCartApiTests();
        
        Assert.assertTrue(testPage.isCartTestSuccessful(), "Cart API test should pass");
        String result = testPage.getCartTestResult();
        Assert.assertTrue(result.contains("✅"), "Cart test result should show success");
    }

    @Test(description = "Test individual backend connectivity")
    public void testIndividualBackendConnectivity() {
        testPage.clickCheckBackend();
        testPage.waitForBackendTestResult();
        
        Assert.assertTrue(testPage.isBackendTestSuccessful(), "Individual backend test should pass");
    }

    @Test(description = "Test individual registration")
    public void testIndividualRegistration() {
        testPage.clickTestRegistration();
        testPage.waitForRegistrationTestResult();
        
        Assert.assertTrue(testPage.isRegistrationTestSuccessful(), "Individual registration test should pass");
    }

    @Test(description = "Test individual login")
    public void testIndividualLogin() {
        testPage.clickTestLogin();
        testPage.waitForLoginTestResult();
        
        Assert.assertTrue(testPage.isLoginTestSuccessful(), "Individual login test should pass");
    }

    @Test(description = "Test individual products")
    public void testIndividualProducts() {
        testPage.clickTestProducts();
        testPage.waitForProductsTestResult();
        
        Assert.assertTrue(testPage.isProductsTestSuccessful(), "Individual products test should pass");
    }

    @Test(description = "Test individual cart")
    public void testIndividualCart() {
        testPage.clickTestCart();
        testPage.waitForCartTestResult();
        
        Assert.assertTrue(testPage.isCartTestSuccessful(), "Individual cart test should pass");
    }

    @Test(description = "Test run all tests button")
    public void testRunAllTestsButton() {
        testPage.clickRunAllTests();
        testPage.waitForAllTestsResult();
        
        Assert.assertTrue(testPage.areAllTestsSuccessful(), "Run all tests should pass");
    }

    @Test(description = "Test integration page elements")
    public void testIntegrationPageElements() {
        Assert.assertTrue(testPage.isPageLoaded(), "Integration test page should load");
        Assert.assertTrue(testPage.isBackendConnectivitySectionDisplayed(), "Backend connectivity section should be displayed");
        Assert.assertTrue(testPage.isAuthenticationTestsSectionDisplayed(), "Authentication tests section should be displayed");
        Assert.assertTrue(testPage.isProductApiTestsSectionDisplayed(), "Product API tests section should be displayed");
        Assert.assertTrue(testPage.isCartApiTestsSectionDisplayed(), "Cart API tests section should be displayed");
        Assert.assertTrue(testPage.isRunAllTestsSectionDisplayed(), "Run all tests section should be displayed");
    }

    @Test(description = "Test integration page buttons")
    public void testIntegrationPageButtons() {
        Assert.assertTrue(testPage.isCheckBackendButtonDisplayed(), "Check backend button should be displayed");
        Assert.assertTrue(testPage.isTestRegistrationButtonDisplayed(), "Test registration button should be displayed");
        Assert.assertTrue(testPage.isTestLoginButtonDisplayed(), "Test login button should be displayed");
        Assert.assertTrue(testPage.isTestProductsButtonDisplayed(), "Test products button should be displayed");
        Assert.assertTrue(testPage.isTestCartButtonDisplayed(), "Test cart button should be displayed");
        Assert.assertTrue(testPage.isRunAllTestsButtonDisplayed(), "Run all tests button should be displayed");
    }

    @Test(description = "Test integration page titles")
    public void testIntegrationPageTitles() {
        String pageTitle = testPage.getPageTitle();
        String backendTitle = testPage.getBackendConnectivityTitle();
        String authTitle = testPage.getAuthenticationTestsTitle();
        String productsTitle = testPage.getProductApiTestsTitle();
        String cartTitle = testPage.getCartApiTestsTitle();
        String runAllTitle = testPage.getRunAllTestsTitle();

        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertNotNull(backendTitle, "Backend connectivity title should not be null");
        Assert.assertNotNull(authTitle, "Authentication tests title should not be null");
        Assert.assertNotNull(productsTitle, "Product API tests title should not be null");
        Assert.assertNotNull(cartTitle, "Cart API tests title should not be null");
        Assert.assertNotNull(runAllTitle, "Run all tests title should not be null");
    }

    @Test(description = "Test end-to-end user flow")
    public void testEndToEndUserFlow() {
        // Navigate to home page
        navigateToHomePage();
        homePage = new HomePage(driver);
        homePage.waitForPageLoad();
        
        Assert.assertTrue(homePage.isPageLoaded(), "Home page should load");

        // Navigate to register page
        homePage.clickRegisterLink();
        registerPage = new RegisterPage(driver);
        registerPage.waitForPageLoad();
        
        Assert.assertTrue(registerPage.isPageLoaded(), "Register page should load");

        // Navigate to login page
        registerPage.clickLoginPageLink();
        loginPage = new LoginPage(driver);
        loginPage.waitForPageLoad();
        
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should load");

        // Test login
        loginPage.loginWithDemoAccount();
        loginPage.waitForLoginResponse();
        
        // Should redirect to home page after successful login
        Assert.assertTrue(driver.getCurrentUrl().contains("index.html"), "Should redirect to home page after login");
    }

    @Test(description = "Test API integration with frontend")
    public void testApiIntegrationWithFrontend() {
        // Navigate to home page
        navigateToHomePage();
        homePage = new HomePage(driver);
        homePage.waitForPageLoad();

        // Login first
        homePage.clickLoginLink();
        loginPage = new LoginPage(driver);
        loginPage.waitForPageLoad();
        loginPage.loginWithDemoAccount();
        loginPage.waitForLoginResponse();

        // Navigate back to home page
        navigateToHomePage();
        homePage = new HomePage(driver);
        homePage.waitForPageLoad();

        // Test product loading from API
        Assert.assertTrue(homePage.getProductCount() > 0, "Products should be loaded from API");

        // Test add to cart functionality
        int initialCartCount = Integer.parseInt(homePage.getCartCount());
        homePage.clickAddToCart(0);
        
        // Wait for cart update
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        int newCartCount = Integer.parseInt(homePage.getCartCount());
        Assert.assertTrue(newCartCount > initialCartCount, "Cart should be updated via API");
    }

    @Test(description = "Test error handling in integration")
    public void testErrorHandlingInIntegration() {
        // Test with invalid backend URL (if configurable)
        // This would test error handling when backend is not available
        
        // For now, test that error messages are displayed properly
        testPage.runBackendConnectivityTest();
        
        // Should either pass (if backend is running) or show appropriate error
        String result = testPage.getBackendTestResult();
        Assert.assertTrue(result.contains("✅") || result.contains("❌"), "Backend test should show clear result");
    }

    @Test(description = "Test multiple test executions")
    public void testMultipleTestExecutions() {
        // Run tests multiple times to ensure stability
        for (int i = 0; i < 3; i++) {
            testPage.runBackendConnectivityTest();
            Assert.assertTrue(testPage.isBackendTestSuccessful(), "Backend test should pass on iteration " + (i + 1));
            
            // Small delay between iterations
            try {
                Thread.sleep(1000);
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
        }
    }

    @Test(description = "Test test output display")
    public void testTestOutputDisplay() {
        testPage.clickRunAllTests();
        testPage.waitForAllTestsResult();
        
        String output = testPage.getAllTestsOutput();
        Assert.assertNotNull(output, "Test output should not be null");
        Assert.assertFalse(output.isEmpty(), "Test output should not be empty");
    }

    @Test(description = "Test result status tracking")
    public void testResultStatusTracking() {
        // Initially no results
        Assert.assertEquals(testPage.getResultElementsCount(), 0, "Initially no result elements should be present");
        
        // Run a test
        testPage.runBackendConnectivityTest();
        
        // Should have results now
        Assert.assertTrue(testPage.getResultElementsCount() > 0, "Result elements should be present after running test");
    }

    @Test(description = "Test overall test status")
    public void testOverallTestStatus() {
        String status = testPage.getOverallTestStatus();
        Assert.assertNotNull(status, "Overall test status should not be null");
        Assert.assertFalse(status.isEmpty(), "Overall test status should not be empty");
    }
}
