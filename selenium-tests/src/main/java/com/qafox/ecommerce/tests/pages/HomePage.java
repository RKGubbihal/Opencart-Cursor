package com.qafox.ecommerce.tests.pages;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.FindBy;
import org.openqa.selenium.support.PageFactory;
import org.openqa.selenium.support.ui.WebDriverWait;
import org.openqa.selenium.support.ui.ExpectedConditions;

import java.time.Duration;
import java.util.List;

public class HomePage {
    private WebDriver driver;
    private WebDriverWait wait;

    // Header Elements
    @FindBy(css = ".logo")
    private WebElement logo;

    @FindBy(css = ".search-box input")
    private WebElement searchBox;

    @FindBy(css = ".search-box button")
    private WebElement searchButton;

    @FindBy(css = ".cart-icon")
    private WebElement cartIcon;

    @FindBy(css = ".cart-count")
    private WebElement cartCount;

    @FindBy(css = ".cart-total")
    private WebElement cartTotal;

    @FindBy(css = ".currency-selector")
    private WebElement currencySelector;

    @FindBy(css = ".account-links")
    private List<WebElement> accountLinks;

    @FindBy(linkText = "Register")
    private WebElement registerLink;

    @FindBy(linkText = "Login")
    private WebElement loginLink;

    @FindBy(linkText = "My Account")
    private WebElement myAccountLink;

    @FindBy(linkText = "Logout")
    private WebElement logoutLink;

    // Navigation Elements
    @FindBy(css = ".main-nav")
    private WebElement mainNavigation;

    @FindBy(css = ".main-nav a")
    private List<WebElement> navigationLinks;

    @FindBy(linkText = "Desktops")
    private WebElement desktopsLink;

    @FindBy(linkText = "Laptops & Notebooks")
    private WebElement laptopsLink;

    @FindBy(linkText = "Components")
    private WebElement componentsLink;

    @FindBy(linkText = "Tablets")
    private WebElement tabletsLink;

    @FindBy(linkText = "Software")
    private WebElement softwareLink;

    @FindBy(linkText = "Phones & PDAs")
    private WebElement phonesLink;

    @FindBy(linkText = "Cameras")
    private WebElement camerasLink;

    @FindBy(linkText = "MP3 Players")
    private WebElement mp3PlayersLink;

    // Product Elements
    @FindBy(css = ".product-grid")
    private WebElement productGrid;

    @FindBy(css = ".product-item")
    private List<WebElement> productItems;

    @FindBy(css = ".product-name")
    private List<WebElement> productNames;

    @FindBy(css = ".product-price")
    private List<WebElement> productPrices;

    @FindBy(css = ".product-image")
    private List<WebElement> productImages;

    @FindBy(css = ".add-to-cart-btn")
    private List<WebElement> addToCartButtons;

    @FindBy(css = ".wishlist-btn")
    private List<WebElement> wishlistButtons;

    @FindBy(css = ".compare-btn")
    private List<WebElement> compareButtons;

    // Featured Products Section
    @FindBy(css = ".featured-products")
    private WebElement featuredProductsSection;

    @FindBy(css = ".featured-products h2")
    private WebElement featuredProductsTitle;

    @FindBy(css = ".featured-products .product-item")
    private List<WebElement> featuredProductItems;

    // Categories Section
    @FindBy(css = ".categories")
    private WebElement categoriesSection;

    @FindBy(css = ".category-item")
    private List<WebElement> categoryItems;

    @FindBy(css = ".category-name")
    private List<WebElement> categoryNames;

    @FindBy(css = ".category-image")
    private List<WebElement> categoryImages;

    // Footer Elements
    @FindBy(css = ".footer")
    private WebElement footer;

    @FindBy(css = ".footer-links")
    private List<WebElement> footerLinks;

    @FindBy(linkText = "About Us")
    private WebElement aboutUsLink;

    @FindBy(linkText = "Delivery Information")
    private WebElement deliveryInfoLink;

    @FindBy(linkText = "Privacy Policy")
    private WebElement privacyPolicyLink;

