package com.qafox.ecommerce.tests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;

public class LoginPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Header
    @FindBy(css = ".page-title")
    private WebElement pageTitle;

    @FindBy(css = ".breadcrumb")
    private WebElement breadcrumb;

    // Login Form Section
    @FindBy(css = ".login-section")
    private WebElement loginSection;

    @FindBy(css = ".login-section h2")
    private WebElement loginSectionTitle;

    @FindBy(css = ".login-form")
    private WebElement loginForm;

    // Login Form Fields
    @FindBy(id = "input-email")
    private WebElement emailInput;

    @FindBy(id = "input-password")
    private WebElement passwordInput;

    @FindBy(css = ".password-input-container")
    private WebElement passwordContainer;

    @FindBy(css = ".password-toggle")
    private WebElement passwordToggle;

    // Form Options
    @FindBy(css = ".form-options")
    private WebElement formOptions;

    @FindBy(css = ".remember-me")
    private WebElement rememberMeCheckbox;

    @FindBy(linkText = "Forgotten Password")
    private WebElement forgottenPasswordLink;

    // Login Button
    @FindBy(css = ".btn-login")
    private WebElement loginButton;

    // New Customer Section
    @FindBy(css = ".new-customer-section")
    private WebElement newCustomerSection;

    @FindBy(css = ".new-customer-section h2")
    private WebElement newCustomerTitle;

    @FindBy(css = ".new-customer-content")
    private WebElement newCustomerContent;

    @FindBy(linkText = "register")
    private WebElement registerLink;

    // Guest Checkout Section
    @FindBy(css = ".guest-checkout-section")
    private WebElement guestCheckoutSection;

    @FindBy(css = ".guest-checkout-section h2")
    private WebElement guestCheckoutTitle;

    @FindBy(css = ".guest-checkout-content")
    private WebElement guestCheckoutContent;

    @FindBy(css = ".btn-guest-checkout")
    private WebElement guestCheckoutButton;

    // Messages
    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".alert")
    private WebElement alertMessage;

    @FindBy(css = ".field-error")
    private WebElement fieldError;

    // Demo Account Information
    @FindBy(css = ".demo-account-info")
    private WebElement demoAccountInfo;

    @FindBy(css = ".demo-credentials")
    private WebElement demoCredentials;

    // Social Login (if available)
    @FindBy(css = ".social-login")
    private WebElement socialLoginSection;

    @FindBy(css = ".social-login .btn-google")
    private WebElement googleLoginButton;

    @FindBy(css = ".social-login .btn-facebook")
    private WebElement facebookLoginButton;

    @FindBy(css = ".social-login .btn-twitter")
    private WebElement twitterLoginButton;

    // Back to Home
    @FindBy(linkText = "Continue")
    private WebElement continueButton;

    @FindBy(linkText = "Back")
    private WebElement backButton;

    public LoginPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Login Form Methods
    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).clear();
        emailInput.sendKeys(email);
    }

    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).clear();
        passwordInput.sendKeys(password);
    }

    public void togglePasswordVisibility() {
        wait.until(ExpectedConditions.elementToBeClickable(passwordToggle)).click();
    }

    public void checkRememberMe(boolean remember) {
        if (remember && !rememberMeCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(rememberMeCheckbox)).click();
        } else if (!remember && rememberMeCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(rememberMeCheckbox)).click();
        }
    }

    public void clickLoginButton() {
        wait.until(ExpectedConditions.elementToBeClickable(loginButton)).click();
    }

    public void clickForgottenPasswordLink() {
        wait.until(ExpectedConditions.elementToBeClickable(forgottenPasswordLink)).click();
    }

    // Complete Login Process
    public void login(String email, String password) {
        enterEmail(email);
        enterPassword(password);
        clickLoginButton();
    }

    public void loginWithRememberMe(String email, String password, boolean rememberMe) {
        enterEmail(email);
        enterPassword(password);
        checkRememberMe(rememberMe);
        clickLoginButton();
    }

    // Navigation Methods
    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    public void clickGuestCheckoutButton() {
        wait.until(ExpectedConditions.elementToBeClickable(guestCheckoutButton)).click();
    }

    public void clickContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void clickBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }

    // Social Login Methods
    public void clickGoogleLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(googleLoginButton)).click();
    }

    public void clickFacebookLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(facebookLoginButton)).click();
    }

    public void clickTwitterLogin() {
        wait.until(ExpectedConditions.elementToBeClickable(twitterLoginButton)).click();
    }

    // Demo Account Methods
    public void loginWithDemoAccount() {
        login("demo@qafox.com", "demo123");
    }

    public void loginWithAdminAccount() {
        login("admin@qafox.com", "admin123");
    }

    // Verification Methods
    public boolean isPageLoaded() {
        return pageTitle.isDisplayed() && loginSection.isDisplayed();
    }

    public boolean isLoginSectionDisplayed() {
        return loginSection.isDisplayed();
    }

    public boolean isNewCustomerSectionDisplayed() {
        return newCustomerSection.isDisplayed();
    }

    public boolean isGuestCheckoutSectionDisplayed() {
        return guestCheckoutSection.isDisplayed();
    }

    public boolean isSocialLoginDisplayed() {
        try {
            return socialLoginSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isDemoAccountInfoDisplayed() {
        try {
            return demoAccountInfo.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    // Form Field Verification
    public boolean isEmailInputDisplayed() {
        return emailInput.isDisplayed();
    }

    public boolean isPasswordInputDisplayed() {
        return passwordInput.isDisplayed();
    }

    public boolean isPasswordToggleDisplayed() {
        return passwordToggle.isDisplayed();
    }

    public boolean isRememberMeCheckboxDisplayed() {
        return rememberMeCheckbox.isDisplayed();
    }

    public boolean isLoginButtonDisplayed() {
        return loginButton.isDisplayed();
    }

    public boolean isForgottenPasswordLinkDisplayed() {
        return forgottenPasswordLink.isDisplayed();
    }

    // Input Field Values
    public String getEmailValue() {
        return emailInput.getAttribute("value");
    }

    public String getPasswordValue() {
        return passwordInput.getAttribute("value");
    }

    public boolean isRememberMeChecked() {
        return rememberMeCheckbox.isSelected();
    }

    public String getPasswordInputType() {
        return passwordInput.getAttribute("type");
    }

    // Message Verification Methods
    public boolean isErrorMessageDisplayed() {
        try {
            return errorMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSuccessMessageDisplayed() {
        try {
            return successMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isAlertMessageDisplayed() {
        try {
            return alertMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFieldErrorDisplayed() {
        try {
            return fieldError.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }

    public String getAlertMessage() {
        return wait.until(ExpectedConditions.visibilityOf(alertMessage)).getText();
    }

    public String getFieldError() {
        return wait.until(ExpectedConditions.visibilityOf(fieldError)).getText();
    }

    // Page Content Verification
    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getLoginSectionTitle() {
        return loginSectionTitle.getText();
    }

    public String getNewCustomerTitle() {
        return newCustomerTitle.getText();
    }

    public String getGuestCheckoutTitle() {
        return guestCheckoutTitle.getText();
    }

    public String getNewCustomerContent() {
        return newCustomerContent.getText();
    }

    public String getGuestCheckoutContent() {
        return guestCheckoutContent.getText();
    }

    public String getBreadcrumbText() {
        return breadcrumb.getText();
    }

    // Form Validation Methods
    public boolean isEmailFieldRequired() {
        return emailInput.getAttribute("required") != null;
    }

    public boolean isPasswordFieldRequired() {
        return passwordInput.getAttribute("required") != null;
    }

    public boolean isEmailFieldValid() {
        return emailInput.getAttribute("validity").equals("true");
    }

    public boolean isPasswordFieldValid() {
        return passwordInput.getAttribute("validity").equals("true");
    }

    // Wait Methods
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.cssSelector(".login-page")));
    }

    public void waitForLoginForm() {
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.cssSelector(".login-form")));
    }

    public void waitForLoginResponse() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOf(successMessage),
            ExpectedConditions.visibilityOf(errorMessage),
            ExpectedConditions.urlContains("index.html")
        ));
    }

    // Clear Form Methods
    public void clearEmailField() {
        emailInput.clear();
    }

    public void clearPasswordField() {
        passwordInput.clear();
    }

    public void clearAllFields() {
        clearEmailField();
        clearPasswordField();
    }

    public boolean isContinueButtonDisplayed() {
        return continueButton.isDisplayed();
    }

    public boolean isBackButtonDisplayed() {
        return backButton.isDisplayed();
    }

    public boolean isGoogleLoginButtonDisplayed() {
        try {
            return googleLoginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isFacebookLoginButtonDisplayed() {
        try {
            return facebookLoginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isTwitterLoginButtonDisplayed() {
        try {
            return twitterLoginButton.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
}
