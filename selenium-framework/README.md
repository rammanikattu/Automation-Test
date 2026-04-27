# 🛒 E-commerce Selenium Framework

A simple, beginner-friendly Selenium WebDriver framework for e-commerce UI automation using Java and TestNG.

## 🎯 Purpose

This framework is designed specifically for e-commerce website automation, focusing on:
- **Simplicity** - Easy to understand for beginners
- **Clarity** - Clean, readable code with helpful comments
- **Functionality** - Core e-commerce test scenarios
- **Maintainability** - Well-structured page object model

## 🏗️ Project Structure

```
selenium-framework/
├── 📄 pom.xml                    # Maven dependencies (3 only!)
├── 📄 testng.xml                  # Test suite configuration
├── 📄 config.properties           # Website & browser settings
├── 📄 README.md                   # This file
└── src/
    ├── main/
    │   ├── java/com/demo/
    │   │   ├── base/
    │   │   │   └── BaseTest.java     # Test setup & teardown
    │   │   └── pages/
    │   │       └── SauceDemoPage.java # Page object for Sauce Demo
    │   └── resources/
    │       └── config.properties      # Configuration file
    └── test/
        └── java/com/demo/tests/
            └── EcommerceTest.java     # All test cases
```

## 🛠️ Dependencies

Only 3 essential dependencies:

- **Selenium WebDriver** (4.15.0) - Browser automation
- **WebDriverManager** (5.5.3) - Automatic driver setup
- **TestNG** (7.8.0) - Test framework

## 🚀 Quick Start

### Prerequisites
- Java 11 or higher
- Maven 3.6 or higher
- Chrome browser

### Setup & Run

1. **Clone/Download the project**
2. **Navigate to project directory**
   ```bash
   cd selenium-framework
   ```

3. **Run tests with Maven**
   ```bash
   # Run all tests
   mvn test
   
   # Run specific test categories
   mvn test -Dtest="Login Tests"
   mvn test -Dtest="Product Tests"
   mvn test -Dtest="Cart Tests"
   mvn test -Dtest="Smoke Tests"
   
   # Run single test
   mvn test -Dtest=EcommerceTest#testEcommerceSmokeTest
   ```

## 🧪 Test Cases

### 🔐 Login Tests (3)
- ✅ Valid user login
- ❌ Invalid credentials
- 🔒 Locked out user

### 📦 Product Tests (4)
- 📋 Products display verification
- 🛒 Add single product to cart
- 🛒 Add multiple products to cart
- 🎯 Add specific products by name

### 🛒 Cart Tests (3)
- 🛍️ Navigate to shopping cart
- 📭 Empty cart verification
- 🔄 Cart navigation

### 🚀 Smoke Tests (2)
- 🔥 End-to-end e-commerce flow
- 👥 Different user types

## ⚙️ Configuration

Edit `src/main/resources/config.properties`:

```properties
# E-commerce Website Configuration
website.url=https://www.saucedemo.com/
website.name=Sauce Demo

# Browser Configuration
browser=chrome
implicit.wait=10
explicit.wait=30
```

## 📱 Website Under Test

**Sauce Demo** - Demo e-commerce website
- URL: https://www.saucedemo.com/
- Username: `standard_user`
- Password: `secret_sauce`

## 🎓 Learning Points for Beginners

### 1. **Page Object Model (POM)**
- Clean separation between test logic and page interactions
- Reusable page methods
- Easy maintenance

### 2. **TestNG Annotations**
- `@BeforeMethod` - Test setup
- `@AfterMethod` - Test cleanup
- `@Test` - Test method

### 3. **WebDriver Commands**
- Element locating strategies
- User interactions (click, sendKeys)
- Navigation commands

### 4. **Wait Strategies**
- Implicit waits
- Explicit waits
- Thread.sleep (when necessary)

### 5. **Assertions**
- Test verification points
- Error messages for debugging

## 🔧 Customization

### Adding New Tests
1. Open `EcommerceTest.java`
2. Add new test method with `@Test` annotation
3. Use `SauceDemoPage` methods for interactions
4. Add assertions for verification

### Adding New Pages
1. Create new page class in `src/main/java/com/demo/pages/`
2. Define locators and methods
3. Use in test classes

### Changing Website
1. Update `config.properties` with new URL
2. Create new page class for the website
3. Update test methods accordingly

## 🐛 Troubleshooting

### Common Issues

1. **Element Not Found**
   - Check if page is fully loaded
   - Verify locators are correct
   - Add explicit waits

2. **Test Failures**
   - Check console output for error messages
   - Verify test data is correct
   - Check browser compatibility

3. **Maven Issues**
   - Run `mvn clean install` to rebuild
   - Check Java version compatibility
   - Verify internet connection

## 📊 Test Reports

TestNG generates HTML reports in:
```
target/surefire-reports/index.html
```

## 🤝 Contributing

This framework is designed for learning and demonstration. Feel free to:
- Add new test cases
- Improve existing code
- Fix bugs
- Add documentation

## 📞 Support

For questions or issues:
1. Check the console output for error messages
2. Verify configuration settings
3. Review test methods for correct usage

---

**Happy Testing! 🚀**
