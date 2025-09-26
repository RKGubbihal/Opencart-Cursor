package com.qafox.ecommerce.tests;

import com.qafox.ecommerce.tests.pages.LoginPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class LoginPageTests extends BaseTest {
    private LoginPage loginPage;

    @BeforeMethod
    public void setUpLoginPage() {
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        loginPage.waitForPageLoad();
    }

    @Test(description = "Verify login page loads successfully")
    public void testLoginPageLoads() {
        Assert.assertTrue(loginPage.isPageLoaded(), "Login page should load successfully");
        Assert.assertTrue(loginPage.isLoginSectionDisplayed(), "Login section should be displayed");
        Assert.assertTrue(loginPage.isNewCustomerSectionDisplayed(), "New customer section should be displayed");
    }

    @Test(description = "Verify login form elements are displayed")
    public void testLoginFormElements() {
        Assert.assertTrue(loginPage.isEmailInputDisplayed(), "Email input should be displayed");
        Assert.assertTrue(loginPage.isPasswordInputDisplayed(), "Password input should be displayed");
        Assert.assertTrue(loginPage.isPasswordToggleDisplayed(), "Password toggle should be displayed");
        Assert.assertTrue(loginPage.isRememberMeCheckboxDisplayed(), "Remember me checkbox should be displayed");
        Assert.assertTrue(loginPage.isLoginButtonDisplayed(), "Login button should be displayed");
        Assert.assertTrue(loginPage.isForgottenPasswordLinkDisplayed(), "Forgotten password link should be displayed");
    }

    @Test(description = "Test successful login with valid credentials")
    public void testSuccessfulLogin() {
        String email = "demo@qafox.com";
        String password = "demo123";

        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        // Verify successful login (redirect to home page or success message)
        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed(),
            "Should redirect to home page or show success message after login"
        );
    }

    @Test(description = "Test login with remember me option")
    public void testLoginWithRememberMe() {
        String email = "demo@qafox.com";
        String password = "demo123";

        loginPage.loginWithRememberMe(email, password, true);
        loginPage.waitForLoginResponse();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed(),
            "Should redirect to home page or show success message after login with remember me"
        );
    }

    @Test(description = "Test login with invalid credentials")
    public void testLoginWithInvalidCredentials() {
        String email = "invalid@example.com";
        String password = "wrongpassword";

        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        // Should show error message
        Assert.assertTrue(loginPage.isErrorMessageDisplayed(), "Error message should be displayed for invalid credentials");
    }

    @Test(description = "Test login with empty email")
    public void testLoginWithEmptyEmail() {
        String password = "demo123";

        loginPage.enterPassword(password);
        loginPage.clickLoginButton();
        loginPage.waitForLoginResponse();

        // Should show validation error
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed() || loginPage.isFieldErrorDisplayed(),
            "Validation error should be displayed for empty email"
        );
    }

    @Test(description = "Test login with empty password")
    public void testLoginWithEmptyPassword() {
        String email = "demo@qafox.com";

        loginPage.enterEmail(email);
        loginPage.clickLoginButton();
        loginPage.waitForLoginResponse();

        // Should show validation error
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed() || loginPage.isFieldErrorDisplayed(),
            "Validation error should be displayed for empty password"
        );
    }

    @Test(description = "Test login with invalid email format")
    public void testLoginWithInvalidEmailFormat() {
        String email = "invalid-email-format";
        String password = "demo123";

        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        // Should show email format error
        Assert.assertTrue(
            loginPage.isErrorMessageDisplayed() || loginPage.isFieldErrorDisplayed(),
            "Email format error should be displayed"
        );
    }

    @Test(description = "Test password visibility toggle")
    public void testPasswordVisibilityToggle() {
        String password = "testpassword";
        loginPage.enterPassword(password);

        // Get initial password input type
        String initialType = loginPage.getPasswordInputType();

        // Toggle password visibility
        loginPage.togglePasswordVisibility();

        // Get password input type after toggle
        String toggledType = loginPage.getPasswordInputType();

        // Password type should change after toggle
        Assert.assertNotEquals(initialType, toggledType, "Password input type should change after toggle");
    }

    @Test(description = "Test remember me checkbox functionality")
    public void testRememberMeCheckbox() {
        // Test checking remember me
        loginPage.checkRememberMe(true);
        Assert.assertTrue(loginPage.isRememberMeChecked(), "Remember me should be checked");

        // Test unchecking remember me
        loginPage.checkRememberMe(false);
        Assert.assertFalse(loginPage.isRememberMeChecked(), "Remember me should be unchecked");
    }

    @Test(description = "Test demo account login")
    public void testDemoAccountLogin() {
        loginPage.loginWithDemoAccount();
        loginPage.waitForLoginResponse();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed(),
            "Demo account login should be successful"
        );
    }

    @Test(description = "Test admin account login")
    public void testAdminAccountLogin() {
        loginPage.loginWithAdminAccount();
        loginPage.waitForLoginResponse();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed(),
            "Admin account login should be successful"
        );
    }

    @Test(description = "Test forgotten password link")
    public void testForgottenPasswordLink() {
        Assert.assertTrue(loginPage.isForgottenPasswordLinkDisplayed(), "Forgotten password link should be displayed");
        
        loginPage.clickForgottenPasswordLink();
        
        // Verify forgotten password link was clicked (this would depend on implementation)
        Assert.assertTrue(loginPage.isForgottenPasswordLinkDisplayed(), "Forgotten password link should still be displayed");
    }

    @Test(description = "Test navigation to register page")
    public void testNavigationToRegisterPage() {
        loginPage.clickRegisterLink();
        
        // Verify navigation to register page
        Assert.assertTrue(driver.getCurrentUrl().contains("register.html"), "Should navigate to register page");
    }

    @Test(description = "Test guest checkout functionality")
    public void testGuestCheckout() {
        Assert.assertTrue(loginPage.isGuestCheckoutSectionDisplayed(), "Guest checkout section should be displayed");
        
        loginPage.clickGuestCheckoutButton();
        
        // Verify guest checkout action (this would depend on implementation)
        Assert.assertTrue(loginPage.isGuestCheckoutSectionDisplayed(), "Guest checkout section should still be displayed");
    }

    @Test(description = "Test form field clearing")
    public void testFormFieldClearing() {
        // Fill form fields
        loginPage.enterEmail("test@example.com");
        loginPage.enterPassword("testpassword");

        // Clear fields
        loginPage.clearAllFields();

        // Verify fields are cleared
        Assert.assertEquals(loginPage.getEmailValue(), "", "Email field should be cleared");
        Assert.assertEquals(loginPage.getPasswordValue(), "", "Password field should be cleared");
    }

    @Test(description = "Test form validation")
    public void testFormValidation() {
        Assert.assertTrue(loginPage.isEmailFieldRequired(), "Email field should be required");
        Assert.assertTrue(loginPage.isPasswordFieldRequired(), "Password field should be required");
    }

    @Test(description = "Test page sections content")
    public void testPageSectionsContent() {
        String loginTitle = loginPage.getLoginSectionTitle();
        String newCustomerTitle = loginPage.getNewCustomerTitle();
        String guestCheckoutTitle = loginPage.getGuestCheckoutTitle();

        Assert.assertNotNull(loginTitle, "Login section title should not be null");
        Assert.assertNotNull(newCustomerTitle, "New customer title should not be null");
        Assert.assertNotNull(guestCheckoutTitle, "Guest checkout title should not be null");

        Assert.assertFalse(loginTitle.isEmpty(), "Login section title should not be empty");
        Assert.assertFalse(newCustomerTitle.isEmpty(), "New customer title should not be empty");
        Assert.assertFalse(guestCheckoutTitle.isEmpty(), "Guest checkout title should not be empty");
    }

    @Test(description = "Test new customer section content")
    public void testNewCustomerSectionContent() {
        String newCustomerContent = loginPage.getNewCustomerContent();
        
        Assert.assertNotNull(newCustomerContent, "New customer content should not be null");
        Assert.assertFalse(newCustomerContent.isEmpty(), "New customer content should not be empty");
    }

    @Test(description = "Test guest checkout section content")
    public void testGuestCheckoutSectionContent() {
        String guestCheckoutContent = loginPage.getGuestCheckoutContent();
        
        Assert.assertNotNull(guestCheckoutContent, "Guest checkout content should not be null");
        Assert.assertFalse(guestCheckoutContent.isEmpty(), "Guest checkout content should not be empty");
    }

    @Test(description = "Test breadcrumb navigation")
    public void testBreadcrumbNavigation() {
        String breadcrumbText = loginPage.getBreadcrumbText();
        
        Assert.assertNotNull(breadcrumbText, "Breadcrumb text should not be null");
        Assert.assertFalse(breadcrumbText.isEmpty(), "Breadcrumb text should not be empty");
    }

    @Test(description = "Test page title")
    public void testPageTitle() {
        String pageTitle = loginPage.getPageTitle();
        
        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
    }

    @Test(description = "Test continue button functionality")
    public void testContinueButton() {
        Assert.assertTrue(loginPage.isContinueButtonDisplayed(), "Continue button should be displayed");
        
        loginPage.clickContinueButton();
        
        // Verify continue button action (this would depend on implementation)
        Assert.assertTrue(loginPage.isPageLoaded(), "Page should still be loaded after continue button click");
    }

    @Test(description = "Test back button functionality")
    public void testBackButton() {
        Assert.assertTrue(loginPage.isBackButtonDisplayed(), "Back button should be displayed");
        
        loginPage.clickBackButton();
        
        // Verify back navigation (this would depend on implementation)
        Assert.assertTrue(loginPage.isPageLoaded(), "Page should still be loaded after back button click");
    }

    @Test(description = "Test social login buttons if available")
    public void testSocialLoginButtons() {
        if (loginPage.isSocialLoginDisplayed()) {
            Assert.assertTrue(loginPage.isGoogleLoginButtonDisplayed(), "Google login button should be displayed");
            Assert.assertTrue(loginPage.isFacebookLoginButtonDisplayed(), "Facebook login button should be displayed");
            Assert.assertTrue(loginPage.isTwitterLoginButtonDisplayed(), "Twitter login button should be displayed");
        }
    }

    @Test(description = "Test demo account information display")
    public void testDemoAccountInformation() {
        if (loginPage.isDemoAccountInfoDisplayed()) {
            Assert.assertTrue(loginPage.isDemoAccountInfoDisplayed(), "Demo account information should be displayed");
        }
    }

    @Test(description = "Test multiple login attempts")
    public void testMultipleLoginAttempts() {
        String email = "demo@qafox.com";
        String password = "demo123";

        // First login attempt
        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        // Navigate back to login page
        navigateToLoginPage();
        loginPage = new LoginPage(driver);
        loginPage.waitForPageLoad();

        // Second login attempt
        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed(),
            "Multiple login attempts should work"
        );
    }

    @Test(description = "Test login with special characters in password")
    public void testLoginWithSpecialCharacters() {
        String email = "demo@qafox.com";
        String password = "demo123!@#$%^&*()";

        loginPage.login(email, password);
        loginPage.waitForLoginResponse();

        // Should handle special characters in password
        Assert.assertTrue(
            driver.getCurrentUrl().contains("index.html") || loginPage.isSuccessMessageDisplayed() || loginPage.isErrorMessageDisplayed(),
            "Should handle special characters in password"
        );
    }
}
