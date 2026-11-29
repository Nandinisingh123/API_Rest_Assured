# API Automation Framework

A Java REST API automation framework built with Maven, Rest Assured, TestNG, and Allure Reports.

The framework tests the public Restful Booker API: https://restful-booker.herokuapp.com

## Technologies Used

- Java 17
- Apache Maven
- REST Assured 5.5.6
- TestNG 7.11.0
- Jackson Databind
- Allure TestNG
- Allure Maven Plugin
- Surefire Plugin

## Project Structure

```text
api-rest-assured/
├── src/
│   └── test/
│       └── java/
│           └── com/nandini/api/tests/
│               ├── BookingTest.java
│               ├── GetBookingTest.java
│               ├── PostBooking.java
│               ├── PutBooking.java
│               ├── PatchBooking.java
│               └── DeleteBooking.java
├── target/
│   ├── allure-results/
│   └── allure-report/
├── pom.xml
└── README.md
```

## Test Coverage

| Test | HTTP Method | Operation |
|---|---|---|
| BookingTest | GET | Retrieves a booking |
| GetBookingTest | GET | Retrieves a booking and validates response fields |
| PostBooking | POST | Creates a new booking |
| PutBooking | PUT | Updates an existing booking |
| PatchBooking | PATCH | Partially updates a booking |
| DeleteBooking | DELETE | Deletes a booking |

Delete, PUT, and PATCH operations use Basic Authentication:

```text
Username: admin
Password: password123
```

## Prerequisites

Install the following tools:

- Java JDK 17
- Apache Maven 3.9 or later
- Git
- VS Code or IntelliJ IDEA

Verify the installations:

```powershell
java -version
mvn -version
git --version
```

## Setup

Clone the repository:

```powershell
git clone <repository-url>
cd api-rest-assured
```

Install dependencies and compile the project:

```powershell
mvn clean install
```

## Running Tests

Run the complete TestNG suite:

```powershell
mvn test
```

Run tests without cleaning previous build files:

```powershell
mvn test
```

Run a specific test class:

```powershell
mvn -Dtest=BookingTest test
mvn -Dtest=PostBooking test
mvn -Dtest=PutBooking test
mvn -Dtest=PatchBooking test
mvn -Dtest=DeleteBooking test
```

Run multiple test classes:

```powershell
mvn -Dtest=BookingTest,GetBookingTest,PostBooking test
```

## Allure Reports

Generate Allure result files:

```powershell
mvn clean test
```

Allure JSON result files are stored in:

```text
target/allure-results
```

Generate the Allure HTML report:

```powershell
mvn allure:report
```

Open the generated report:

```text
target/allure-report/index.html
```

Start Allure as a local web server:

```powershell
mvn allure:serve
```

The Allure report displays test status, duration, class and method details, test steps, logs, and failure details.

## Framework Configuration

The main configuration is available in `pom.xml`:

- Java compiler level: 17
- REST Assured dependency
- TestNG dependency
- Jackson dependency
- Allure TestNG adapter
- Allure REST Assured adapter
- Maven Surefire plugin
- Allure Maven report plugin

Allure results are configured using:

```xml
<allure.results.directory>${project.build.directory}/allure-results</allure.results.directory>
```

## Recommended Git Ignore Files

Before pushing the project to GitHub, create a `.gitignore` file containing:

```gitignore
target/
.allure/
.idea/
.vscode/
*.iml
*.class
```

Do not commit generated reports or Maven build output. Commit source code and `pom.xml` instead.

## Push the Project to GitHub

From the project directory:

```powershell
git init
git add .
git commit -m "Initial commit: REST API automation framework"
git branch -M main
git remote add origin <your-github-repository-url>
git push -u origin main
```

If an existing remote repository is already configured:

```powershell
git remote -v
git push -u origin main
```

## Example API Requests

### Create Booking

```http
POST /booking
Content-Type: application/json
Accept: application/json
```

### Update Booking

```http
PUT /booking/1435
Authorization: Basic admin:password123
Content-Type: application/json
Accept: application/json
```

### Partially Update Booking

```http
PATCH /booking/5
Authorization: Basic admin:password123
Content-Type: application/json
Accept: application/json
```

### Delete Booking

```http
DELETE /booking/5
Authorization: Basic admin:password123
```

## Known Considerations

- Restful Booker is an external public test API, so test data and booking IDs may change.
- Network connectivity and service availability can affect test execution.
- Authentication values and booking IDs can require maintenance when the API resets.
- Tests should be rerun if an external booking resource has been modified or deleted.

## Author

Nandini Singh
