# Product Catalog API

[![Java](https://img.shields.io/badge/Java-21-orange.svg)](https://www.oracle.com/java/)
[![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.2.5-brightgreen.svg)](https://spring.io/projects/spring-boot)
[![Maven](https://img.shields.io/badge/Maven-3.8+-blue.svg)](https://maven.apache.org/)
[![License](https://img.shields.io/badge/License-Apache%202.0-blue.svg)](https://www.apache.org/licenses/LICENSE-2.0)

A RESTful API service for managing and querying product catalogs. This service provides endpoints for searching, retrieving, and comparing products with comprehensive error handling and API documentation. This API was developed following a multi layer design.

![Diagram](./products-api-diagram.png)

## 📋 Table of Contents

- [Features](#-features)
- [Tech Stack](#-tech-stack)
- [Prerequisites](#-prerequisites)
- [Getting Started](#-getting-started)
- [API Documentation](#-api-documentation)
- [Project Structure](#-project-structure)
- [Configuration](#-configuration)
- [Testing](#-testing)
- [Error Handling](#-error-handling)
- [Logging](#-logging)

## ✨ Features

- **Product Management**: Retrieve individual products or filter by multiple IDs
- **Product Comparison**: Compare multiple products side-by-side
- **Health Check**: Monitor service availability and status
- **OpenAPI Documentation**: Interactive API documentation with Swagger UI
- **RFC 7807 Error Handling**: Standardized error responses
- **Comprehensive Logging**: Structured logging with SLF4J and Lombok
- **H2 In-Memory Database**: Fast development and testing
- **JaCoCo Code Coverage**: Integrated test coverage reporting

## 🛠 Tech Stack

### Core Framework
- **Java 21** - Latest LTS version with modern language features
- **Spring Boot 3.2.5** - Production-ready application framework
- **Spring Data JPA** - Data access abstraction
- **Hibernate 6.4.4** - ORM implementation

### Database
- **H2 Database** - In-memory database for development and testing

### Documentation
- **SpringDoc OpenAPI 2.3.0** - OpenAPI 3.0 specification and Swagger UI

### Utilities
- **Lombok** - Reduce boilerplate code
- **Jackson** - JSON serialization/deserialization

### Testing
- **JUnit 5** - Unit testing framework
- **Mockito** - Mocking framework
- **Spring Boot Test** - Integration testing support
- **AssertJ** - Fluent assertions
- **JaCoCo** - Code coverage analysis

## 📦 Prerequisites

Before you begin, ensure you have the following installed:

- **Java 21** or higher ([Download](https://www.oracle.com/java/technologies/downloads/#java21))
- **Maven 3.8+** ([Download](https://maven.apache.org/download.cgi))
- **Git** ([Download](https://git-scm.com/downloads))

Verify your installation:

```bash
java -version
mvn -version
git --version
```

## 🚀 Getting Started

### 1. Clone the Repository

```bash
git clone https://git-rba.hackerrank.com/git/3a0b44af-dc67-477e-b243-33a7fbaa749a-v2.git
cd 3a0b44af-dc67-477e-b243-33a7fbaa749a-v2
```

### 2. Build the Project

```bash
mvn clean install
```

### 3. Run the Application

```bash
mvn spring-boot:run
```

The application will start on `http://localhost:8080`

### 4. Verify the Application

Check the health endpoint:

```bash
curl http://localhost:8080/status
```

Expected response:
```json
{
  "status": "active"
}
```

## 📚 API Documentation

### Swagger UI

Once the application is running, access the interactive API documentation:

**Swagger UI**: [http://localhost:8080/swagger-ui/index.html](http://localhost:8080/swagger-ui/index.html)

**OpenAPI JSON**: [http://localhost:8080/v3/api-docs](http://localhost:8080/v3/api-docs)

### Available Endpoints

#### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/products` | Get all products or filter by IDs |
| GET | `/products/{id}` | Get a specific product by ID |
| GET | `/products/compare` | Compare multiple products |

**Note on /compare**: This endpoint is currently implemented to retrieve product details, serving as a placeholder for future comparison logic. Future comparison algorithms can be added here without affecting the standard /products endpoint.

#### Health

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/status` | Check service health |


## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/hackerrank/productcatalog/
│   │   ├── config/          # Configuration classes
│   │   │   ├── DataLoader.java
│   │   │   └── OpenApiConfig.java
│   │   ├── controller/      # REST controllers
│   │   │   ├── ProductController.java
│   │   │   └── StatusController.java
│   │   ├── dto/             # Data Transfer Objects
│   │   │   ├── ErrorDTO.java
│   │   │   └── ProductResponseDTO.java
│   │   ├── exception/       # Exception handling
│   │   │   ├── BusinessException.java
│   │   │   ├── GlobalExceptionHandler.java
│   │   │   └── ProductNotFoundException.java
│   │   ├── model/           # JPA entities
│   │   │   └── Product.java
│   │   ├── repository/      # Data repositories
│   │   │   └── ProductRepository.java
│   │   ├── service/         # Business logic
│   │   │   └── ProductService.java
│   │   ├── util/            # Utility classes
│   │   │   └── MapToJsonConverter.java
│   │   └── Application.java # Main application class
│   └── resources/
│       └── application.yml  # Application configuration
└── test/
    └── java/com/hackerrank/productcatalog/
        ├── controller/      # Controller tests
        ├── service/         # Service tests
        └── fixtures/        # Test data fixtures
```

## ⚙️ Configuration

### Application Configuration

The application is configured via `application.yml`:

## 🧪 Testing

### Run All Tests

```bash
mvn test
```

### Run Specific Test Class

```bash
mvn test -Dtest=ProductControllerTest
```

### Generate Code Coverage Report

```bash
mvn clean test jacoco:report
```

The API counts with a >80% coverage for critical components.

View the coverage report at: `target/site/jacoco/index.html`

### Test Structure

- **Unit Tests**: Test individual components in isolation
- **Controller Tests**: Test REST endpoints with MockMvc

## 🚨 Error Handling

The API follows RFC 7807 Problem Details for HTTP APIs standard for error responses.

### Error Response Structure

```json
{
  "type": "URI identifying the problem type",
  "title": "Short, human-readable summary",
  "status": 404,
  "detail": "Detailed explanation of the error",
  "instance": "URI of the specific occurrence",
  "timestamp": "ISO 8601 timestamp",
  "errors": {}
}
```

### HTTP Status Codes

| Status Code | Description |
|-------------|-------------|
| 200 | Success |
| 400 | Bad Request - Invalid input |
| 404 | Not Found - Resource doesn't exist |
| 500 | Internal Server Error |

## 📝 Logging

The application uses SLF4J with Logback for logging.

### Log Levels

- **ERROR**: Error events that might still allow the application to continue
- **WARN**: Potentially harmful situations
- **INFO**: Informational messages highlighting application progress
- **DEBUG**: Detailed information for debugging

### Log Format

```
2025-12-22 23:14:49 [http-nio-8080-exec-1] [req-123] INFO  c.h.p.controller.ProductController - Received request to get product with id: 1
```

## Next steps

- [ ] Authentication
- [ ] Develop complete CRUD endpoints
- [ ] Pagination and Sorting
- [ ] Database persistence 
- [ ] Integration Testing
- [ ] Deploy to a containerized enviroment (Docker)
- [ ] Implement API Versioning strategy (URI-based) to ensure backward compatibility

## 👤 Author

**Sofia Peloc**
- Email: sofiacpeloc@gmail.com
- GitHub: [@sofiacpeloc](https://github.com/sofiacpeloc)

**Built with ❤️ using Spring Boot**
