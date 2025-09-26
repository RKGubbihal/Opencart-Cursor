package com.qafox.ecommerce.tests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class TestIntegrationPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Header
    @FindBy(css = "h1")
    private WebElement pageTitle;

    @FindBy(css = ".container")
    private WebElement mainContainer;

    // Backend Connectivity Section
    @FindBy(css = ".test-section:nth-child(2)")
    private WebElement backendConnectivitySection;

    @FindBy(css = ".test-section:nth-child(2) h2")
    private WebElement backendConnectivityTitle;

    @FindBy(css = "button[onclick='checkBackend()']")
    private WebElement checkBackendButton;

    @FindBy(id = "backendStatus")
    private WebElement backendStatusDiv;

    // Authentication Tests Section
    @FindBy(css = ".test-section:nth-child(3)")
    private WebElement authenticationTestsSection;

    @FindBy(css = ".test-section:nth-child(3) h2")
    private WebElement authenticationTestsTitle;

    @FindBy(css = "button[onclick='testRegistration()']")
    private WebElement testRegistrationButton;

    @FindBy(css = "button[onclick='testLogin()']")
    private WebElement testLoginButton;

    @FindBy(id = "registrationResult")
    private WebElement registrationResultDiv;

    @FindBy(id = "loginResult")
    private WebElement loginResultDiv;

    // Product API Tests Section
    @FindBy(css = ".test-section:nth-child(4)")
    private WebElement productApiTestsSection;

    @FindBy(css = ".test-section:nth-child(4) h2")
    private WebElement productApiTestsTitle;

    @FindBy(css = "button[onclick='testProducts()']")
    private WebElement testProductsButton;

    @FindBy(id = "productsResult")
    private WebElement productsResultDiv;

    // Cart API Tests Section
    @FindBy(css = ".test-section:nth-child(5)")
    private WebElement cartApiTestsSection;

    @FindBy(css = ".test-section:nth-child(5) h2")
    private WebElement cartApiTestsTitle;

    @FindBy(css = "button[onclick='testCart()']")
    private WebElement testCartButton;

    @FindBy(id = "cartResult")
    private WebElement cartResultDiv;

    // Run All Tests Section
    @FindBy(css = ".test-section:nth-child(6)")
    private WebElement runAllTestsSection;

    @FindBy(css = ".test-section:nth-child(6) h2")
    private WebElement runAllTestsTitle;

    @FindBy(css = "button[onclick='runAllTests()']")
    private WebElement runAllTestsButton;

    @FindBy(id = "allTestsResult")
    private WebElement allTestsResultDiv;

    @FindBy(id = "allTestsOutput")
    private WebElement allTestsOutputDiv;

    // Result Elements
    @FindBy(css = ".result")
    private List<WebElement> resultElements;

    @FindBy(css = ".result.success")
    private List<WebElement> successResults;

    @FindBy(css = ".result.error")
    private List<WebElement> errorResults;

    @FindBy(css = ".test-output")
    private WebElement testOutputDiv;

    // Buttons
    @FindBy(css = "button")
    private List<WebElement> allButtons;

    @FindBy(css = ".test-button")
    private List<WebElement> testButtons;

    @FindBy(css = ".run-all")
    private WebElement runAllButton;

    public TestIntegrationPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Test Execution Methods
    public void clickCheckBackend() {
        wait.until(ExpectedConditions.elementToBeClickable(checkBackendButton)).click();
    }

    public void clickTestRegistration() {
        wait.until(ExpectedConditions.elementToBeClickable(testRegistrationButton)).click();
    }

    public void clickTestLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(testLoginButton)).click();
    }

    public void clickTestProducts() {
        wait.until(ExpectedConditions.elementToBeClickable(testProductsButton)).click();
    }

    public void clickTestCart() {
        wait.until(ExpectedConditions.elementToBeClickable(testCartButton)).click();
    }

    public void clickRunAllTests() {
        wait.until(ExpectedConditions.elementToBeClickable(runAllTestsButton)).click();
    }

    // Wait for Test Results
    public void waitForBackendTestResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(backendStatusDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(backendStatusDiv, "❌")
        ));
    }

    public void waitForRegistrationTestResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(registrationResultDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(registrationResultDiv, "❌")
        ));
    }

    public void waitForLoginTestResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(loginResultDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(loginResultDiv, "❌")
        ));
    }

    public void waitForProductsTestResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(productsResultDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(productsResultDiv, "❌")
        ));
    }

    public void waitForCartTestResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(cartResultDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(cartResultDiv, "❌")
        ));
    }

    public void waitForAllTestsResult() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.textToBePresentInElement(allTestsResultDiv, "✅"),
            ExpectedConditions.textToBePresentInElement(allTestsResultDiv, "❌")
        ));
    }

    // Result Verification Methods
    public boolean isBackendTestSuccessful() {
        return backendStatusDiv.getText().contains("✅");
    }

    public boolean isRegistrationTestSuccessful() {
        return registrationResultDiv.getText().contains("✅");
    }

    public boolean isLoginTestSuccessful() {
        return loginResultDiv.getText().contains("✅");
    }

    public boolean isProductsTestSuccessful() {
        return productsResultDiv.getText().contains("✅");
    }

    public boolean isCartTestSuccessful() {
        return cartResultDiv.getText().contains("✅");
    }

    public boolean areAllTestsSuccessful() {
        return allTestsResultDiv.getText().contains("✅");
    }

    // Result Text Methods
    public String getBackendTestResult() {
        return backendStatusDiv.getText();
    }

    public String getRegistrationTestResult() {
        return registrationResultDiv.getText();
    }

    public String getLoginTestResult() {
        return loginResultDiv.getText();
    }

    public String getProductsTestResult() {
        return productsResultDiv.getText();
    }

    public String getCartTestResult() {
        return cartResultDiv.getText();
    }

    public String getAllTestsResult() {
        return allTestsResultDiv.getText();
    }

    public String getAllTestsOutput() {
        return allTestsOutputDiv.getText();
    }

    // Section Verification Methods
    public boolean isBackendConnectivitySectionDisplayed() {
        return backendConnectivitySection.isDisplayed();
    }

    public boolean isAuthenticationTestsSectionDisplayed() {
        return authenticationTestsSection.isDisplayed();
    }

    public boolean isProductApiTestsSectionDisplayed() {
        return productApiTestsSection.isDisplayed();
    }

    public boolean isCartApiTestsSectionDisplayed() {
        return cartApiTestsSection.isDisplayed();
    }

    public boolean isRunAllTestsSectionDisplayed() {
        return runAllTestsSection.isDisplayed();
    }

    // Button Verification Methods
    public boolean isCheckBackendButtonDisplayed() {
        return checkBackendButton.isDisplayed();
    }

    public boolean isTestRegistrationButtonDisplayed() {
        return testRegistrationButton.isDisplayed();
    }

    public boolean isTestLoginButtonDisplayed() {
        return testLoginButton.isDisplayed();
    }

    public boolean isTestProductsButtonDisplayed() {
        return testProductsButton.isDisplayed();
    }

    public boolean isTestCartButtonDisplayed() {
        return testCartButton.isDisplayed();
    }

    public boolean isRunAllTestsButtonDisplayed() {
        return runAllTestsButton.isDisplayed();
    }

    // Title Verification Methods
    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getBackendConnectivityTitle() {
        return backendConnectivityTitle.getText();
    }

    public String getAuthenticationTestsTitle() {
        return authenticationTestsTitle.getText();
    }

    public String getProductApiTestsTitle() {
        return productApiTestsTitle.getText();
    }

    public String getCartApiTestsTitle() {
        return cartApiTestsTitle.getText();
    }

    public String getRunAllTestsTitle() {
        return runAllTestsTitle.getText();
    }

    // Count Methods
    public int getTotalButtonsCount() {
        return allButtons.size();
    }

    public int getTestButtonsCount() {
        return testButtons.size();
    }

    public int getResultElementsCount() {
        return resultElements.size();
    }

    public int getSuccessResultsCount() {
        return successResults.size();
    }

    public int getErrorResultsCount() {
        return errorResults.size();
    }

    // Complete Test Execution
    public void runCompleteTestSuite() {
        clickCheckBackend();
        waitForBackendTestResult();
        
        clickTestRegistration();
        waitForRegistrationTestResult();
        
        clickTestLogin();
        waitForLoginTestResult();
        
        clickTestProducts();
        waitForProductsTestResult();
        
        clickTestCart();
        waitForCartTestResult();
        
        clickRunAllTests();
        waitForAllTestsResult();
    }

    // Individual Test Execution
    public void runBackendConnectivityTest() {
        clickCheckBackend();
        waitForBackendTestResult();
    }

    public void runAuthenticationTests() {
        clickTestRegistration();
        waitForRegistrationTestResult();
        
        clickTestLogin();
        waitForLoginTestResult();
    }

    public void runProductApiTests() {
        clickTestProducts();
        waitForProductsTestResult();
    }

    public void runCartApiTests() {
        clickTestCart();
        waitForCartTestResult();
    }

    // Page Load Verification
    public boolean isPageLoaded() {
        return pageTitle.isDisplayed() && mainContainer.isDisplayed();
    }

    public void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.cssSelector(".container")));
    }

    // Result Status Methods
    public boolean hasAnyErrors() {
        return getErrorResultsCount() > 0;
    }

    public boolean hasAllSuccesses() {
        return getErrorResultsCount() == 0 && getSuccessResultsCount() > 0;
    }

    public String getOverallTestStatus() {
        if (hasAllSuccesses()) {
            return "All tests passed successfully";
        } else if (hasAnyErrors()) {
            return "Some tests failed";
        } else {
            return "Tests not yet executed";
        }
    }
}
