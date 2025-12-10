# Lab 7: REST API with Validation and Exception Handling

This project demonstrates RESTful web services implementation using Spring Boot with Jakarta Validation, comprehensive exception handling, and Aspect-Oriented Programming (AOP) for cross-cutting concerns.

## Features

### REST API Endpoints
- **GET** `/api/cartoons` - Retrieve all cartoons (200 OK)
- **GET** `/api/cartoons/appeared/{year}` - Find cartoons by year (200 OK)
- **GET** `/api/cartoons/{id}` - Find cartoon by ID (200 OK, 404 if not found)
- **POST** `/api/cartoons` - Create a new cartoon (201 CREATED, 400 if validation fails, 409 if duplicate)
- **PATCH** `/api/cartoons` - Update studio for a cartoon by ID (204 NO CONTENT, 400 if validation fails, 404 if not found)
- **DELETE** `/api/cartoons/{id}` - Delete cartoon by ID (204 NO CONTENT, 404 if not found)
- **DELETE** `/api/cartoons/appeared/{year}` - Delete all cartoons by year (204 NO CONTENT)

### Key Technologies
- Spring Boot 3.5.5
- Spring Web (REST Controllers)
- Jakarta Validation (Bean Validation)
- Spring AOP (Aspect-Oriented Programming)
- Spring JDBC (Data Access)
- H2 Database (In-memory)
- OpenAPI/Swagger (API Documentation)
- Lombok (Reduces boilerplate code)

### Architecture Layers
- **Controller Layer**: REST endpoints with proper HTTP status codes
- **Service Layer**: Business logic and transaction management
- **Repository Layer**: Data access using Spring JDBC
- **DTO Layer**: Data Transfer Objects to hide database structure
- **AOP Layer**: Cross-cutting concerns (logging, transaction monitoring)

### AOP Implementation
The project includes AOP aspects for:
- Logging method executions (`@Before`, `@After`, `@AfterReturning`)
- Exception handling (`@AfterThrowing`)
- Transaction monitoring (`@After` for `@Transactional` methods)

### Exception Handling
- Centralized exception handling using `@RestControllerAdvice`
- **CartoonNotFoundException** - 404 NOT FOUND (when cartoon ID doesn't exist)
- **MethodArgumentNotValidException** - 400 BAD REQUEST (when validation fails)
- **HttpMessageNotReadableException** - 400 BAD REQUEST (when JSON is malformed)
- **AlreadyExists** - 409 CONFLICT (when duplicate cartoon title is detected)
- All error responses include message and timestamp

### API Documentation
- Swagger UI available at: `http://localhost:8080/swagger-ui/index.html`
- OpenAPI specification for interactive API testing

## Running the Application

1. Ensure Java 24 is installed
2. Run the application:
   ```bash
   mvn spring-boot:run
   ```
3. Access Swagger UI at: `http://localhost:8080/swagger-ui/index.html`
4. Test endpoints using Postman or Swagger UI

## Project Structure

```
src/main/java/ie/spring/heroes/
├── controller/
│   ├── CartoonController.java       # REST endpoints
│   └── GlobalExceptionHandler.java  # Centralized exception handling
├── service/
│   ├── CartoonService.java          # Service interface
│   ├── CartoonServiceImpl.java      # Service implementation
│   └── CartoonNotFoundException.java # Custom exception
├── daos/
│   ├── CartoonRepository.java       # Repository interface
│   ├── CartoonRepositoryImpl.java   # Repository implementation
│   └── entities/
│       └── Cartoon.java             # Entity class
├── dtos/
│   ├── CartoonDTO.java              # Data Transfer Object
│   ├── CreateCartoonDTO.java       # DTO for POST requests (with validation)
│   └── UpdateStudioDTO.java        # DTO for PATCH requests (with validation)
└── aspects/
    └── Aspects.java                # AOP aspects for logging
```

## Database

- H2 in-memory database
- Schema and sample data loaded automatically on startup
- Cartoons table with fields: cartoon_id, title, creator, year_appeared, genre, studio

## Dependencies

- `spring-boot-starter-web` - Web and REST support
- `spring-boot-starter-validation` - Jakarta Bean Validation
- `spring-boot-starter-aop` - Aspect-Oriented Programming
- `spring-boot-starter-data-jdbc` - JDBC support
- `springdoc-openapi-starter-webmvc-ui` - Swagger/OpenAPI documentation
- `commons-lang3` - Apache Commons Lang (security fix)
- `lombok` - Reduces boilerplate code
- `h2` - In-memory database

## Lab 7 Learning Outcomes

- ✅ Understanding the difference between PATCH, PUT and POST
- ✅ Creating PATCH method for partial updates
- ✅ Creating POST method for resource creation
- ✅ Jakarta Validation with `@Valid` annotation
- ✅ Validation constraints (`@NotEmpty`, `@NotNull`)
- ✅ Comprehensive exception handling for validation errors
- ✅ Handling duplicate resource conflicts (409 CONFLICT)
- ✅ Handling malformed JSON requests (400 BAD REQUEST)

## Best Practices Implemented

- ✅ Resource-based REST endpoints
- ✅ Appropriate HTTP status codes (200, 201, 204, 400, 404, 409)
- ✅ DTOs to hide database structure
- ✅ Jakarta Validation for request body validation
- ✅ Centralized exception handling with `@RestControllerAdvice`
- ✅ AOP for cross-cutting concerns
- ✅ Transaction management
- ✅ Clean separation of concerns
- ✅ Proper use of PATCH for partial updates
- ✅ Proper use of POST for resource creation
