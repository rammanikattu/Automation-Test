# CRUD Operations Guide

## 🎯 **User CRUD Operations**

Your framework now includes **standardized CRUD operations** for User entity with the `UserCRUD` POJO class.

### 📋 **Available Operations**

#### **1. Create User (POST)**
```java
// Create user with required fields
UserCRUD newUser = UserCRUD.create(
    "John Doe",           // name
    "john@example.com",    // email  
    "Software Engineer"     // job
);

// Get POST data for API request
Map<String, Object> postData = newUser.getPostData();
// postData = {"name":"John Doe","email":"john@example.com","username":"john.doe"}
```

#### **2. Read User (GET)**
```java
// Read user with all fields
UserCRUD existingUser = UserCRUD.read(
    1,                    // id
    "John Doe",             // name
    "john@example.com",       // email
    "john.doe",             // username
    "+1-555-1234",        // phone
    "johndoe.com",          // website
    address,               // Address object
    company                // Company object
);

// Get query parameters for API request
Map<String, Object> queryParams = existingUser.getQueryParams();
// queryParams = {"id":"1","name":"John Doe","email":"john@example.com"}
```

#### **3. Update User (PUT/PATCH)**
```java
// Update user with new data
UserCRUD updatedUser = UserCRUD.update(
    1,                      // existing id
    "Jane Doe",              // new name
    "jane@example.com",       // new email
    "Product Manager"         // new job
);

// Get PUT/PATCH data for API request
Map<String, Object> putData = updatedUser.getPutData();
// putData = {"name":"Jane Doe","email":"jane@example.com"}
```

#### **4. Delete User (DELETE)**
```java
// Delete user with id
UserCRUD deletedUser = UserCRUD.delete(1);
// deletedUser = {"id":1,"name":"User to be deleted","email":"deleted@example.com"}
```

### 🎯 **JSONPlaceholder API Integration**

#### **POST (Create)**
```bash
# Endpoint: POST /users
# Request Body: {"name":"John Doe","email":"john@example.com","username":"john.doe"}
# Response: {"id":1,"name":"John Doe","email":"john@example.com","username":"john.doe"}
```

#### **GET (Read)**
```bash
# Endpoint: GET /users/1
# Request: No body, query params: id=1
# Response: {"id":1,"name":"John Doe","email":"john@example.com","username":"john.doe"}
```

#### **PUT/PATCH (Update)**
```bash
# Endpoint: PUT /users/1
# Request Body: {"name":"Jane Doe","email":"jane@example.com"}
# Response: {"id":1,"name":"Jane Doe","email":"jane@example.com","username":"jane.doe"}
```

#### **DELETE (Delete)**
```bash
# Endpoint: DELETE /users/1
# Request: No body
# Response: {} (empty response)
```

### 🚀 **Usage in Tests**

#### **Create User Test**
```java
@Test
public void testCreateUser() {
    // Create user using CRUD POJO
    UserCRUD newUser = UserCRUD.create("Test User", "test@example.com", "Tester");
    
    // Send POST request
    Response response = userApiClient.createUser(newUser.getPostData());
    
    // Validate response
    Assert.assertEquals(201, response.getStatusCode());
    
    // Extract created user
    User createdUser = response.extract().as(User.class);
    Assert.assertEquals("Test User", createdUser.getName());
}
```

#### **Update User Test**
```java
@Test
public void testUpdateUser() {
    // Update user using CRUD POJO
    UserCRUD updatedUser = UserCRUD.update(1, "Updated User", "updated@example.com", "Senior Tester");
    
    // Send PUT request
    Response response = userApiClient.updateUser(1, updatedUser.getPutData());
    
    // Validate response
    Assert.assertEquals(200, response.getStatusCode());
    
    // Extract updated user
    User updatedUserResponse = response.extract().as(User.class);
    Assert.assertEquals("Updated User", updatedUserResponse.getName());
}
```

#### **Delete User Test**
```java
@Test
public void testDeleteUser() {
    // Delete user using CRUD POJO
    UserCRUD deletedUser = UserCRUD.delete(1);
    
    // Send DELETE request
    Response response = userApiClient.deleteUser(1);
    
    // Validate response
    Assert.assertEquals(200, response.getStatusCode());
}
```

### 🎯 **Benefits of CRUD POJO**

#### **1. Standardization**
- **Consistent interface** for all CRUD operations
- **Predictable method names** (create, read, update, delete)
- **Uniform data structure** across operations

#### **2. Type Safety**
- **Compile-time checking** of all operation data
- **IDE auto-completion** for all methods and properties
- **Refactoring safety** with encapsulated operations

#### **3. API Integration**
- **Ready-to-use data** for different HTTP methods
- **Automatic serialization** to JSON format
- **Query parameter handling** for GET requests

#### **4. Testing Support**
- **Easy test data creation** with builder pattern
- **Validation methods** built into POJO
- **Business logic** encapsulation

### 📋 **Method Summary**

| Operation | Method | HTTP Method | Request Data | Response |
|-----------|--------|--------------|-------------|----------|
| Create    | `create()` | POST | `getPostData()` | User object |
| Read      | `read()`  | GET  | `getQueryParams()` | User object |
| Update    | `update()` | PUT/PATCH | `getPutData()` | User object |
| Delete    | `delete()` | DELETE | None | Empty response |

### 🎊 **Ready for Production**

Your framework now provides:
- **🏗️ Complete CRUD operations** for User entity
- **🔄 JSONPlaceholder integration** with proper data mapping
- **🛡️ Type-safe operations** with compile-time checking
- **📋 Standardized interface** for consistent development

**Start using the UserCRUD POJO for all your User operations!** 🎉
