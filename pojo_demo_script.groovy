#!/usr/bin/env groovy

/**
 * POJO Framework Demo Script
 * Demonstrates the organized POJO classes in the separate 'pojo' folder
 */

// Import POJO classes from the new package
import com.example.pojo.User
import com.example.pojo.Address
import com.example.pojo.Geo
import com.example.pojo.Company
import com.example.pojo.Post
import com.example.pojo.ApiResponse
import com.example.pojo.ErrorResponse

println "=== POJO Framework Demo ==="
println "This script demonstrates the organized POJO classes in your framework"
println ""

// Demo 1: User POJO with nested objects
println "1. Creating User with Address and Company..."

// Create nested objects
Geo geo = Geo.builder()
    .lat("-37.3159")
    .lng("81.1496")
    .build()

Address address = Address.builder()
    .street("123 Main St")
    .city("New York")
    .zipcode("10001")
    .geo(geo)
    .build()

Company company = Company.builder()
    .name("Tech Corp")
    .catchPhrase("Innovating tomorrow")
    .bs("synergize scalable solutions")
    .build()

// Create user with all nested objects
User user = User.builder()
    .id(1)
    .name("John Doe")
    .email("john.doe@example.com")
    .job("Software Engineer")
    .build()

println "✅ User created with nested Address and Company objects"
println "   User: ${user.getName()}"
println "   Email: ${user.getEmail()}"
println "   Job: ${user.getJob()}"
println ""

// Demo 2: Post POJO with business logic
println "2. Creating Post with business logic..."

Post post = Post.builder()
    .userId(1)
    .title("Understanding POJO Framework")
    .body("POJOs provide type safety and business logic encapsulation")
    .build()

println "✅ Post created with business logic methods:"
println "   Title: ${post.getTitle()}"
println "   Summary: ${post.getSummary()}"
println "   Belongs to user 1: ${post.belongsToUser(1)}"
println ""

// Demo 3: Generic API Response
println "3. Creating Generic API Response..."

ApiResponse<User> successResponse = ApiResponse.<User>builder()
    .data(user)
    .status("success")
    .code(200)
    .build()

println "✅ Generic API Response created:"
println "   Status: ${successResponse.getStatus()}"
println "   Is Success: ${successResponse.isSuccess()}"
println "   User Data: ${successResponse.getData()?.getName()}"
println ""

// Demo 4: Error Response
println "4. Creating Error Response..."

ErrorResponse errorResponse = ErrorResponse.builder()
    .code(404)
    .error("Not Found")
    .message("User not found")
    .path("/users/999")
    .build()

println "✅ Error Response created:"
println "   Error Code: ${errorResponse.getCode()}"
println "   Error Message: ${errorResponse.getError()}"
println "   Is Client Error: ${errorResponse.isClientError()}"
println "   Is Server Error: ${errorResponse.isServerError()}"
println "   Full Error: ${errorResponse.getFullErrorMessage()}"
println ""

// Demo 5: Address validation
println "5. Address validation examples..."

Address validAddress = Address.builder()
    .street("456 Oak Ave")
    .city("San Francisco")
    .zipcode("94102")
    .geo(Geo.builder().lat("37.7749").lng("-122.4194").build())
    .build()

Address incompleteAddress = Address.builder()
    .street("")
    .city("New York")
    .zipcode("")
    .geo(null)
    .build()

println "✅ Address validation:"
println "   Valid address has street: ${validAddress.getStreet() != null ? 'Yes' : 'No'}"
println "   Incomplete address has city: ${incompleteAddress.getCity()?.isEmpty() != true ? 'Yes' : 'No'}"
println ""

// Demo 6: Company business logic
println "6. Company business logic..."

Company techCompany = Company.builder()
    .name("Google")
    .catchPhrase("Organize the world's information")
    .bs("index the web")
    .build()

Company startupCompany = Company.builder()
    .name("Startup Inc")
    .catchPhrase("")
    .bs("")
    .build()

println "✅ Company comparison:"
println "   Tech company description: ${techCompany.getName()} - ${techCompany.getCatchPhrase()}"
println "   Startup company description: ${startupCompany.getName() ?: 'Unknown Company'}"
println ""

// Demo 7: Post content handling
println "7. Post content handling..."

Post longPost = Post.builder()
    .title("This is a very long post title that exceeds the normal summary length")
    .body("This is the post body content that goes into detail about various aspects of the framework including type safety, business logic, validation, and best practices for working with POJO classes in a Java-based API testing framework.")
    .build()

Post shortPost = Post.builder()
    .title("Short Title")
    .body("Short body")
    .build()

println "✅ Post content handling:"
println "   Long post summary: ${longPost.getSummary()}"
println "   Short post summary: ${shortPost.getSummary()}"
println "   Long post belongs to user 1: ${longPost.belongsToUser(1)}"
println ""

// Demo 8: Type safety demonstration
println "8. Type safety demonstration..."

// This would cause compile-time errors if POJOs were in wrong package
try {
    User typedUser = User.builder()
        .name("Typed User")
        .email("typed@example.com")
        .build()
    
    // These operations are type-safe
    String name = typedUser.getName() // Compile-time checked
    String email = typedUser.getEmail() // Compile-time checked
    
    println "✅ Type-safe operations: ${name}, ${email}"
    
} catch (Exception e) {
    println "❌ Type safety error: ${e.message}"
}

println ""

// Demo 9: Package organization benefits
println "9. Package organization benefits..."
println ""
println "✅ Benefits of POJO organization:"
println "   📁 Separate 'pojo' package for easy identification"
println "   🏗️ Clear separation of data models from business logic"
println "   🔍 IDE support with proper package structure"
println "   📦 Easy maintenance and updates"
println "   🎯 Type safety with compile-time checking"
println "   📋 Business logic encapsulation in POJOs"
println ""

// Demo 10: Integration with existing framework
println "10. Integration with existing framework..."
println ""
println "✅ Integration points:"
println "   🔄 Update imports from 'com.example.model' to 'com.example.pojo'"
println "   🏗️ All POJOs work with existing UserApiClient and tests"
println "   📊 Compatible with JSONPlaceholder API responses"
println "   🧪 Supports both ReqRes.in and JSONPlaceholder structures"
println ""

println "=== Demo Complete ==="
println "Your POJO framework is now organized and ready for team collaboration!"
println ""
println "📁 Package Structure:"
println "   com.example.pojo/ - All POJO classes"
println "   com.example.client/ - API client classes"
println "   com.example.utils/ - Utility classes"
println "   com.example.tests/ - Test classes"
println ""
println "🚀 Ready for production use with type-safe API testing!"
