@echo off
echo Installing Allure CLI...
powershell -ExecutionPolicy Bypass -Scope Process -File "npm.ps1" -Command "npm install -g allure-commandline"

echo Generating Allure report...
mvn clean test

echo Starting Allure server...
allure serve target/allure-results

pause
