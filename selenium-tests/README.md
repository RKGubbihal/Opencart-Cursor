# E-commerce Selenium Test Suite

This is a comprehensive Selenium test suite for the Qafox.com e-commerce application, built with TestNG and Java.

## 🎯 Overview

This test suite covers all web elements and functionality of the e-commerce frontend application, including:

- **Home Page**: Product display, navigation, search, cart functionality
- **Registration Page**: User registration with form validation
- **Login Page**: User authentication and session management
- **Integration Tests**: Backend API connectivity and end-to-end workflows

## 🏗️ Project Structure

```
selenium-tests/
├── src/
│   ├── main/java/com/qafox/ecommerce/tests/
│   │   ├── BaseTest.java                    # Base test class with setup
│   │   ├── pages/                          # Page Object Model classes
│   │   │   ├── HomePage.java
│   │   │   ├── RegisterPage.java
│   │   │   ├── LoginPage.java
│   │   │   └── TestIntegrationPage.java
│   │   └── utils/                          # Utility classes
│   │       ├── TestDataProvider.java
│   │       ├── ScreenshotUtil.java
│   │       └── TestReportUtil.java
│   └── test/java/com/qafox/ecommerce/tests/
│       ├── HomePageTests.java              # Home page test cases
│       ├── RegisterPageTests.java          # Registration test cases
│       ├── LoginPageTests.java             # Login test cases
│       ├── IntegrationTests.java           # Integration test cases
│       └── TestRunner.java                 # Test runner with reporting
├── src/test/resources/
│   └── testng.xml                          # TestNG configuration
├── pom.xml                                 # Maven dependencies
└── README.md                               # This file
```

## 🚀 Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6 or higher
- Chrome, Firefox, Edge, or Safari browser
- Frontend application running on http://localhost:3000
- Backend API running on http://localhost:8080

### Installation

1. **Clone or navigate to the selenium-tests directory**
   ```bash
   cd selenium-tests
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Ensure applications are running**
   - Frontend: http://localhost:3000
   - Backend: http://localhost:8080

## 🧪 Running Tests

### Run All Tests
```bash
mvn test
```

### Run Specific Test Suites
```bash
# Run only home page tests
mvn test -Dtest=HomePageTests

# Run only registration tests
mvn test -Dtest=RegisterPageTests

# Run only login tests
mvn test -Dtest=LoginPageTests

# Run only integration tests
mvn test -Dtest=IntegrationTests
```

### Run with Different Browsers
```bash
# Chrome (default)
mvn test -Dbrowser=chrome

# Firefox
mvn test -Dbrowser=firefox

# Edge
mvn test -Dbrowser=edge

