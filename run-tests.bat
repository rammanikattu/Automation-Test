@echo off
cd /d "c:\Users\RamanjaneyuluManikat\Rest assure demo"
echo Running AuthenticationTests...
mvn test -Dtest=AuthenticationTests
pause
