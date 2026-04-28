# REST Assured API Automation Framework

A comprehensive REST API testing framework built with Java, REST Assured, and TestNG, designed to test the Dummy REST API.

## ⚡ Recent Updates (IMPORTANT)

### ✅ Issues Fixed
1. **Tests now properly fail on HTTP error codes (429, 500, etc.)**
   - Previously: Tests passed even when API returned 429 (Rate Limited)
   - Now: AssertionError thrown on non-200 status codes
   
2. **Enhanced assertion validation**
   - All test methods include proper status code assertions
   - Content type validation (JSON)
   - Response body validation
   
3. **Better error messages**
   - Clear indication when API is rate-limited (429)
   - Specific error messages for different failure types

### 📚 Documentation
- **ISSUE_RESOLUTION.md** - Detailed explanation of fixes
- **FIX_GUIDE.md** - Step-by-step fix instructions
- **QUICK_EXECUTION_GUIDE.md** - Fast execution and troubleshooting

### 🔄 How to Activate Fixes
1. Reload Maven dependencies in IDE
2. Rebuild project
3. Run tests - they will now fail correctly on API errors

**See [ISSUE_RESOLUTION.md](ISSUE_RESOLUTION.md) for complete details**

---

## 📋 Project Structure

```
API_Automation/
├── src/
│   ├── main/
│   │   └── java/org/restassured/
│   │       ├── client/
│   │       │   └── APIClient.java          # API client for all endpoints
│   │       ├── config/
│   │       │   └── APIRequestBuilder.java  # Builder pattern for requests
│   │       ├── models/
│   │       │   ├── ApiResponse.java        # Response wrapper model
│   │       │   └── Employee.java           # Employee data model
│   │       ├── utils/
│   │       │   └── AssertionUtils.java     # Assertion and validation utilities
│   │       └── tests/
│   │           └── Main.java               # Main entry point
│   └── test/
│       └── java/org/restassured/
│           ├── base/
│           │   └── BaseAPITest.java        # Base test class
│           └── tests/
│               ├── EmployeeAPITest.java            # Basic API tests
│               └── EmployeeAPIAdvancedTest.java    # Advanced tests with data-driven approach
├── pom.xml                                  # Maven configuration
├── testng.xml                              # TestNG configuration
└── README.md                               # This file
```

## 🏗️ Design Patterns Used

### 1. **Builder Pattern**
- **Location**: `APIRequestBuilder.java`
- **Purpose**: Provides fluent API for constructing requests with flexible configuration
- **Benefits**: Clean, readable request building with method chaining

### 2. **Factory/Client Pattern**
- **Location**: `APIClient.java`
- **Purpose**: Centralized endpoint management and HTTP method abstraction
- **Benefits**: Single point of modification for endpoints, easy maintenance

### 3. **Template Method Pattern**
- **Location**: `BaseAPITest.java`
- **Purpose**: Common setup/teardown for all tests
- **Benefits**: DRY principle, consistent test initialization

### 4. **POJO (Plain Old Java Object) Pattern**
- **Location**: `Employee.java`, `ApiResponse.java`
- **Purpose**: Map JSON responses to Java objects
- **Benefits**: Type-safe data handling, easy serialization/deserialization

## 🔧 Technology Stack

- **Language**: Java 17
- **Testing Framework**: TestNG 7.12.0
- **API Testing**: REST Assured 6.0.0
- **Build Tool**: Maven
- **JSON Processing**: Jackson 2.15.2
- **Validation**: JSON Schema Validator 6.0.0

## 📦 Dependencies

```xml
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>rest-assured</artifactId>
    <version>6.0.0</version>
</dependency>
<dependency>
    <groupId>org.testng</groupId>
    <artifactId>testng</artifactId>
    <version>7.12.0</version>
</dependency>
<dependency>
    <groupId>io.rest-assured</groupId>
    <artifactId>json-schema-validator</artifactId>
    <version>6.0.0</version>
</dependency>
<dependency>
    <groupId>com.fasterxml.jackson.core</groupId>
    <artifactId>jackson-databind</artifactId>
    <version>2.15.2</version>
</dependency>
```

## 🚀 Getting Started

### Prerequisites
- Java 17+
- Maven 3.6+
- Internet connection for API calls

### Installation

1. **Clone the repository**
   ```bash
   git clone <repository-url>
   cd API_Automation
   ```

2. **Install dependencies**
   ```bash
   mvn clean install
   ```

3. **Run tests**
   ```bash
   mvn test
   ```

4. **Run specific test class**
   ```bash
   mvn test -Dtest=EmployeeAPITest
   ```

5. **Run using TestNG XML**
   ```bash
   mvn test -DsuiteXmlFile=testng.xml
   ```

## 📖 Framework Components

### APIClient.java
Provides endpoints for:
- **GET** `/employees` - Get all employees
- **GET** `/employee/{id}` - Get employee by ID
- **POST** `/create` - Create new employee
- **PUT** `/update/{id}` - Update employee
- **DELETE** `/delete/{id}` - Delete employee
- Generic GET, POST, PUT, DELETE methods

