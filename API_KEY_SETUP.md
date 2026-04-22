# API Key Setup for ReqRes.in

## Required Steps

The ReqRes.in API now requires an API key for all requests. Follow these steps:

### 1. Get Your Free API Key

1. Visit: https://app.reqres.in/api-keys
2. Sign up or login to your account
3. Generate a new API key (free tier is sufficient for testing)

### 2. Update the Configuration

Replace the placeholder in `ApiConfig.java`:

```java
public static final String API_KEY = "YOUR_ACTUAL_API_KEY_HERE";
```

### 3. Alternative: Use Environment Variable

For better security, you can use environment variables:

```java
public static final String API_KEY = System.getenv("REQRES_API_KEY") != null 
    ? System.getenv("REQRES_API_KEY") 
    : "YOUR_API_KEY_HERE";
```

Then set the environment variable:
```bash
export REQRES_API_KEY=your_actual_api_key
```

### 4. Test the Configuration

Run a simple test to verify:
```bash
mvn test -Dtest=UserApiTests#testGetAllUsers
```

## API Key Header

The framework automatically adds the `x-api-key` header to all requests through the `BaseApiClient` class.

## Troubleshooting

- **401 Errors**: Check that your API key is correctly set
- **Missing Key**: Ensure you've replaced the placeholder value
- **Invalid Key**: Generate a new key from the dashboard

## Documentation

Full API documentation: https://reqres.in/docs
API key management: https://app.reqres.in/api-keys
