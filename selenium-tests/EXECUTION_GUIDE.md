# 🧪 Selenium Test Execution Guide

This guide provides comprehensive instructions for running the E-commerce Selenium test suite.

## 📋 Prerequisites

### Required Software
- **Java 17+**: For running the tests
- **Maven 3.6+**: For dependency management and test execution
- **Browser**: Chrome, Firefox, Edge, or Safari
- **Applications**: Frontend (port 3000) and Backend (port 8080) must be running

### Application Status Check
Before running tests, ensure both applications are running:

```bash
# Check frontend
curl http://localhost:3000

# Check backend
curl http://localhost:8080/api/actuator/health
```

## 🚀 Quick Start

### 1. Basic Test Execution
```bash
# Run all tests
mvn test

# Run with specific browser
mvn test -Dbrowser=chrome

# Run in headless mode
mvn test -Dheadless=true
```

### 2. Using Test Runner Scripts

#### Linux/Mac (Bash)
```bash
# Make script executable
chmod +x run-tests.sh

# Run all tests
./run-tests.sh

# Run smoke tests
./run-tests.sh -s smoke

# Run with Firefox in headless mode
./run-tests.sh -b firefox -h

# Clean and run regression tests
./run-tests.sh -c -s regression
```

#### Windows (Batch)
```cmd
# Run all tests
run-tests.bat

# Run smoke tests
run-tests.bat -s smoke

# Run with Edge browser
run-tests.bat -b edge

# Run in headless mode
run-tests.bat -h
```

## 🎯 Test Suites

### 1. Smoke Tests (Quick Validation)
**Purpose**: Quick validation of critical functionality
**Duration**: ~5-10 minutes
**Tests**: 7 key test cases

```bash
# Run smoke tests
mvn test -Dtest=HomePageTests#testHomePageLoads,HomePageTests#testHeaderElements,HomePageTests#testProductGridDisplay,LoginPageTests#testLoginPageLoads,LoginPageTests#testDemoAccountLogin,IntegrationTests#testBackendConnectivity,IntegrationTests#testEndToEndUserFlow
```

**Coverage**:
- ✅ Home page loads successfully
- ✅ Header elements are present
- ✅ Product grid displays correctly
- ✅ Login page loads
- ✅ Demo account login works
- ✅ Backend connectivity
- ✅ End-to-end user flow

### 2. Regression Tests (Complete Suite)
**Purpose**: Full test coverage of all functionality
**Duration**: ~30-45 minutes
**Tests**: 90+ comprehensive test cases

```bash
# Run complete regression suite
mvn test
```

**Coverage**:
- 🏠 **Home Page Tests** (20+ cases)
- 📝 **Registration Tests** (25+ cases)
- 🔐 **Login Tests** (25+ cases)
- 🔗 **Integration Tests** (20+ cases)

### 3. Individual Test Categories

#### Home Page Tests
```bash
mvn test -Dtest=HomePageTests
```
**Covers**: Product display, navigation, search, cart, footer, responsive design

#### Registration Tests
```bash
mvn test -Dtest=RegisterPageTests
```
**Covers**: Form validation, user registration, field validation, error handling

#### Login Tests
```bash
mvn test -Dtest=LoginPageTests
```
**Covers**: Authentication, form validation, session management, error handling

#### Integration Tests
```bash
mvn test -Dtest=IntegrationTests
```
**Covers**: API connectivity, end-to-end workflows, backend integration

## 🌐 Browser Support

### Supported Browsers
- **Chrome** (default)
- **Firefox**
- **Edge**
- **Safari**

### Browser-Specific Execution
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

### Headless Mode
```bash
# Run in headless mode (no browser window)
mvn test -Dheadless=true

# Combine browser and headless
mvn test -Dbrowser=chrome -Dheadless=true
```

## 📊 Test Execution Options

### 1. Parallel Execution
```bash
# Run tests in parallel (3 threads)
mvn test -Dparallel=methods -DthreadCount=3
```

### 2. Specific Test Methods
```bash
# Run specific test method
mvn test -Dtest=HomePageTests#testHomePageLoads

# Run multiple specific methods
mvn test -Dtest=HomePageTests#testHomePageLoads,HomePageTests#testHeaderElements
```

### 3. Test Groups
```bash
# Run tests by groups (if configured)
mvn test -Dgroups=smoke
mvn test -Dgroups=regression
```

## 📈 Reporting and Results

### 1. Test Reports
**Location**: `test-reports/`
**Format**: HTML reports with detailed results
**Features**:
- Test execution timeline
- Pass/fail statistics
- Screenshots for failed tests
- System information
- Browser and environment details

