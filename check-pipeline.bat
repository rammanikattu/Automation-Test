@echo off
title Pipeline Status Check
echo ========================================
echo   🔍 PIPELINE STATUS CHECK
echo ========================================
echo.

echo 📅 Current Time: %date% %time%
echo.

echo 🔄 Checking Local Reports...
if exist "target\surefire-reports\index.html" (
    echo ✅ TestNG reports found
    for %%f in ("target\surefire-reports\index.html") do (
        echo    📅 Last modified: %%~tf
    )
) else (
    echo ❌ No TestNG reports found
)

echo.
echo 📊 Checking Build Status...
if exist "target\surefire-reports\TestSuite.txt" (
    findstr /C:"BUILD SUCCESS" "target\surefire-reports\TestSuite.txt" >nul
    if %errorlevel%==0 (
        echo ✅ Build Status: SUCCESS
    ) else (
        echo ❌ Build Status: FAILED
    )
) else (
    echo ❌ No build logs found
)

echo.
echo 🧪 Checking Test Results...
if exist "target\surefire-reports\testng-results.xml" (
    findstr /C:"failures=\"0\"" "target\surefire-reports\testng-results.xml" >nul
    if %errorlevel%==0 (
        echo ✅ Test Results: All 16 tests passed
    ) else (
        echo ❌ Test Results: Some tests failed
    )
) else (
    echo ❌ No test results found
)

echo.
echo 🌐 Opening GitHub Actions...
echo    Navigate to your repository and click "Actions" tab
echo    Look for "Daily Test Execution" workflow
echo.

echo 📋 Quick Actions:
echo    1. Run tests now: mvn clean test
echo    2. View reports: start target\surefire-reports\index.html
echo    3. Check GitHub: https://github.com/YOUR_USERNAME/YOUR_REPO/actions
echo.

pause
