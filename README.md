# School Management API

## About the Project

School Management API is a REST API developed in Java and Spring Boot to manage students, classes and school enrollments.

The project is currently under development and aims to apply software engineering principles, layered architecture and backend development best practices.

## Technologies

- Java 21
- Spring Boot
- Spring Web
- Spring Data JPA
- Hibernate
- H2 Database
- Maven
- Postman
- Git and GitHub

## Architecture

The project will follow a layered architecture:

- Controller
- Service
- Repository
- DTO
- Entity

## Current Features

- Health check endpoint
- JSON response using DTO
- Initial application and database configuration

## API Endpoints

| Method | Endpoint | Description |
|---|---|---|
| GET | /api/health | Check application availability |
| POST | /api/alunos | Register a new student |
| GET | /api/alunos | Retrieve all active students |
| GET | /api/alunos/{id} | Retrieve an active student by ID |
| PUT | /api/alunos/{id} | Update an active student's name, date of birth and email |
| DELETE | /api/alunos/{id} | Soft-delete a student by setting the active status to false |

## Global Exception Handling

The API implements centralized exception handling using Spring Boot's `@ControllerAdvice` and `@ExceptionHandler`.

### Features

- Standardized JSON error responses.
- Custom Bean Validation error messages.
- Field-level validation errors.
- Malformed request body handling.
- Resource not found handling.
- Duplicate email conflict handling.
- Database integrity violation handling.
- Protection against internal exception information disclosure.
- Defensive copying of validation error collections.

### HTTP Error Status Codes

| Status Code | Description |
|---|---|
| 400 Bad Request | Invalid or malformed request body |
| 404 Not Found | Student not found or inactive |
| 409 Conflict | Duplicate email or data integrity conflict |
| 422 Unprocessable Content | Bean Validation failure |

### Validation Error Response Example

```json
{
    "timestamp": "2026-12-31T12:00:00Z",
    "status": 422,
    "error": "Dados inválidos",
    "path": "/api/alunos",
    "errors": [
        {
            "fieldName": "nome",
            "message": "O nome é obrigatório"
        }
    ]
}
```

### Regression Testing

Manual regression tests were performed using Postman and H2 Database to verify that existing API functionality and business rules remained consistent after the exception handling refactoring.

## Running the Application

Navigate to the application directory:

`cd school`

Run the application using Maven Wrapper:

`./mvnw spring-boot:run`

Access the health check endpoint:

`http://localhost:8080/api/health`

## Future Improvements

- Student registration and CRUD operations
- Unique student enrollment numbers
- Bean Validation
- Global exception handling
- Class management
- School enrollment history
- PostgreSQL integration
- Automated tests

## Author

Warley Dias

Java Backend Developer | Spring Boot | REST APIs

## Project Status

Under development.