### 2. Screenshots
**Location**: `screenshots/`
**Naming**: `{testName}_{timestamp}.png`
**Content**:
- Automatic screenshots on test failures
- Element-specific screenshots
- Timestamped for easy identification

### 3. Surefire Reports
**Location**: `target/surefire-reports/`
**Format**: XML and text reports
**Content**:
- Test execution summary
- Individual test results
- Error details and stack traces

## 🔧 Advanced Configuration

### 1. Custom TestNG XML
```bash
# Run specific TestNG suite
mvn test -DsuiteXmlFile=src/test/resources/testng.xml
```

### 2. Maven Profiles
```bash
# Run with specific profile
mvn test -Pchrome
mvn test -Pfirefox
mvn test -Pheadless
```

### 3. System Properties
```bash
# Set custom properties
mvn test -DbaseUrl=http://localhost:3000 -DapiUrl=http://localhost:8080/api
```

## 🐛 Troubleshooting

### Common Issues and Solutions

#### 1. Browser Driver Issues
**Problem**: WebDriver not found or incompatible
**Solution**:
```bash
# Update WebDriverManager
mvn clean install
```

#### 2. Application Not Running
**Problem**: Tests fail with connection errors
**Solution**:
```bash
# Check application status
curl http://localhost:3000
curl http://localhost:8080/api/actuator/health

# Start applications if needed
# Frontend: python3 -m http.server 3000
# Backend: mvn spring-boot:run
```

#### 3. Test Timeouts
**Problem**: Tests fail with timeout errors
**Solution**:
```bash
# Increase timeout
mvn test -Dtimeout=30
```

#### 4. Memory Issues
**Problem**: OutOfMemoryError during test execution
**Solution**:
```bash
# Increase JVM memory
export MAVEN_OPTS="-Xmx2048m -Xms1024m"
mvn test
```

### Debug Mode
```bash
# Run with debug information
mvn test -Ddebug=true -X
```

## 📝 Best Practices

### 1. Test Execution Order
1. **Smoke Tests**: Quick validation
2. **Individual Categories**: Focused testing
3. **Regression Tests**: Complete validation

### 2. Environment Setup
1. **Clean State**: Start with fresh application state
2. **Data Preparation**: Ensure test data is available
3. **Browser Cleanup**: Clear browser cache and cookies

### 3. Test Data Management
1. **Unique Data**: Use timestamped email addresses
2. **Cleanup**: Remove test data after execution
3. **Isolation**: Tests should not depend on each other

### 4. Reporting
1. **Review Reports**: Check HTML reports for details
2. **Screenshots**: Review failure screenshots
3. **Logs**: Check console output for errors

## 🎯 Continuous Integration

### CI/CD Integration
```bash
# Clean install with tests
mvn clean install

# Run tests with specific profile
mvn test -Pci

# Generate reports
mvn surefire-report:report
```

### Jenkins Integration
```groovy
pipeline {
    agent any
    stages {
        stage('Test') {
            steps {
                sh 'mvn test -Dbrowser=chrome -Dheadless=true'
            }
        }
        stage('Report') {
            steps {
                publishHTML([
                    allowMissing: false,
                    alwaysLinkToLastBuild: true,
                    keepAll: true,
                    reportDir: 'test-reports',
                    reportFiles: 'index.html',
                    reportName: 'Test Report'
                ])
            }
        }
    }
}
```

## 📊 Performance Monitoring

### Test Execution Time
- **Smoke Tests**: 5-10 minutes
- **Individual Categories**: 10-15 minutes each
- **Full Regression**: 30-45 minutes

### Resource Usage
- **Memory**: 1-2GB recommended
- **CPU**: 2-4 cores recommended
- **Disk**: 500MB for reports and screenshots

## 🚀 Next Steps

### After Test Execution
1. **Review Reports**: Check HTML reports in `test-reports/`
2. **Analyze Failures**: Review screenshots and error messages
3. **Fix Issues**: Address any application or test issues
4. **Re-run Tests**: Execute failed tests after fixes
5. **Update Tests**: Modify tests if application changes

### Maintenance
1. **Regular Updates**: Keep browser drivers updated
2. **Test Review**: Periodically review and update test cases
3. **Data Cleanup**: Clean up old reports and screenshots
4. **Performance**: Monitor test execution performance

---

**Total Test Coverage**: 90+ comprehensive test cases covering all web elements and functionality of the e-commerce application.
