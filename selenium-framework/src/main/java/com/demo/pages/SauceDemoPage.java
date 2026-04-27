package com.demo.pages;

import org.openqa.selenium.By;
import org.openqa.selenium.WebDriver;
import org.openqa.selenium.WebElement;
import org.openqa.selenium.support.ui.ExpectedConditions;
import org.openqa.selenium.support.ui.WebDriverWait;

import java.time.Duration;
import java.util.List;

public class SauceDemoPage {
    
    private WebDriver driver;
    private WebDriverWait wait;
    
    // Locators
    private By usernameField = By.id("user-name");
    private By passwordField = By.id("password");
    private By loginButton = By.id("login-button");
    private By productTitle = By.className("app_logo");
    private By productName = By.className("inventory_item_name");
    private By addToCartButton = By.xpath("//button[contains(text(),'Add to cart')]");
    private By removeFromCartButton = By.xpath("//button[contains(text(),'Remove')]");
    private By shoppingCart = By.className("shopping_cart_link");
    private By cartBadge = By.className("shopping_cart_badge");
    private By checkoutButton = By.id("checkout");
    private By firstNameField = By.id("first-name");
    private By lastNameField = By.id("last-name");
    private By postalCodeField = By.id("postal-code");
    private By continueButton = By.id("continue");
    private By finishButton = By.id("finish");
    private By completeHeader = By.className("complete-header");
    private By errorMessage = By.className("error-message-container");
    
    public SauceDemoPage(WebDriver driver) {
        this.driver = driver;
        this.wait = new WebDriverWait(driver, Duration.ofSeconds(30));
    }
    
    // Login methods
    public void login(String username, String password) {
        System.out.println("? Entered username: " + username);
        driver.findElement(usernameField).sendKeys(username);
        
        System.out.println("? Entered password");
        driver.findElement(passwordField).sendKeys(password);
        
        System.out.println("? Clicked login button");
        driver.findElement(loginButton).click();
    }
    
    public boolean isLoginSuccessful() {
        try {
            wait.until(ExpectedConditions.visibilityOfElementLocated(productTitle));
            return driver.findElement(productTitle).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public boolean isLoginFailed() {
        try {
            return driver.findElement(errorMessage).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public String getErrorMessage() {
        try {
            return driver.findElement(errorMessage).getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    // Product methods
    public int getProductCount() {
        try {
            List<WebElement> products = driver.findElements(productName);
            return products.size();
        } catch (Exception e) {
            return 0;
        }
    }
    
    public boolean isProductDisplayed(String productName) {
        try {
            String xpath = "//div[text()='" + productName + "']";
            WebElement product = driver.findElement(By.xpath(xpath));
            return product.isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    public void addProductToCart(String productName) {
        try {
            String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button";
            WebElement addButton = driver.findElement(By.xpath(xpath));
            
            System.out.println("? Added product to cart: " + productName);
            addButton.click();
            
            // Wait for button text to change
            waitFor(1);
        } catch (Exception e) {
            System.err.println("❌ Failed to add product to cart: " + productName);
        }
    }
    
    public void addFirstProductToCart() {
        try {
            List<WebElement> addButtons = driver.findElements(addToCartButton);
            if (!addButtons.isEmpty()) {
                System.out.println("? Added first product to cart");
                addButtons.get(0).click();
                waitFor(1);
            }
        } catch (Exception e) {
            System.err.println("❌ Failed to add first product to cart");
        }
    }
    
    public void removeProductFromCart(String productName) {
        try {
            String xpath = "//div[text()='" + productName + "']/ancestor::div[@class='inventory_item']//button";
            WebElement removeButton = driver.findElement(By.xpath(xpath));
            
            System.out.println("? Removed product from cart: " + productName);
            removeButton.click();
            waitFor(1);
        } catch (Exception e) {
            System.err.println("❌ Failed to remove product from cart: " + productName);
        }
    }
    
    // Cart methods
    public void clickShoppingCart() {
        try {
            System.out.println("?? Clicked shopping cart");
            driver.findElement(shoppingCart).click();
        } catch (Exception e) {
            System.err.println("❌ Failed to click shopping cart");
        }
    }
    
    public String getCartCount() {
        try {
            WebElement badge = driver.findElement(cartBadge);
            return badge.getText();
        } catch (Exception e) {
            return "0";
        }
    }
    
    public boolean isCartEmpty() {
        String count = getCartCount();
        return count.equals("0");
    }
    
    // Checkout methods
    public void clickCheckout() {
        try {
            System.out.println("? Clicked checkout button");
            driver.findElement(checkoutButton).click();
        } catch (Exception e) {
            System.err.println("❌ Failed to click checkout button");
        }
    }
    
    public void fillCheckoutInfo(String firstName, String lastName, String postalCode) {
        try {
            System.out.println("? Filled checkout information");
            driver.findElement(firstNameField).sendKeys(firstName);
            driver.findElement(lastNameField).sendKeys(lastName);
            driver.findElement(postalCodeField).sendKeys(postalCode);
        } catch (Exception e) {
            System.err.println("❌ Failed to fill checkout information");
        }
    }
    
    public void clickContinue() {
        try {
            System.out.println("? Clicked continue button");
            driver.findElement(continueButton).click();
        } catch (Exception e) {
            System.err.println("❌ Failed to click continue button");
        }
    }
    
    public void clickFinish() {
        try {
            System.out.println("? Clicked finish button");
            driver.findElement(finishButton).click();
        } catch (Exception e) {
            System.err.println("❌ Failed to click finish button");
        }
    }
    
    public String getCompletionMessage() {
        try {
            return driver.findElement(completeHeader).getText();
        } catch (Exception e) {
            return "";
        }
    }
    
    // Utility methods
    public boolean isElementDisplayed(By locator) {
        try {
            return driver.findElement(locator).isDisplayed();
        } catch (Exception e) {
            return false;
        }
    }
    
    private void waitFor(int seconds) {
        try {
            Thread.sleep(seconds * 1000);
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
        }
    }
}
