@echo off
REM E-commerce Selenium Test Runner Script for Windows
REM This script helps run the test suite with different configurations

echo 🛒 E-commerce Selenium Test Suite Runner
echo ======================================

REM Default values
set BROWSER=chrome
set HEADLESS=false
set TEST_SUITE=all
set CLEAN=false

REM Parse command line arguments
:parse_args
if "%1"=="" goto :run_tests
if "%1"=="-b" (
    set BROWSER=%2
    shift
    shift
    goto :parse_args
)
if "%1"=="--browser" (
    set BROWSER=%2
    shift
    shift
    goto :parse_args
)
if "%1"=="-h" (
    set HEADLESS=true
    shift
    goto :parse_args
)
if "%1"=="--headless" (
    set HEADLESS=true
    shift
    goto :parse_args
)
if "%1"=="-s" (
    set TEST_SUITE=%2
    shift
    shift
    goto :parse_args
)
if "%1"=="--suite" (
    set TEST_SUITE=%2
    shift
    shift
    goto :parse_args
)
if "%1"=="-c" (
    set CLEAN=true
    shift
    goto :parse_args
)
if "%1"=="--clean" (
    set CLEAN=true
    shift
    goto :parse_args
)
if "%1"=="--help" (
    echo Usage: %0 [OPTIONS]
    echo Options:
    echo   -b, --browser BROWSER    Set browser (chrome, firefox, edge, safari)
    echo   -h, --headless          Run in headless mode
    echo   -s, --suite SUITE       Set test suite (all, smoke, regression, home, register, login, integration)
    echo   -c, --clean             Clean before running
    echo   --help                  Show this help message
    exit /b 0
)
echo Unknown option: %1
echo Use --help for usage information
exit /b 1

:run_tests
echo Configuration:
echo   Browser: %BROWSER%
echo   Headless: %HEADLESS%
echo   Test Suite: %TEST_SUITE%
echo   Clean: %CLEAN%
echo.

REM Check if applications are running
echo 🔍 Checking application status...

REM Check frontend
curl -s http://localhost:3000 >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Frontend is running on http://localhost:3000
) else (
    echo ❌ Frontend is not running on http://localhost:3000
    echo Please start the frontend application first
    exit /b 1
)

REM Check backend
curl -s http://localhost:8080/api/actuator/health >nul 2>&1
if %errorlevel% equ 0 (
    echo ✅ Backend is running on http://localhost:8080
) else (
    echo ❌ Backend is not running on http://localhost:8080
    echo Please start the backend application first
    exit /b 1
)

echo.

REM Clean if requested
if "%CLEAN%"=="true" (
    echo 🧹 Cleaning previous test results...
    mvn clean
    echo.
)

REM Run tests based on suite
echo 🚀 Starting test execution...
echo.

if "%TEST_SUITE%"=="all" (
    echo Running complete test suite...
    mvn test -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="smoke" (
    echo Running smoke tests...
    mvn test -Dtest=HomePageTests#testHomePageLoads,HomePageTests#testHeaderElements,HomePageTests#testProductGridDisplay,LoginPageTests#testLoginPageLoads,LoginPageTests#testDemoAccountLogin,IntegrationTests#testBackendConnectivity,IntegrationTests#testEndToEndUserFlow -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="regression" (
    echo Running regression tests...
    mvn test -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="home" (
    echo Running home page tests...
    mvn test -Dtest=HomePageTests -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="register" (
    echo Running registration tests...
    mvn test -Dtest=RegisterPageTests -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="login" (
    echo Running login tests...
    mvn test -Dtest=LoginPageTests -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else if "%TEST_SUITE%"=="integration" (
    echo Running integration tests...
    mvn test -Dtest=IntegrationTests -Dbrowser=%BROWSER% -Dheadless=%HEADLESS%
) else (
    echo ❌ Unknown test suite: %TEST_SUITE%
    echo Available suites: all, smoke, regression, home, register, login, integration
    exit /b 1
)

REM Check test results
set TEST_RESULT=%errorlevel%

echo.
echo 📊 Test execution completed!

if %TEST_RESULT% equ 0 (
    echo ✅ All tests passed successfully!
) else (
    echo ❌ Some tests failed. Check the reports for details.
)

echo.
echo 📁 Test artifacts:
echo   Reports: test-reports/
echo   Screenshots: screenshots/
echo   Logs: target/surefire-reports/

echo.
echo 🎯 Next steps:
echo   1. Review test reports in test-reports/ directory
echo   2. Check screenshots for failed tests in screenshots/ directory
echo   3. Fix any issues and re-run tests

exit /b %TEST_RESULT%