    @FindBy(linkText = "Terms & Conditions")
    private WebElement termsConditionsLink;

    @FindBy(linkText = "Contact Us")
    private WebElement contactUsLink;

    @FindBy(linkText = "Returns")
    private WebElement returnsLink;

    @FindBy(linkText = "Site Map")
    private WebElement siteMapLink;

    @FindBy(linkText = "Brands")
    private WebElement brandsLink;

    @FindBy(linkText = "Gift Certificates")
    private WebElement giftCertificatesLink;

    @FindBy(linkText = "Affiliate")
    private WebElement affiliateLink;

    @FindBy(linkText = "Specials")
    private WebElement specialsLink;

    @FindBy(linkText = "My Account")
    private WebElement footerMyAccountLink;

    @FindBy(linkText = "Order History")
    private WebElement orderHistoryLink;

    @FindBy(linkText = "Wish List")
    private WebElement wishListLink;

    @FindBy(linkText = "Newsletter")
    private WebElement newsletterLink;

    // Social Media Links
    @FindBy(css = ".social-links")
    private WebElement socialLinks;

    @FindBy(css = ".social-links a")
    private List<WebElement> socialMediaLinks;

    // Newsletter Elements
    @FindBy(css = ".newsletter")
    private WebElement newsletterSection;

    @FindBy(css = ".newsletter input[type='email']")
    private WebElement newsletterEmailInput;

    @FindBy(css = ".newsletter button")
    private WebElement newsletterSubscribeButton;

    // Breadcrumb
    @FindBy(css = ".breadcrumb")
    private WebElement breadcrumb;

    @FindBy(css = ".breadcrumb a")
    private List<WebElement> breadcrumbLinks;

    // Alerts and Notifications
    @FindBy(css = ".alert")
    private WebElement alertMessage;

    @FindBy(css = ".success-message")
    private WebElement successMessage;

    @FindBy(css = ".error-message")
    private WebElement errorMessage;

