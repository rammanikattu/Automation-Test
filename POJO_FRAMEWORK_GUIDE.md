# POJO Framework Guide

This guide explains the POJO (Plain Old Java Object) classes in your Rest Assured framework and how to use them effectively.

## 🎯 **What are POJOs?**

POJOs are Java objects that represent JSON responses from APIs. They provide:
- **Type Safety**: Compile-time checking of API data
- **Code Completion**: IDE support for object properties
- **Readability**: Clear, self-documenting code
- **Validation**: Built-in validation methods

## 📋 **Available POJO Classes**

### **Core Models**
- ✅ **`User.java`** - Main user entity with name, email, job fields
- ✅ **`Address.java`** - User address with street, city, geo coordinates
- ✅ **`Geo.java`** - Geographical coordinates (lat, lng)
- ✅ **`Company.java`** - User company information
- ✅ **`Post.java`** - Blog post or user post entity

### **Response Models**
- ✅ **`ApiResponse.java`** - Generic response wrapper with data and status
- ✅ **`ErrorResponse.java`** - Error response with code and message
- ✅ **`LoginResponse.java`** - Authentication response (legacy)
- ✅ **`UserListResponse.java`** - Paginated user list response
- ✅ **`Support.java`** - Support information for API

## 🚀 **Usage Examples**

### **Basic User Operations**
```java
// Create a user
User user = User.builder()
    .name("John Doe")
    .email("john@example.com")
    .job("Software Engineer")
    .build();

// Validate user data
if (user.getEmail() != null && user.getEmail().contains("@")) {
    // Valid email
}

// Check if user has address
if (user.getAddress() != null && user.getAddress().getCity() != null) {
    // User has city information
}
```

### **Address and Geo Operations**
```java
// Create address with geo coordinates
Address address = Address.builder()
    .street("123 Main St")
    .city("New York")
    .zipcode("10001")
    .geo(Geo.builder()
        .lat("40.7128")
        .lng("-74.0060")
        .build())
    .build();

// Check if user is in specific city
if ("New York".equals(address.getCity())) {
    // User is in New York
}
```

### **Company Information**
```java
// Create company object
Company company = Company.builder()
    .name("Tech Corp")
    .catchPhrase("Innovating tomorrow")
    .bs("synergize scalable solutions")
    .build();

// Get company description
String description = String.format("%s - %s", 
    company.getName(), 
    company.getCatchPhrase());
```

### **Post Operations**
```java
// Create a post
Post post = Post.builder()
    .userId(1)
    .title("My First Post")
    .body("This is the content of my post")
    .build();

// Check post ownership
if (post.belongsToUser(1)) {
    // Post belongs to user 1
}

// Get post summary
String summary = post.getSummary();
// Returns: "My First Post" or "This is the content of m..."
```

### **Generic Response Handling**
```java
// Generic API response
ApiResponse<User> response = ApiResponse.<User>builder()
    .data(user)
    .status("success")
    .code(200)
    .build();

// Check response success
if (response.isSuccess()) {
    User userData = response.getData();
}

// Error response
ErrorResponse error = ErrorResponse.builder()
    .code(404)
    .error("Not Found")
    .message("User not found")
    .path("/users/999")
    .build();

// Check error type
if (error.isClientError()) {
    // Handle client error (4xx)
} else if (error.isServerError()) {
    // Handle server error (5xx)
}
```

## 🔧 **Integration with JSONPlaceholder**

### **User Response Mapping**
```java
// JSONPlaceholder user response maps to User POJO
{
    "id": 1,
    "name": "Leanne Graham",
    "email": "Sincere@april.biz",
    "address": {
        "street": "Kulas Light",
        "suite": "Apt. 556",
        "city": "Gwenborough",
        "zipcode": "92998-3874",
        "geo": {
            "lat": "-37.3159",
            "lng": "81.1496"
        }
    },
    "company": {
        "name": "Romaguera-Crona",
        "catchPhrase": "Multi-layered client-server neural-net",
        "bs": "harness real-time e-markets"
    }
}
```

### **Post Response Mapping**
```java
// JSONPlaceholder post response maps to Post POJO
{
    "userId": 1,
    "id": 1,
    "title": "sunt aut facere repellat provident occaecati excepturi optio reprehenderit",
    "body": "quia et suscipit\nsuscipit recusandae consequuntur expedita et cum\nreprehenderit molestiae ut ut quas totam\nofficiis earum voluptates voluptates dolorum qui"
}
```

## 🎯 **Benefits of POJO Framework**

### **1. Type Safety**
- **Compile-time checking** prevents runtime errors
- **IDE support** with code completion
- **Refactoring safety** when API changes

### **2. Code Readability**
- **Self-documenting** object structure
- **Business logic** in POJO methods
- **Clear separation** of data and behavior

### **3. Maintenance**
- **Centralized models** for all API responses
- **Easy updates** when API changes
- **Consistent validation** across tests

### **4. Testing Support**
- **Easy mocking** of API responses
- **Validation methods** built into POJOs
- **Serialization/deserialization** handled automatically

## 📋 **Best Practices**

### **1. Use Builder Pattern**
```java
// Good: Using builder
User user = User.builder()
    .name("John Doe")
    .email("john@example.com")
    .build();

// Avoid: Direct field setting
User user = new User();
user.setName("John Doe");
user.setEmail("john@example.com");
```

### **2. Add Validation Methods**
```java
// Good: Business logic in POJO
public boolean isValidEmail() {
    return email != null && email.matches("^[A-Za-z0-9+_.-]+@(.+)$");
}

// Good: Helper methods
public String getDisplayName() {
    return name != null ? name : "Unknown User";
}
```

### **3. Handle Nulls Gracefully**
```java
// Good: Null-safe operations
public String getFullAddress() {
    if (address == null) return "No address";
    return String.format("%s, %s", address.getStreet(), address.getCity());
}

// Good: Default values
@Data
@Builder
public class User {
    @JsonProperty("name")
    private String name = "Unknown";
}
```

## 🎊 **Summary**

Your framework now includes a **comprehensive POJO system** that:
- ✅ **Maps JSONPlaceholder responses** to Java objects
- ✅ **Provides type safety** and compile-time checking
- ✅ **Includes business logic** and validation methods
- ✅ **Supports easy testing** and mocking
- ✅ **Follows Java best practices** with Lombok annotations

**Your team now has a robust, type-safe way to work with API responses!** 🎉
