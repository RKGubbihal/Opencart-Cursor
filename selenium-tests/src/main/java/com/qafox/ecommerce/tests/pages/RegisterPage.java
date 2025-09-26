package com.qafox.ecommerce.tests.pages;

import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.Select;

import java.time.Duration;

public class RegisterPage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Page Header
    @FindBy(css = ".page-title")
    private WebElement pageTitle;

    @FindBy(css = ".breadcrumb")
    private WebElement breadcrumb;

    // Personal Details Section
    @FindBy(css = ".personal-details")
    private WebElement personalDetailsSection;

    @FindBy(css = ".personal-details h2")
    private WebElement personalDetailsTitle;

    @FindBy(id = "input-firstname")
    private WebElement firstNameInput;

    @FindBy(id = "input-lastname")
    private WebElement lastNameInput;

    @FindBy(id = "input-email")
    private WebElement emailInput;

    @FindBy(id = "input-telephone")
    private WebElement telephoneInput;

    @FindBy(id = "input-fax")
    private WebElement faxInput;

    // Company Details Section
    @FindBy(css = ".company-details")
    private WebElement companyDetailsSection;

    @FindBy(css = ".company-details h2")
    private WebElement companyDetailsTitle;

    @FindBy(id = "input-company")
    private WebElement companyInput;

    @FindBy(id = "input-website")
    private WebElement websiteInput;

    // Address Section
    @FindBy(css = ".address-section")
    private WebElement addressSection;

    @FindBy(css = ".address-section h2")
    private WebElement addressTitle;

    @FindBy(id = "input-address-1")
    private WebElement address1Input;

    @FindBy(id = "input-address-2")
    private WebElement address2Input;

    @FindBy(id = "input-city")
    private WebElement cityInput;

    @FindBy(id = "input-postcode")
    private WebElement postcodeInput;

    @FindBy(id = "input-country")
    private WebElement countrySelect;

    @FindBy(id = "input-zone")
    private WebElement zoneSelect;

    // Login Details Section
    @FindBy(css = ".login-details")
    private WebElement loginDetailsSection;

    @FindBy(css = ".login-details h2")
    private WebElement loginDetailsTitle;

    @FindBy(id = "input-password")
    private WebElement passwordInput;

    @FindBy(id = "input-confirm")
    private WebElement confirmPasswordInput;

    // Newsletter Section
    @FindBy(css = ".newsletter-section")
    private WebElement newsletterSection;

    @FindBy(css = ".newsletter-section h2")
    private WebElement newsletterTitle;

    @FindBy(id = "newsletter")
    private WebElement newsletterCheckbox;

    // Privacy Policy Section
    @FindBy(css = ".privacy-policy")
    private WebElement privacyPolicySection;

    @FindBy(css = ".privacy-policy h2")
    private WebElement privacyPolicyTitle;

    @FindBy(id = "agree")
    private WebElement privacyPolicyCheckbox;

    @FindBy(linkText = "Privacy Policy")
    private WebElement privacyPolicyLink;

    // Customer Group Section
    @FindBy(css = ".customer-group")
    private WebElement customerGroupSection;

    @FindBy(css = ".customer-group h2")
    private WebElement customerGroupTitle;

    @FindBy(css = "input[name='customer_group_id'][value='1']")
    private WebElement defaultCustomerGroupRadio;

    @FindBy(css = "input[name='customer_group_id'][value='2']")
    private WebElement premiumCustomerGroupRadio;

    @FindBy(css = "input[name='customer_group_id'][value='3']")
    private WebElement wholesaleCustomerGroupRadio;

    // Form Buttons
    @FindBy(css = ".btn-continue")
    private WebElement continueButton;

    @FindBy(css = ".btn-back")
    private WebElement backButton;

    // Form Validation Messages
    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".field-error")
    private WebElement fieldError;

    // Required Field Indicators
    @FindBy(css = ".required")
    private WebElement requiredIndicator;

    // Login Link
    @FindBy(linkText = "login page")
    private WebElement loginPageLink;

    // Form Sections
    @FindBy(css = ".form-section")
    private java.util.List<WebElement> formSections;

    public RegisterPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Personal Details Methods
    public void enterFirstName(String firstName) {
        wait.until(ExpectedConditions.visibilityOf(firstNameInput)).clear();
        firstNameInput.sendKeys(firstName);
    }

    public void enterLastName(String lastName) {
        wait.until(ExpectedConditions.visibilityOf(lastNameInput)).clear();
        lastNameInput.sendKeys(lastName);
    }

    public void enterEmail(String email) {
        wait.until(ExpectedConditions.visibilityOf(emailInput)).clear();
        emailInput.sendKeys(email);
    }

    public void enterTelephone(String telephone) {
        wait.until(ExpectedConditions.visibilityOf(telephoneInput)).clear();
        telephoneInput.sendKeys(telephone);
    }

    public void enterFax(String fax) {
        wait.until(ExpectedConditions.visibilityOf(faxInput)).clear();
        faxInput.sendKeys(fax);
    }

    // Company Details Methods
    public void enterCompany(String company) {
        wait.until(ExpectedConditions.visibilityOf(companyInput)).clear();
        companyInput.sendKeys(company);
    }

    public void enterWebsite(String website) {
        wait.until(ExpectedConditions.visibilityOf(websiteInput)).clear();
        websiteInput.sendKeys(website);
    }

    // Address Methods
    public void enterAddress1(String address1) {
        wait.until(ExpectedConditions.visibilityOf(address1Input)).clear();
        address1Input.sendKeys(address1);
    }

    public void enterAddress2(String address2) {
        wait.until(ExpectedConditions.visibilityOf(address2Input)).clear();
        address2Input.sendKeys(address2);
    }

    public void enterCity(String city) {
        wait.until(ExpectedConditions.visibilityOf(cityInput)).clear();
        cityInput.sendKeys(city);
    }

    public void enterPostcode(String postcode) {
        wait.until(ExpectedConditions.visibilityOf(postcodeInput)).clear();
        postcodeInput.sendKeys(postcode);
    }

    public void selectCountry(String country) {
        Select countryDropdown = new Select(wait.until(ExpectedConditions.visibilityOf(countrySelect)));
        countryDropdown.selectByVisibleText(country);
    }

    public void selectZone(String zone) {
        Select zoneDropdown = new Select(wait.until(ExpectedConditions.visibilityOf(zoneSelect)));
        zoneDropdown.selectByVisibleText(zone);
    }

    // Login Details Methods
    public void enterPassword(String password) {
        wait.until(ExpectedConditions.visibilityOf(passwordInput)).clear();
        passwordInput.sendKeys(password);
    }

    public void enterConfirmPassword(String confirmPassword) {
        wait.until(ExpectedConditions.visibilityOf(confirmPasswordInput)).clear();
        confirmPasswordInput.sendKeys(confirmPassword);
    }

    // Newsletter Methods
    public void subscribeToNewsletter(boolean subscribe) {
        if (subscribe && !newsletterCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(newsletterCheckbox)).click();
        } else if (!subscribe && newsletterCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(newsletterCheckbox)).click();
        }
    }

    // Privacy Policy Methods
    public void acceptPrivacyPolicy(boolean accept) {
        if (accept && !privacyPolicyCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(privacyPolicyCheckbox)).click();
        } else if (!accept && privacyPolicyCheckbox.isSelected()) {
            wait.until(ExpectedConditions.elementToBeClickable(privacyPolicyCheckbox)).click();
        }
    }

    public void clickPrivacyPolicyLink() {
        wait.until(ExpectedConditions.elementToBeClickable(privacyPolicyLink)).click();
    }

    // Customer Group Methods
    public void selectCustomerGroup(String groupType) {
        switch (groupType.toLowerCase()) {
            case "default":
                wait.until(ExpectedConditions.elementToBeClickable(defaultCustomerGroupRadio)).click();
                break;
            case "premium":
                wait.until(ExpectedConditions.elementToBeClickable(premiumCustomerGroupRadio)).click();
                break;
            case "wholesale":
                wait.until(ExpectedConditions.elementToBeClickable(wholesaleCustomerGroupRadio)).click();
                break;
        }
    }

    // Form Submission Methods
    public void clickContinueButton() {
        wait.until(ExpectedConditions.elementToBeClickable(continueButton)).click();
    }

    public void clickBackButton() {
        wait.until(ExpectedConditions.elementToBeClickable(backButton)).click();
    }

    public void clickLoginPageLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginPageLink)).click();
    }

    // Form Filling Methods
    public void fillPersonalDetails(String firstName, String lastName, String email, String telephone) {
        enterFirstName(firstName);
        enterLastName(lastName);
        enterEmail(email);
        enterTelephone(telephone);
    }

    public void fillAddressDetails(String address1, String city, String postcode, String country, String zone) {
        enterAddress1(address1);
        enterCity(city);
        enterPostcode(postcode);
        selectCountry(country);
        selectZone(zone);
    }

    public void fillLoginDetails(String password, String confirmPassword) {
        enterPassword(password);
        enterConfirmPassword(confirmPassword);
    }

    public void fillCompleteRegistrationForm(String firstName, String lastName, String email, 
                                           String telephone, String address1, String city, 
                                           String postcode, String country, String zone, 
                                           String password, String confirmPassword, 
                                           boolean newsletter, boolean privacyPolicy) {
        fillPersonalDetails(firstName, lastName, email, telephone);
        fillAddressDetails(address1, city, postcode, country, zone);
        fillLoginDetails(password, confirmPassword);
        subscribeToNewsletter(newsletter);
        acceptPrivacyPolicy(privacyPolicy);
    }

    // Verification Methods
    public boolean isPageLoaded() {
        return pageTitle.isDisplayed() && personalDetailsSection.isDisplayed();
    }

    public boolean isPersonalDetailsSectionDisplayed() {
        return personalDetailsSection.isDisplayed();
    }

    public boolean isCompanyDetailsSectionDisplayed() {
        return companyDetailsSection.isDisplayed();
    }

    public boolean isAddressSectionDisplayed() {
        return addressSection.isDisplayed();
    }

    public boolean isLoginDetailsSectionDisplayed() {
        return loginDetailsSection.isDisplayed();
    }

    public boolean isNewsletterSectionDisplayed() {
        return newsletterSection.isDisplayed();
    }

    public boolean isPrivacyPolicySectionDisplayed() {
        return privacyPolicySection.isDisplayed();
    }

    public boolean isCustomerGroupSectionDisplayed() {
        return customerGroupSection.isDisplayed();
    }

    public boolean isContinueButtonDisplayed() {
        return continueButton.isDisplayed();
    }

    public boolean isBackButtonDisplayed() {
        return backButton.isDisplayed();
    }

    // Error and Success Message Methods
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

    public String getFieldError() {
        return wait.until(ExpectedConditions.visibilityOf(fieldError)).getText();
    }

    // Input Field Verification Methods
    public String getFirstNameValue() {
        return firstNameInput.getAttribute("value");
    }

    public String getLastNameValue() {
        return lastNameInput.getAttribute("value");
    }

    public String getEmailValue() {
        return emailInput.getAttribute("value");
    }

    public String getTelephoneValue() {
        return telephoneInput.getAttribute("value");
    }

    public String getPasswordValue() {
        return passwordInput.getAttribute("value");
    }

    public String getConfirmPasswordValue() {
        return confirmPasswordInput.getAttribute("value");
    }

    public boolean isNewsletterChecked() {
        return newsletterCheckbox.isSelected();
    }

    public boolean isPrivacyPolicyChecked() {
        return privacyPolicyCheckbox.isSelected();
    }

    // Page Title and Breadcrumb Methods
    public String getPageTitle() {
        return pageTitle.getText();
    }

    public String getBreadcrumbText() {
        return breadcrumb.getText();
    }

    // Wait Methods
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.cssSelector(".register-page")));
    }

    public void waitForFormSubmission() {
        wait.until(ExpectedConditions.or(
            ExpectedConditions.visibilityOf(successMessage),
            ExpectedConditions.visibilityOf(errorMessage)
        ));
    }

    public boolean isRequiredFieldIndicatorDisplayed() {
        return requiredIndicator.isDisplayed();
    }
}
