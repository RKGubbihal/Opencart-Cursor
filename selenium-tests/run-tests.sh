#!/bin/bash

# E-commerce Selenium Test Runner Script
# This script helps run the test suite with different configurations

echo "🛒 E-commerce Selenium Test Suite Runner"
echo "======================================"

# Default values
BROWSER="chrome"
HEADLESS="false"
TEST_SUITE="all"
CLEAN="false"

# Parse command line arguments
while [[ $# -gt 0 ]]; do
    case $1 in
        -b|--browser)
            BROWSER="$2"
            shift 2
            ;;
        -h|--headless)
            HEADLESS="true"
            shift
            ;;
        -s|--suite)
            TEST_SUITE="$2"
            shift 2
            ;;
        -c|--clean)
            CLEAN="true"
            shift
            ;;
        --help)
            echo "Usage: $0 [OPTIONS]"
            echo "Options:"
            echo "  -b, --browser BROWSER    Set browser (chrome, firefox, edge, safari)"
            echo "  -h, --headless          Run in headless mode"
            echo "  -s, --suite SUITE       Set test suite (all, smoke, regression, home, register, login, integration)"
            echo "  -c, --clean             Clean before running"
            echo "  --help                  Show this help message"
            exit 0
            ;;
        *)
            echo "Unknown option: $1"
            echo "Use --help for usage information"
            exit 1
            ;;
    esac
done

echo "Configuration:"
echo "  Browser: $BROWSER"
echo "  Headless: $HEADLESS"
echo "  Test Suite: $TEST_SUITE"
echo "  Clean: $CLEAN"
echo ""

# Check if applications are running
echo "🔍 Checking application status..."

# Check frontend
if curl -s http://localhost:3000 > /dev/null; then
    echo "✅ Frontend is running on http://localhost:3000"
else
    echo "❌ Frontend is not running on http://localhost:3000"
    echo "Please start the frontend application first"
    exit 1
fi

# Check backend
if curl -s http://localhost:8080/api/actuator/health > /dev/null; then
    echo "✅ Backend is running on http://localhost:8080"
else
    echo "❌ Backend is not running on http://localhost:8080"
    echo "Please start the backend application first"
    exit 1
fi

echo ""

# Clean if requested
if [ "$CLEAN" = "true" ]; then
    echo "🧹 Cleaning previous test results..."
    mvn clean
    echo ""
fi

# Run tests based on suite
echo "🚀 Starting test execution..."
echo ""

case $TEST_SUITE in
    "all")
        echo "Running complete test suite..."
        mvn test -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "smoke")
        echo "Running smoke tests..."
        mvn test -Dtest=HomePageTests#testHomePageLoads,HomePageTests#testHeaderElements,HomePageTests#testProductGridDisplay,LoginPageTests#testLoginPageLoads,LoginPageTests#testDemoAccountLogin,IntegrationTests#testBackendConnectivity,IntegrationTests#testEndToEndUserFlow -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "regression")
        echo "Running regression tests..."
        mvn test -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "home")
        echo "Running home page tests..."
        mvn test -Dtest=HomePageTests -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "register")
        echo "Running registration tests..."
        mvn test -Dtest=RegisterPageTests -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "login")
        echo "Running login tests..."
        mvn test -Dtest=LoginPageTests -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    "integration")
        echo "Running integration tests..."
        mvn test -Dtest=IntegrationTests -Dbrowser=$BROWSER -Dheadless=$HEADLESS
        ;;
    *)
        echo "❌ Unknown test suite: $TEST_SUITE"
        echo "Available suites: all, smoke, regression, home, register, login, integration"
        exit 1
        ;;
esac

# Check test results
TEST_RESULT=$?

echo ""
echo "📊 Test execution completed!"

if [ $TEST_RESULT -eq 0 ]; then
    echo "✅ All tests passed successfully!"
else
    echo "❌ Some tests failed. Check the reports for details."
fi

echo ""
echo "📁 Test artifacts:"
echo "  Reports: test-reports/"
echo "  Screenshots: screenshots/"
echo "  Logs: target/surefire-reports/"

echo ""
echo "🎯 Next steps:"
echo "  1. Review test reports in test-reports/ directory"
echo "  2. Check screenshots for failed tests in screenshots/ directory"
echo "  3. Fix any issues and re-run tests"

exit $TEST_RESULT
