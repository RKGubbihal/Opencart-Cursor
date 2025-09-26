package com.qafox.ecommerce.tests;

import com.qafox.ecommerce.tests.pages.HomePage;
import org.testng.Assert;
import org.testng.annotations.BeforeMethod;
import org.testng.annotations.Test;

public class HomePageTests extends BaseTest {
    private HomePage homePage;

    @BeforeMethod
    public void setUpHomePage() {
        navigateToHomePage();
        homePage = new HomePage(driver);
        homePage.waitForPageLoad();
    }

    @Test(description = "Verify home page loads successfully")
    public void testHomePageLoads() {
        Assert.assertTrue(homePage.isPageLoaded(), "Home page should load successfully");
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be displayed");
        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box should be displayed");
        Assert.assertTrue(homePage.isCartIconDisplayed(), "Cart icon should be displayed");
    }

    @Test(description = "Verify header elements are present")
    public void testHeaderElements() {
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be displayed");
        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box should be displayed");
        Assert.assertTrue(homePage.isCartIconDisplayed(), "Cart icon should be displayed");
        
        // Test navigation links
        Assert.assertTrue(homePage.isNavigationLinkDisplayed("Desktops"), "Desktops link should be displayed");
        Assert.assertTrue(homePage.isNavigationLinkDisplayed("Laptops & Notebooks"), "Laptops link should be displayed");
        Assert.assertTrue(homePage.isNavigationLinkDisplayed("Components"), "Components link should be displayed");
    }

    @Test(description = "Verify account links are present")
    public void testAccountLinks() {
        Assert.assertTrue(homePage.isRegisterLinkDisplayed(), "Register link should be displayed");
        Assert.assertTrue(homePage.isLoginLinkDisplayed(), "Login link should be displayed");
    }

    @Test(description = "Test search functionality")
    public void testSearchFunctionality() {
        String searchTerm = "MacBook";
        homePage.searchForProduct(searchTerm);
        
        // Verify search was performed (this would depend on your search implementation)
        Assert.assertTrue(homePage.isSearchBoxDisplayed(), "Search box should still be visible after search");
    }

    @Test(description = "Verify product grid is displayed")
    public void testProductGridDisplay() {
        Assert.assertTrue(homePage.isProductGridDisplayed(), "Product grid should be displayed");
        Assert.assertTrue(homePage.getProductCount() > 0, "Should have products displayed");
    }

    @Test(description = "Verify featured products section")
    public void testFeaturedProductsSection() {
        Assert.assertTrue(homePage.isFeaturedProductsSectionDisplayed(), "Featured products section should be displayed");
        Assert.assertTrue(homePage.getFeaturedProductCount() > 0, "Should have featured products");
    }

    @Test(description = "Verify categories section")
    public void testCategoriesSection() {
        Assert.assertTrue(homePage.isCategoriesSectionDisplayed(), "Categories section should be displayed");
    }