    public HomePage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(10));
        PageFactory.initElements(driver, this);
    }

    // Navigation Methods
    public void clickLogo() {
        wait.until(ExpectedConditions.elementToBeClickable(logo)).click();
    }

    public void clickRegisterLink() {
        wait.until(ExpectedConditions.elementToBeClickable(registerLink)).click();
    }

    public void clickLoginLink() {
        wait.until(ExpectedConditions.elementToBeClickable(loginLink)).click();
    }

    public void clickMyAccountLink() {
        wait.until(ExpectedConditions.elementToBeClickable(myAccountLink)).click();
    }

    public void clickLogoutLink() {
        wait.until(ExpectedConditions.elementToBeClickable(logoutLink)).click();
    }

    // Search Methods
    public void searchForProduct(String searchTerm) {
        wait.until(ExpectedConditions.visibilityOf(searchBox)).clear();
        searchBox.sendKeys(searchTerm);
        wait.until(ExpectedConditions.elementToBeClickable(searchButton)).click();
    }

    // Cart Methods
    public void clickCartIcon() {
        wait.until(ExpectedConditions.elementToBeClickable(cartIcon)).click();
    }

    public String getCartCount() {
        return wait.until(ExpectedConditions.visibilityOf(cartCount)).getText();
    }

    public String getCartTotal() {
        return wait.until(ExpectedConditions.visibilityOf(cartTotal)).getText();
    }

    // Currency Methods
    public void selectCurrency(String currency) {
        wait.until(ExpectedConditions.elementToBeClickable(currencySelector)).click();
        // Implementation for currency selection dropdown
    }

    // Product Methods
    public void clickAddToCart(int productIndex) {
        wait.until(ExpectedConditions.elementToBeClickable(addToCartButtons.get(productIndex))).click();
    }

    public void clickWishlist(int productIndex) {
        wait.until(ExpectedConditions.elementToBeClickable(wishlistButtons.get(productIndex))).click();
    }

    public void clickCompare(int productIndex) {
        wait.until(ExpectedConditions.elementToBeClickable(compareButtons.get(productIndex))).click();
    }

    public String getProductName(int productIndex) {
        return productNames.get(productIndex).getText();
    }

    public String getProductPrice(int productIndex) {
        return productPrices.get(productIndex).getText();
    }

    public int getProductCount() {
        return productItems.size();
    }

    public int getFeaturedProductCount() {
        return featuredProductItems.size();
    }

    // Category Methods
    public void clickCategory(String categoryName) {
        for (WebElement category : categoryItems) {
            if (category.getText().contains(categoryName)) {
                wait.until(ExpectedConditions.elementToBeClickable(category)).click();
                break;
            }
        }
    }

    // Navigation Link Methods
    public void clickNavigationLink(String linkText) {
        for (WebElement link : navigationLinks) {
            if (link.getText().equals(linkText)) {
                wait.until(ExpectedConditions.elementToBeClickable(link)).click();
                break;
            }
        }
    }

    // Newsletter Methods
    public void subscribeToNewsletter(String email) {
        wait.until(ExpectedConditions.visibilityOf(newsletterEmailInput)).clear();
        newsletterEmailInput.sendKeys(email);
        wait.until(ExpectedConditions.elementToBeClickable(newsletterSubscribeButton)).click();
    }

    // Verification Methods
    public boolean isLogoDisplayed() {
        return logo.isDisplayed();
    }

    public boolean isSearchBoxDisplayed() {
        return searchBox.isDisplayed();
    }

    public boolean isCartIconDisplayed() {
        return cartIcon.isDisplayed();
    }

    public boolean isProductGridDisplayed() {
        return productGrid.isDisplayed();
    }

    public boolean isFeaturedProductsSectionDisplayed() {
        return featuredProductsSection.isDisplayed();
    }

    public boolean isCategoriesSectionDisplayed() {
        return categoriesSection.isDisplayed();
    }

    public boolean isFooterDisplayed() {
        return footer.isDisplayed();
    }

    public boolean isAlertDisplayed() {
        try {
            return alertMessage.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public String getAlertMessage() {
        return wait.until(ExpectedConditions.visibilityOf(alertMessage)).getText();
    }

    public String getSuccessMessage() {
        return wait.until(ExpectedConditions.visibilityOf(successMessage)).getText();
    }

    public String getErrorMessage() {
        return wait.until(ExpectedConditions.visibilityOf(errorMessage)).getText();
    }

    // Wait Methods
    public void waitForPageLoad() {
        wait.until(ExpectedConditions.presenceOfElementLocated(org.openqa.selenium.By.cssSelector(".main-content")));
    }

    public void waitForProductsToLoad() {
        wait.until(ExpectedConditions.presenceOfAllElementsLocatedBy(org.openqa.selenium.By.cssSelector(".product-item")));
    }

    // Additional verification methods for test compatibility
    public boolean isNavigationLinkDisplayed(String linkText) {
        for (WebElement link : navigationLinks) {
            if (link.getText().equals(linkText)) {
                return link.isDisplayed();
            }
        }
        return false;
    }

    public boolean isFooterLinkDisplayed(String linkText) {
        for (WebElement link : footerLinks) {
            if (link.getText().equals(linkText)) {
                return link.isDisplayed();
            }
        }
        return false;
    }

    public boolean isWishlistButtonDisplayed(int productIndex) {
        try {
            return wishlistButtons.get(productIndex).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCompareButtonDisplayed(int productIndex) {
        try {
            return compareButtons.get(productIndex).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isCurrencySelectorDisplayed() {
        return currencySelector.isDisplayed();
    }

    public boolean isNewsletterSectionDisplayed() {
        try {
            return newsletterSection.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isBreadcrumbDisplayed() {
        try {
            return breadcrumb.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isSocialLinksDisplayed() {
        try {
            return socialLinks.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }

    public boolean isPageLoaded() {
        return logo.isDisplayed() && productGrid.isDisplayed();
    }

    public boolean isRegisterLinkDisplayed() {
        return registerLink.isDisplayed();
    }

    public boolean isLoginLinkDisplayed() {
        return loginLink.isDisplayed();
    }
}