# Safari
mvn test -Dbrowser=safari
```

### Run in Headless Mode
```bash
mvn test -Dheadless=true
```

### Run Specific Test Methods
```bash
mvn test -Dtest=HomePageTests#testHomePageLoads
```

## 📊 Test Categories

### 1. Home Page Tests (20+ test cases)
- Page load verification
- Header elements (logo, search, cart, navigation)
- Product grid display and functionality
- Add to cart, wishlist, compare functionality
- Search functionality
- Currency selector
- Newsletter subscription
- Footer elements and links
- Responsive design testing
- Social media links

### 2. Registration Page Tests (25+ test cases)
- Form section validation
- Personal details form fields
- Company details form fields
- Address form fields
- Login details form fields
- Newsletter subscription checkbox
- Privacy policy checkbox
- Customer group selection
- Form validation (empty fields, invalid email, password mismatch)
- Complete registration flow
- Navigation to login page
- Form field clearing
- Required field indicators

### 3. Login Page Tests (25+ test cases)
- Login form elements
- Successful login with valid credentials
- Login with remember me option
- Invalid credentials handling
- Empty field validation
- Invalid email format validation
- Password visibility toggle
- Remember me checkbox functionality
- Demo and admin account login
- Forgotten password link
- Navigation to register page
- Guest checkout functionality
- Form field clearing
- Social login buttons (if available)

### 4. Integration Tests (20+ test cases)
- Complete integration test suite
- Backend connectivity testing
- Authentication endpoints testing
- Product API endpoints testing
- Cart API endpoints testing
- End-to-end user workflows
- API integration with frontend
- Error handling in integration
- Multiple test executions
- Test output display
- Result status tracking

## 🔧 Configuration

### Browser Configuration
Tests can be run on multiple browsers:
- **Chrome**: Default browser with ChromeDriver
- **Firefox**: Uses GeckoDriver
- **Edge**: Uses EdgeDriver
- **Safari**: Native Safari support

### Test Data
Test data is provided through `TestDataProvider` class with data providers for:
- Valid user registration data
- Invalid user data for validation testing
- Login credentials
- Search terms
- Product data
- Customer groups
- Countries and currencies
- Browser sizes for responsive testing
- Special characters for input validation

### Screenshots
- Automatic screenshots on test failures
- Screenshots saved in `screenshots/` directory
- Timestamped filenames for easy identification
- Element-specific screenshots available

### Test Reports
- ExtentReports integration for detailed reporting
- HTML reports generated in `test-reports/` directory
- Screenshots attached to failed tests
- System information and test categorization
- Timestamped report files

## 📈 Test Execution Strategies

### Smoke Tests
Quick validation of critical functionality:
- Home page loads
- Header elements present
- Product grid displays
- Login page loads
- Demo account login
- Backend connectivity
- End-to-end user flow

### Regression Tests
Complete test suite covering all functionality:
- All home page tests
- All registration tests
- All login tests
- All integration tests

### Parallel Execution
Tests can be run in parallel by configuring TestNG:
```xml
<suite name="Parallel Tests" parallel="methods" thread-count="3">
```

## 🐛 Troubleshooting

### Common Issues

1. **Browser Driver Issues**
   - Ensure WebDriverManager is properly configured
   - Check browser version compatibility
   - Update browser drivers if needed

2. **Application Not Running**
   - Verify frontend is running on http://localhost:3000
   - Verify backend is running on http://localhost:8080
   - Check for port conflicts

3. **Test Failures**
   - Check test reports in `test-reports/` directory
   - Review screenshots in `screenshots/` directory
   - Verify application state before running tests

4. **Timeout Issues**
   - Increase wait times in page objects
   - Check application performance
   - Verify network connectivity

### Debug Mode
Run tests with debug information:
```bash
mvn test -Ddebug=true
```

## 📝 Test Data Management

### Valid Test Data
- Demo accounts: `demo@qafox.com` / `demo123`
- Admin accounts: `admin@qafox.com` / `admin123`
- Sample products: MacBook, iPhone, Canon EOS, Apple Cinema

### Test Data Cleanup
- Tests use unique email addresses with timestamps
- Database cleanup handled by backend
- Screenshots cleaned up after 7 days

## 🔄 Continuous Integration

### Maven Commands for CI/CD
```bash
# Clean install with tests
mvn clean install

# Run tests with specific profile
mvn test -Pci

# Generate test reports
mvn surefire-report:report
```

### TestNG XML Configuration
Multiple test suites available:
- `smoke-tests.xml`: Quick validation
- `regression-tests.xml`: Full test suite
- `integration-tests.xml`: API integration tests

## 📊 Reporting and Analytics

### Test Reports
- HTML reports with detailed test results
- Screenshots for failed tests
- Test execution timeline
- Pass/fail statistics
- Browser and environment information

### Screenshots
- Automatic capture on test failures
- Timestamped filenames
- Organized by test name and timestamp
- Element-specific screenshots available

## 🚀 Best Practices

### Test Design
- Page Object Model for maintainable tests
- Data-driven testing with TestNG data providers
- Comprehensive test coverage for all UI elements
- Proper wait strategies and element identification

### Test Execution
- Run tests in clean application state
- Use appropriate test data for each scenario
- Verify application is running before test execution
- Clean up test data after execution

### Maintenance
- Regular updates to test data
- Browser driver updates
- Test case reviews and updates
- Performance monitoring and optimization

## 📞 Support

For issues or questions regarding the test suite:
1. Check the test reports for detailed error information
2. Review screenshots for visual debugging
3. Verify application state and configuration
4. Check browser console for JavaScript errors

## 🎯 Future Enhancements

- Mobile testing support
- Cross-browser compatibility testing
- Performance testing integration
- API testing expansion
- Visual regression testing
- Accessibility testing integration

---

**Total Test Cases**: 90+ comprehensive test cases covering all web elements and functionality of the e-commerce application.
