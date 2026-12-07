# Application Architecture

## Overview

The Employee Directory application follows a layered Spring Boot architecture connected to an Amazon RDS MySQL database.

## Architecture Diagram

```mermaid
flowchart TD
    A[Client / Postman] --> B[EmployeeController]
    B --> C[EmployeeService]
    C --> D[EmployeeServiceImpl]
    D --> E[EmployeeRepository]
    E --> F[Spring Data JPA]
    F --> G[Hibernate ORM]
    G --> H[(Amazon RDS MySQL)]
```

## Components

| Component | Responsibility |
|---|---|
| EmployeeController | Handles REST API requests |
| EmployeeService | Defines employee operations |
| EmployeeServiceImpl | Implements service operations |
| EmployeeRepository | Provides database persistence |
| Employee | Maps Java objects to the employee table |
| Hibernate | Handles ORM operations |
| Amazon RDS | Hosts the MySQL database |

## Request Flow

1. The client sends an HTTP request.
2. EmployeeController receives the request.
3. EmployeeService delegates the operation to its implementation.
4. EmployeeServiceImpl calls EmployeeRepository.
5. Spring Data JPA and Hibernate manage database operations.
6. Amazon RDS MySQL stores or retrieves employee data.
7. The controller returns the HTTP response.

## Database Connectivity

The application connects to Amazon RDS using JDBC and MySQL Connector/J.

Database connection settings are supplied through environment variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

## Persistence

The Employee entity is mapped to the `employee` table.

The repository extends Spring Data JPA's `JpaRepository`, providing standard persistence operations.

## Current Scope

The supplied implementation supports:

- Creating employees
- Retrieving all employees
- Updating employees

Individual employee retrieval and deletion are not currently implemented.
