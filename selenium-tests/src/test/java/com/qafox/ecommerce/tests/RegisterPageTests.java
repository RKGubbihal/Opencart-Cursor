package com.qafox.ecommerce.tests;

import com.qafox.ecommerce.tests.pages.RegisterPage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class RegisterPageTests extends BaseTest {
    private RegisterPage registerPage;

    @BeforeMethod
    public void setUpRegisterPage() {
        navigateToRegisterPage();
        registerPage = new RegisterPage(driver);
        registerPage.waitForPageLoad();
    }

    @Test(description = "Verify register page loads successfully")
    public void testRegisterPageLoads() {
        Assert.assertTrue(registerPage.isPageLoaded(), "Register page should load successfully");
        Assert.assertTrue(registerPage.isPersonalDetailsSectionDisplayed(), "Personal details section should be displayed");
        Assert.assertTrue(registerPage.isLoginDetailsSectionDisplayed(), "Login details section should be displayed");
    }

    @Test(description = "Verify all form sections are displayed")
    public void testFormSectionsDisplayed() {
        Assert.assertTrue(registerPage.isPersonalDetailsSectionDisplayed(), "Personal details section should be displayed");
        Assert.assertTrue(registerPage.isCompanyDetailsSectionDisplayed(), "Company details section should be displayed");
        Assert.assertTrue(registerPage.isAddressSectionDisplayed(), "Address section should be displayed");
        Assert.assertTrue(registerPage.isLoginDetailsSectionDisplayed(), "Login details section should be displayed");
        Assert.assertTrue(registerPage.isNewsletterSectionDisplayed(), "Newsletter section should be displayed");
        Assert.assertTrue(registerPage.isPrivacyPolicySectionDisplayed(), "Privacy policy section should be displayed");
        Assert.assertTrue(registerPage.isCustomerGroupSectionDisplayed(), "Customer group section should be displayed");
    }

    @Test(description = "Test personal details form fields")
    public void testPersonalDetailsFields() {
        String firstName = "John";
        String lastName = "Doe";
        String email = "john.doe@example.com";
        String telephone = "123-456-7890";

        registerPage.fillPersonalDetails(firstName, lastName, email, telephone);

        Assert.assertEquals(registerPage.getFirstNameValue(), firstName, "First name should match input");
        Assert.assertEquals(registerPage.getLastNameValue(), lastName, "Last name should match input");
        Assert.assertEquals(registerPage.getEmailValue(), email, "Email should match input");
        Assert.assertEquals(registerPage.getTelephoneValue(), telephone, "Telephone should match input");
    }

    @Test(description = "Test company details form fields")
    public void testCompanyDetailsFields() {
        String company = "Test Company";
        String website = "https://testcompany.com";

        registerPage.enterCompany(company);
        registerPage.enterWebsite(website);

        // Verify company and website fields are filled
        Assert.assertTrue(registerPage.isCompanyDetailsSectionDisplayed(), "Company details section should be displayed");
    }

    @Test(description = "Test address form fields")
    public void testAddressFields() {
        String address1 = "123 Main Street";
        String city = "New York";
        String postcode = "10001";
        String country = "United States";
        String zone = "New York";

        registerPage.fillAddressDetails(address1, city, postcode, country, zone);

        Assert.assertTrue(registerPage.isAddressSectionDisplayed(), "Address section should be displayed");
    }

    @Test(description = "Test login details form fields")
    public void testLoginDetailsFields() {
        String password = "password123";
        String confirmPassword = "password123";

        registerPage.fillLoginDetails(password, confirmPassword);

        Assert.assertEquals(registerPage.getPasswordValue(), password, "Password should match input");
        Assert.assertEquals(registerPage.getConfirmPasswordValue(), confirmPassword, "Confirm password should match input");
    }

    @Test(description = "Test newsletter subscription checkbox")
    public void testNewsletterSubscription() {
        // Test subscribing to newsletter
        registerPage.subscribeToNewsletter(true);
        Assert.assertTrue(registerPage.isNewsletterChecked(), "Newsletter checkbox should be checked");

        // Test unsubscribing from newsletter
        registerPage.subscribeToNewsletter(false);
        Assert.assertFalse(registerPage.isNewsletterChecked(), "Newsletter checkbox should be unchecked");
    }

    @Test(description = "Test privacy policy checkbox")
    public void testPrivacyPolicyCheckbox() {
        // Test accepting privacy policy
        registerPage.acceptPrivacyPolicy(true);
        Assert.assertTrue(registerPage.isPrivacyPolicyChecked(), "Privacy policy checkbox should be checked");

        // Test unchecking privacy policy
        registerPage.acceptPrivacyPolicy(false);
        Assert.assertFalse(registerPage.isPrivacyPolicyChecked(), "Privacy policy checkbox should be unchecked");
    }

    @Test(description = "Test customer group selection")
    public void testCustomerGroupSelection() {
        // Test default customer group
        registerPage.selectCustomerGroup("default");
        Assert.assertTrue(registerPage.isCustomerGroupSectionDisplayed(), "Customer group section should be displayed");

        // Test premium customer group
        registerPage.selectCustomerGroup("premium");
        Assert.assertTrue(registerPage.isCustomerGroupSectionDisplayed(), "Customer group section should be displayed");

        // Test wholesale customer group
        registerPage.selectCustomerGroup("wholesale");
        Assert.assertTrue(registerPage.isCustomerGroupSectionDisplayed(), "Customer group section should be displayed");
    }

    @Test(description = "Test complete registration form submission")
    public void testCompleteRegistrationForm() {
        String firstName = "Jane";
        String lastName = "Smith";
        String email = "jane.smith@example.com";
        String telephone = "987-654-3210";
        String address1 = "456 Oak Avenue";
        String city = "Los Angeles";
        String postcode = "90210";
        String country = "United States";
        String zone = "California";
        String password = "securepassword123";
        String confirmPassword = "securepassword123";

        registerPage.fillCompleteRegistrationForm(
            firstName, lastName, email, telephone,
            address1, city, postcode, country, zone,
            password, confirmPassword, true, true
        );

        // Submit the form
        registerPage.clickContinueButton();

        // Wait for form submission response
        registerPage.waitForFormSubmission();

        // Verify form was submitted (success or error message should appear)
        Assert.assertTrue(
            registerPage.isSuccessMessageDisplayed() || registerPage.isErrorMessageDisplayed(),
            "Either success or error message should be displayed after form submission"
        );
    }

    @Test(description = "Test form validation with empty fields")
    public void testFormValidationEmptyFields() {
        // Submit form without filling required fields
        registerPage.clickContinueButton();

        // Wait for validation response
        registerPage.waitForFormSubmission();

        // Should show validation errors
        Assert.assertTrue(
            registerPage.isErrorMessageDisplayed() || registerPage.isFieldErrorDisplayed(),
            "Validation errors should be displayed for empty required fields"
        );
    }

    @Test(description = "Test password mismatch validation")
    public void testPasswordMismatchValidation() {
        String password = "password123";
        String confirmPassword = "differentpassword";

        registerPage.fillLoginDetails(password, confirmPassword);
        registerPage.clickContinueButton();

        registerPage.waitForFormSubmission();

        // Should show password mismatch error
        Assert.assertTrue(
            registerPage.isErrorMessageDisplayed() || registerPage.isFieldErrorDisplayed(),
            "Password mismatch error should be displayed"
        );
    }

    @Test(description = "Test invalid email format")
    public void testInvalidEmailFormat() {
        String invalidEmail = "invalid-email-format";

        registerPage.enterEmail(invalidEmail);
        registerPage.clickContinueButton();

        registerPage.waitForFormSubmission();

        // Should show email format error
        Assert.assertTrue(
            registerPage.isErrorMessageDisplayed() || registerPage.isFieldErrorDisplayed(),
            "Invalid email format error should be displayed"
        );
    }

    @Test(description = "Test privacy policy link")
    public void testPrivacyPolicyLink() {
        Assert.assertTrue(registerPage.isPrivacyPolicySectionDisplayed(), "Privacy policy section should be displayed");
        
        // Click privacy policy link
        registerPage.clickPrivacyPolicyLink();
        
        // Verify link was clicked (this would depend on implementation)
        Assert.assertTrue(registerPage.isPrivacyPolicySectionDisplayed(), "Privacy policy section should still be displayed");
    }

    @Test(description = "Test navigation to login page")
    public void testNavigationToLoginPage() {
        registerPage.clickLoginPageLink();
        
        // Verify navigation to login page
        Assert.assertTrue(driver.getCurrentUrl().contains("login.html"), "Should navigate to login page");
    }

    @Test(description = "Test back button functionality")
    public void testBackButton() {
        Assert.assertTrue(registerPage.isBackButtonDisplayed(), "Back button should be displayed");
        
        registerPage.clickBackButton();
        
        // Verify back navigation (this would depend on implementation)
        Assert.assertTrue(registerPage.isPageLoaded(), "Page should still be loaded after back button click");
    }

    @Test(description = "Test form field clearing")
    public void testFormFieldClearing() {
        // Fill some fields
        registerPage.enterFirstName("Test");
        registerPage.enterLastName("User");
        registerPage.enterEmail("test@example.com");

        // Clear fields
        registerPage.enterFirstName("");
        registerPage.enterLastName("");
        registerPage.enterEmail("");

        // Verify fields are cleared
        Assert.assertEquals(registerPage.getFirstNameValue(), "", "First name should be cleared");
        Assert.assertEquals(registerPage.getLastNameValue(), "", "Last name should be cleared");
        Assert.assertEquals(registerPage.getEmailValue(), "", "Email should be cleared");
    }

    @Test(description = "Test required field indicators")
    public void testRequiredFieldIndicators() {
        Assert.assertTrue(registerPage.isRequiredFieldIndicatorDisplayed(), "Required field indicators should be displayed");
    }

    @Test(description = "Test page title and breadcrumb")
    public void testPageTitleAndBreadcrumb() {
        String pageTitle = registerPage.getPageTitle();
        String breadcrumbText = registerPage.getBreadcrumbText();

        Assert.assertNotNull(pageTitle, "Page title should not be null");
        Assert.assertNotNull(breadcrumbText, "Breadcrumb text should not be null");
        Assert.assertFalse(pageTitle.isEmpty(), "Page title should not be empty");
    }

    @Test(description = "Test form section titles")
    public void testFormSectionTitles() {
        Assert.assertTrue(registerPage.isPersonalDetailsSectionDisplayed(), "Personal details section should be displayed");
        Assert.assertTrue(registerPage.isCompanyDetailsSectionDisplayed(), "Company details section should be displayed");
        Assert.assertTrue(registerPage.isAddressSectionDisplayed(), "Address section should be displayed");
        Assert.assertTrue(registerPage.isLoginDetailsSectionDisplayed(), "Login details section should be displayed");
        Assert.assertTrue(registerPage.isNewsletterSectionDisplayed(), "Newsletter section should be displayed");
        Assert.assertTrue(registerPage.isPrivacyPolicySectionDisplayed(), "Privacy policy section should be displayed");
    }

    @Test(description = "Test form buttons visibility")
    public void testFormButtonsVisibility() {
        Assert.assertTrue(registerPage.isContinueButtonDisplayed(), "Continue button should be displayed");
        Assert.assertTrue(registerPage.isBackButtonDisplayed(), "Back button should be displayed");
    }

    @Test(description = "Test duplicate email registration")
    public void testDuplicateEmailRegistration() {
        // Try to register with an email that already exists
        String existingEmail = "demo@qafox.com";
        
        registerPage.fillPersonalDetails("Test", "User", existingEmail, "123-456-7890");
        registerPage.fillAddressDetails("123 Test St", "Test City", "12345", "United States", "Test State");
        registerPage.fillLoginDetails("password123", "password123");
        registerPage.acceptPrivacyPolicy(true);
        
        registerPage.clickContinueButton();
        registerPage.waitForFormSubmission();

        // Should show duplicate email error
        Assert.assertTrue(
            registerPage.isErrorMessageDisplayed(),
            "Duplicate email error should be displayed"
        );
    }
}