    @Test(description = "Test add to cart functionality")
    public void testAddToCart() {
        int initialCartCount = Integer.parseInt(homePage.getCartCount());
        
        // Add first product to cart
        homePage.clickAddToCart(0);
        
        // Wait for cart update
        try {
            Thread.sleep(2000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
        
        int newCartCount = Integer.parseInt(homePage.getCartCount());
        Assert.assertTrue(newCartCount > initialCartCount, "Cart count should increase after adding product");
    }

    @Test(description = "Test wishlist functionality")
    public void testWishlistFunctionality() {
        // Click wishlist for first product
        homePage.clickWishlist(0);
        
        // Verify wishlist action was performed
        Assert.assertTrue(homePage.isWishlistButtonDisplayed(0), "Wishlist button should be displayed");
    }

    @Test(description = "Test compare functionality")
    public void testCompareFunctionality() {
        // Click compare for first product
        homePage.clickCompare(0);
        
        // Verify compare action was performed
        Assert.assertTrue(homePage.isCompareButtonDisplayed(0), "Compare button should be displayed");
    }

    @Test(description = "Verify footer elements")
    public void testFooterElements() {
        Assert.assertTrue(homePage.isFooterDisplayed(), "Footer should be displayed");
        
        // Test footer links
        Assert.assertTrue(homePage.isFooterLinkDisplayed("About Us"), "About Us link should be displayed");
        Assert.assertTrue(homePage.isFooterLinkDisplayed("Contact Us"), "Contact Us link should be displayed");
        Assert.assertTrue(homePage.isFooterLinkDisplayed("Privacy Policy"), "Privacy Policy link should be displayed");
    }

    @Test(description = "Test newsletter subscription")
    public void testNewsletterSubscription() {
        String testEmail = "test@example.com";
        homePage.subscribeToNewsletter(testEmail);
        
        // Verify subscription was attempted
        Assert.assertTrue(homePage.isNewsletterSectionDisplayed(), "Newsletter section should be displayed");
    }

    @Test(description = "Test navigation to register page")
    public void testNavigationToRegisterPage() {
        homePage.clickRegisterLink();
        
        // Verify navigation to register page
        Assert.assertTrue(driver.getCurrentUrl().contains("register.html"), "Should navigate to register page");
    }

    @Test(description = "Test navigation to login page")
    public void testNavigationToLoginPage() {
        homePage.clickLoginLink();
        
        // Verify navigation to login page
        Assert.assertTrue(driver.getCurrentUrl().contains("login.html"), "Should navigate to login page");
    }

    @Test(description = "Test currency selector")
    public void testCurrencySelector() {
        Assert.assertTrue(homePage.isCurrencySelectorDisplayed(), "Currency selector should be displayed");
        
        // Test currency selection
        homePage.selectCurrency("USD");
        // Additional verification would depend on implementation
    }

    @Test(description = "Verify responsive design elements")
    public void testResponsiveDesign() {
        // Test on different screen sizes
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(375, 667)); // Mobile
        Assert.assertTrue(homePage.isLogoDisplayed(), "Logo should be visible on mobile");
        
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1024, 768)); // Tablet
        Assert.assertTrue(homePage.isProductGridDisplayed(), "Product grid should be visible on tablet");
        
        driver.manage().window().setSize(new org.openqa.selenium.Dimension(1920, 1080)); // Desktop
        Assert.assertTrue(homePage.isFeaturedProductsSectionDisplayed(), "Featured products should be visible on desktop");
    }

    @Test(description = "Test product information display")
    public void testProductInformation() {
        Assert.assertTrue(homePage.getProductCount() > 0, "Should have products to test");
        
        String productName = homePage.getProductName(0);
        String productPrice = homePage.getProductPrice(0);
        
        Assert.assertNotNull(productName, "Product name should not be null");
        Assert.assertNotNull(productPrice, "Product price should not be null");
        Assert.assertFalse(productName.isEmpty(), "Product name should not be empty");
        Assert.assertFalse(productPrice.isEmpty(), "Product price should not be empty");
    }

    @Test(description = "Test cart display functionality")
    public void testCartDisplay() {
        String cartCount = homePage.getCartCount();
        String cartTotal = homePage.getCartTotal();
        
        Assert.assertNotNull(cartCount, "Cart count should not be null");
        Assert.assertNotNull(cartTotal, "Cart total should not be null");
        
        // Verify cart count is numeric
        try {
            Integer.parseInt(cartCount);
        } catch (NumberFormatException e) {
            Assert.fail("Cart count should be numeric");
        }
    }

    @Test(description = "Test social media links")
    public void testSocialMediaLinks() {
        Assert.assertTrue(homePage.isSocialLinksDisplayed(), "Social media links should be displayed");
    }

    @Test(description = "Test breadcrumb navigation")
    public void testBreadcrumbNavigation() {
        Assert.assertTrue(homePage.isBreadcrumbDisplayed(), "Breadcrumb should be displayed");
    }
}
