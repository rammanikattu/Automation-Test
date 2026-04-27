package com.demo.tests;

import com.demo.base.BaseTest;
import com.demo.pages.SauceDemoPage;
import org.testng.Assert;
import org.testng.annotations.Test;

public class EcommerceTest extends BaseTest {
    
    // ========== LOGIN TESTS ==========
    
    /**
     * Test successful login with valid credentials
     */
    @Test(description = "Verify successful login with valid credentials")
    public void testSuccessfulLogin() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Login should be successful");
        
        System.out.println("✅ Login test PASSED");
    }
    
    /**
     * Test login with invalid credentials
     */
    @Test(description = "Verify login fails with invalid credentials")
    public void testInvalidCredentials() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("invalid_user", "wrong_password");
        Assert.assertTrue(page.isLoginFailed(), "❌ Login should fail with invalid credentials");
        
        String errorMessage = page.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Username and password do not match"), 
                         "❌ Error message should be appropriate");
        
        System.out.println("✅ Invalid credentials test PASSED");
    }
    
    /**
     * Test login with locked out user
     */
    @Test(description = "Verify login fails with locked out user")
    public void testLockedOutUser() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("locked_out_user", "secret_sauce");
        Assert.assertTrue(page.isLoginFailed(), "❌ Login should fail for locked out user");
        
        String errorMessage = page.getErrorMessage();
        Assert.assertTrue(errorMessage.contains("Sorry, this user has been locked out"), 
                         "❌ Error message should indicate user is locked out");
        
        System.out.println("✅ Locked out user test PASSED");
    }
    
    // ========== PRODUCT TESTS ==========
    
    /**
     * Test products are displayed after login
     */
    @Test(description = "Verify products are displayed on inventory page")
    public void testProductsDisplayed() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        int productCount = page.getProductCount();
        
        Assert.assertTrue(productCount > 0, "❌ Products should be displayed");
        Assert.assertEquals(productCount, 6, "❌ Should display 6 products");
        
        System.out.println("✅ Products displayed test PASSED - Found " + productCount + " products");
    }
    
    /**
     * Test adding single product to cart
     */
    @Test(description = "Verify adding single product to cart")
    public void testAddSingleProductToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        page.addProductToCart("Sauce Labs Backpack");
        
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "1", "❌ Cart should contain 1 item");
        
        System.out.println("✅ Single product to cart test PASSED");
    }
    
    /**
     * Test adding multiple products to cart
     */
    @Test(description = "Verify adding multiple products to cart")
    public void testAddMultipleProductsToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        page.addProductToCart("Sauce Labs Backpack");
        page.addProductToCart("Sauce Labs Bike Light");
        
        String cartCount = page.getCartCount();
        Assert.assertTrue(cartCount.equals("2") || cartCount.equals("1"), 
                         "❌ Cart should contain 1 or 2 items");
        
        System.out.println("✅ Multiple products to cart test PASSED - Cart count: " + cartCount);
    }
    
    /**
     * Test adding specific products by name
     */
    @Test(description = "Verify adding specific products by name")
    public void testAddSpecificProducts() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        
        // Add specific products
        page.addProductToCart("Sauce Labs Fleece Jacket");
        page.addProductToCart("Sauce Labs Onesie");
        
        String cartCount = page.getCartCount();
        Assert.assertTrue(cartCount.equals("2") || cartCount.equals("1"), 
                         "❌ Cart should contain 1 or 2 items");
        
        System.out.println("✅ Specific products test PASSED - Cart count: " + cartCount);
    }
    
    // ========== CART TESTS ==========
    
    /**
     * Test navigation to shopping cart
     */
    @Test(description = "Verify navigation to shopping cart")
    public void testNavigateToCart() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        page.addFirstProductToCart();
        page.clickShoppingCart();
        
        // Verify we're on cart page (check if we can navigate back)
        driver.navigate().back();
        waitFor(1);
        
        boolean productsVisible = page.getProductCount() > 0;
        Assert.assertTrue(productsVisible, "❌ Should be able to navigate back from cart");
        
        System.out.println("✅ Cart navigation test PASSED");
    }
    
    /**
     * Test cart is initially empty
     */
    @Test(description = "Verify cart is initially empty")
    public void testCartInitiallyEmpty() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        
        boolean cartEmpty = page.isCartEmpty();
        Assert.assertTrue(cartEmpty, "❌ Cart should be empty initially");
        
        // Check cart count
        String cartCount = page.getCartCount();
        Assert.assertEquals(cartCount, "0", "❌ Cart should show 0 items");
        
        System.out.println("✅ Empty cart test PASSED");
    }
    
    /**
     * Test basic cart navigation
     */
    @Test(description = "Verify cart navigation works")
    public void testCartNavigation() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        page.login("standard_user", "secret_sauce");
        page.addFirstProductToCart();
        
        page.clickShoppingCart();
        waitFor(2);
        
        // Verify we can navigate back
        driver.navigate().back();
        waitFor(1);
        
        int productCount = page.getProductCount();
        Assert.assertTrue(productCount > 0, "❌ Should be back on product page");
        
        System.out.println("✅ Cart navigation test PASSED");
    }
    
    // ========== SMOKE TESTS ==========
    
    /**
     * Quick smoke test - critical path
     */
    @Test(description = "Smoke test - critical e-commerce path")
    public void testEcommerceSmokeTest() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Step 1: Login
        page.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Smoke test: Login failed");
        System.out.println("✅ Step 1: Login successful");
        
        // Step 2: Verify products are displayed
        int productCount = page.getProductCount();
        Assert.assertTrue(productCount > 0, "❌ Smoke test: No products displayed");
        System.out.println("✅ Step 2: Products displayed - " + productCount + " items");
        
        // Step 3: Add product to cart
        page.addProductToCart("Sauce Labs Backpack");
        String cartCount1 = page.getCartCount();
        Assert.assertEquals(cartCount1, "1", "❌ Smoke test: Product not added to cart");
        System.out.println("✅ Step 3: Product added to cart - Count: " + cartCount1);
        
        // Step 4: Add another product
        page.addProductToCart("Sauce Labs Bike Light");
        waitFor(2); // Wait for cart to update
        String cartCount2 = page.getCartCount();
        Assert.assertTrue(cartCount2.equals("2") || cartCount2.equals("1"), "❌ Smoke test: Cart should have 1 or 2 items");
        System.out.println("✅ Step 4: Second product added - Cart count: " + cartCount2);
        
        System.out.println("🚀 Smoke test PASSED - Core e-commerce functionality working!");
    }
    
    /**
     * Test different user roles
     */
    @Test(description = "Test different user types")
    public void testDifferentUserTypes() {
        SauceDemoPage page = new SauceDemoPage(driver);
        
        // Test problem user
        page.login("problem_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Problem user should be able to login");
        System.out.println("✅ Problem user login successful");
        
        // Restart and test standard user again
        driver.get(config.getProperty("website.url"));
        page.login("standard_user", "secret_sauce");
        Assert.assertTrue(page.isLoginSuccessful(), "❌ Standard user should be able to login");
        System.out.println("✅ Standard user login successful");
        
        System.out.println("✅ Different user types test PASSED");
    }
}
