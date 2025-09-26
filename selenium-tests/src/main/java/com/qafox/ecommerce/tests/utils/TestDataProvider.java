package com.qafox.ecommerce.tests.utils;

import org.testng.annotations.DataProvider;

public class TestDataProvider {

    @DataProvider(name = "validUserData")
    public static Object[][] getValidUserData() {
        return new Object[][]{
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"Jane", "Smith", "jane.smith@example.com", "987-654-3210", "456 Oak Ave", "Los Angeles", "90210", "United States", "California", "securepass456", "securepass456", false, true},
            {"Bob", "Johnson", "bob.johnson@example.com", "555-123-4567", "789 Pine St", "Chicago", "60601", "United States", "Illinois", "mypassword789", "mypassword789", true, true}
        };
    }

    @DataProvider(name = "invalidUserData")
    public static Object[][] getInvalidUserData() {
        return new Object[][]{
            {"", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "Doe", "invalid-email", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "Doe", "john.doe@example.com", "", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "", "New York", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "", "10001", "United States", "New York", "password123", "password123", true, true},
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "", "password123", true, true},
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "differentpassword", true, true},
            {"John", "Doe", "john.doe@example.com", "123-456-7890", "123 Main St", "New York", "10001", "United States", "New York", "password123", "password123", true, false}
        };
    }

    @DataProvider(name = "loginCredentials")
    public static Object[][] getLoginCredentials() {
        return new Object[][]{
            {"demo@qafox.com", "demo123", true},
            {"admin@qafox.com", "admin123", true},
            {"invalid@example.com", "wrongpassword", false},
            {"", "demo123", false},
            {"demo@qafox.com", "", false},
            {"invalid-email-format", "demo123", false}
        };
    }

    @DataProvider(name = "searchTerms")
    public static Object[][] getSearchTerms() {
        return new Object[][]{
            {"MacBook"},
            {"iPhone"},
            {"Canon"},
            {"Apple"},
            {"Samsung"},
            {"Laptop"},
            {"Camera"},
            {"Phone"},
            {"Tablet"},
            {"Desktop"}
        };
    }

    @DataProvider(name = "productData")
    public static Object[][] getProductData() {
        return new Object[][]{
            {0, "MacBook", "Intel Core 2 Duo processor"},
            {1, "iPhone", "iPhone is a revolutionary new mobile phone"},
            {2, "Apple Cinema 30\"", "The 30-inch Apple Cinema HD Display"},
            {3, "Canon EOS 5D", "Canon's press material for the EOS 5D"}
        };
    }

    @DataProvider(name = "customerGroups")
    public static Object[][] getCustomerGroups() {
        return new Object[][]{
            {"default"},
            {"premium"},
            {"wholesale"}
        };
    }

    @DataProvider(name = "countries")
    public static Object[][] getCountries() {
        return new Object[][]{
            {"United States"},
            {"Canada"},
            {"United Kingdom"},
            {"Australia"},
            {"Germany"},
            {"France"},
            {"Japan"},
            {"India"}
        };
    }

    @DataProvider(name = "currencies")
    public static Object[][] getCurrencies() {
        return new Object[][]{
            {"USD"},
            {"EUR"},
            {"GBP"},
            {"CAD"},
            {"AUD"},
            {"JPY"},
            {"INR"}
        };
    }

    @DataProvider(name = "browserSizes")
    public static Object[][] getBrowserSizes() {
        return new Object[][]{
            {375, 667, "Mobile"},
            {768, 1024, "Tablet"},
            {1024, 768, "Small Desktop"},
            {1920, 1080, "Large Desktop"},
            {2560, 1440, "4K Desktop"}
        };
    }

    @DataProvider(name = "specialCharacters")
    public static Object[][] getSpecialCharacters() {
        return new Object[][]{
            {"!@#$%^&*()"},
            {"+-=[]{}|;':\",./<>?"},
            {"`~"},
            {"Special chars: !@#$%^&*()"},
            {"Unicode: 你好世界"},
            {"Numbers: 1234567890"},
            {"Mixed: Test123!@#"}
        };
    }

    @DataProvider(name = "newsletterEmails")
    public static Object[][] getNewsletterEmails() {
        return new Object[][]{
            {"test@example.com"},
            {"user@domain.org"},
            {"newsletter@company.co.uk"},
            {"subscriber@test.net"},
            {"email@test-domain.com"}
        };
    }

    @DataProvider(name = "invalidEmails")
    public static Object[][] getInvalidEmails() {
        return new Object[][]{
            {"invalid-email"},
            {"@domain.com"},
            {"user@"},
            {"user@domain"},
            {"user.domain.com"},
            {"user@.com"},
            {"@.com"},
            {""},
            {" "},
            {"user@domain..com"},
            {"user@@domain.com"}
        };
    }

    @DataProvider(name = "passwordVariations")
    public static Object[][] getPasswordVariations() {
        return new Object[][]{
            {"password123", "password123", true},
            {"password123", "password456", false},
            {"", "password123", false},
            {"password123", "", false},
            {"pass", "pass", false}, // Too short
            {"password123", "PASSWORD123", false}, // Case sensitive
            {"password123!@#", "password123!@#", true},
            {"password with spaces", "password with spaces", true}
        };
    }

    @DataProvider(name = "navigationLinks")
    public static Object[][] getNavigationLinks() {
        return new Object[][]{
            {"Desktops"},
            {"Laptops & Notebooks"},
            {"Components"},
            {"Tablets"},
            {"Software"},
            {"Phones & PDAs"},
            {"Cameras"},
            {"MP3 Players"}
        };
    }

    @DataProvider(name = "footerLinks")
    public static Object[][] getFooterLinks() {
        return new Object[][]{
            {"About Us"},
            {"Delivery Information"},
            {"Privacy Policy"},
            {"Terms & Conditions"},
            {"Contact Us"},
            {"Returns"},
            {"Site Map"},
            {"Brands"},
            {"Gift Certificates"},
            {"Affiliate"},
            {"Specials"},
            {"My Account"},
            {"Order History"},
            {"Wish List"},
            {"Newsletter"}
        };
    }
}