### APIRequestBuilder.java
Fluent builder for request construction:
```java
RequestSpecification request = new APIRequestBuilder()
    .baseUri(BASE_URI)
    .basePath(BASE_PATH)
    .contentType(ContentType.JSON)
    .pathParam("id", employeeId)
    .build();
```

### AssertionUtils.java
Assertion methods:
- `assertStatusCode(response, expectedCode)`
- `assertResponseSuccess(response)`
- `assertResponseMessage(response, message)`
- `assertResponseContainsKey(response, key)`
- `assertResponseValue(response, jsonPath, expectedValue)`
- `assertContentType(response, contentType)`
- `assertResponseTime(response, maxTime)`
- `printResponseDetails(response)`

## 📝 Test Examples

### Basic Employee Test
```java
@Test(description = "Test get all employees")
public void testGetAllEmployees() {
    Response response = apiClient.getAllEmployees();
    
    AssertionUtils.assertStatusCode(response, 200);
    AssertionUtils.assertResponseSuccess(response);
    AssertionUtils.assertResponseContainsKey(response, "data");
}
```

### Data-Driven Test
```java
@DataProvider(name = "employeeTestData")
public Object[][] employeeTestData() {
    return new Object[][] {
        {"Alice Smith", 55000, 28},
        {"Bob Johnson", 65000, 35},
    };
}

@Test(dataProvider = "employeeTestData")
public void testCreateEmployee(String name, int salary, int age) {
    Employee employee = new Employee(name, salary, age);
    Response response = apiClient.createEmployee(employee);
    
    AssertionUtils.assertStatusCode(response, 200);
}
```

## 🧪 Available Tests

### MainTest.java (Basic CRUD Operations with Proper Assertions)
1. `testGetAllEmployees()` - Retrieve all employees ✓ Asserts 200, JSON, data exists
2. `testGetEmployeeById()` - Get specific employee ✓ Asserts 200, JSON, ID matches
3. `testCreateEmployee()` - Create new employee ✓ Asserts 200, JSON, ID generated
4. `testUpdateEmployee()` - Update existing employee ✓ Asserts 200, JSON
5. `testDeleteEmployee()` - Delete employee ✓ Asserts 200, JSON

**Key Features**: 
- Each test includes status code assertions
- Content type validation for all responses
- Response structure validation
- Tests FAIL on 429 (Rate Limited) or other error codes

### EmployeeAPIAdvancedTest.java (Advanced Testing Scenarios)
1. `testResponseContentTypeHeader()` - Content type and header validation
2. `testGetEmployeeResponseStructure()` - Response field validation
3. `testEmployeeAgeValidation()` - Age constraint testing
4. `testResponseBodyIsJSON()` - JSON format validation

**Key Features**:
- Data-driven testing approach
- Multiple assertion types
- Edge case handling
- Response structure validation

## 🛠️ Extending the Framework

### Adding New Endpoints

1. **Add method in APIClient.java**
```java
public Response getEmployeesByDepartment(String department) {
    RequestSpecification request = new APIRequestBuilder()
        .baseUri(BASE_URI)
        .basePath(BASE_PATH)
        .queryParam("department", department)
        .build();
    
    return request.get("/employees/department");
}
```

2. **Create test in appropriate test class**
```java
@Test
public void testGetEmployeesByDepartment() {
    Response response = apiClient.getEmployeesByDepartment("IT");
    AssertionUtils.assertStatusCode(response, 200);
}
```

### Adding Custom Assertions

Add to `AssertionUtils.java`:
```java
public static void assertEmployeeSalaryRange(Response response, int minSalary, int maxSalary) {
    int salary = response.jsonPath().getInt("data.employee_salary");
    assert salary >= minSalary && salary <= maxSalary :
        "Salary not within range: " + salary;
}
```

## 📊 Test Report Generation

Generate HTML reports:
```bash
mvn test -DsuiteXmlFile=testng.xml
# Reports available in: target/surefire-reports/
```

## 🔐 Best Practices Implemented

✅ **Separation of Concerns** - Client, models, and tests are separate
✅ **DRY Principle** - No code repetition, centralized utilities
✅ **Builder Pattern** - Fluent API for request construction
✅ **Data-Driven Testing** - Using DataProviders for multiple test scenarios
✅ **Descriptive Assertions** - Clear error messages
✅ **Logging** - Detailed test output for debugging
✅ **Configuration Management** - Centralized constants and settings
✅ **Error Handling** - Comprehensive response validation

## 🐛 Troubleshooting

### Maven Build Issues
```bash
mvn clean install -DskipTests
mvn dependency:resolve
```

### Test Execution Issues
```bash
# Clear cache
mvn clean

# Run with verbose output
mvn test -X

# Run single test
mvn test -Dtest=EmployeeAPITest#testGetAllEmployees
```

## 📞 API Base URL

**Base URL**: `https://dummy.restapiexample.com`
**Base Path**: `/api/v1`

## 📄 License

This project is licensed under the MIT License.

## 👥 Author

Created as a comprehensive REST API automation framework example.

---

**Happy Testing! 🎉**

