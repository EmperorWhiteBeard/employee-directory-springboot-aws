# Employee Directory – Spring Boot REST API with AWS RDS

A RESTful Employee Directory application built using Java and Spring Boot, integrated with Amazon RDS MySQL for persistent data storage.

## Overview

This project demonstrates the development of a backend employee management application using Spring Boot and a managed AWS relational database.

The application exposes REST API endpoints to create, retrieve, and update employee records. Amazon RDS MySQL is used as the persistent database.

## Features

- Create employee records.
- Retrieve all employee records.
- Update existing employee records.
- Layered application architecture.
- Spring Data JPA for database persistence.
- Amazon RDS MySQL integration.
- Environment-variable-based database configuration.

## Technology Stack

| Technology | Purpose |
|---|---|
| Java 25 | Programming language |
| Spring Boot 4.2.0 | Application framework |
| Spring Web MVC | REST API development |
| Spring Data JPA | Database persistence |
| Hibernate | ORM |
| MySQL 8.4.11 | Relational database |
| Amazon RDS | Managed database hosting |
| Maven | Build and dependency management |
| Lombok | Boilerplate reduction |
| Postman | API testing |
| SQLectron | Database connectivity and validation |

## Architecture

The application follows a layered architecture:

```text
Client / Postman
       |
       v
EmployeeController
       |
       v
EmployeeService
       |
       v
EmployeeServiceImpl
       |
       v
EmployeeRepository
       |
       v
Spring Data JPA / Hibernate
       |
       v
Amazon RDS MySQL
```

Detailed architecture documentation is available in [`docs/architecture.md`](docs/architecture.md).

## Project Structure

```text
employeedirectory/
├── docs/
│   └── architecture.md
├── screenshots/
│   ├── api-testing/
│   ├── aws-rds/
│   ├── database-connectivity/
│   └── database-validation/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── com/employeedirectory/
│   │   │       ├── Controller/
│   │   │       ├── Entity/
│   │   │       ├── Repository/
│   │   │       └── Service/
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── .env.example
├── .gitignore
├── mvnw
├── pom.xml
└── README.md
```

## Database Configuration

The application uses Amazon RDS MySQL.

Database configuration is externalized through environment variables rather than storing credentials directly in the source code.

Required variables:

- `DB_URL`
- `DB_USERNAME`
- `DB_PASSWORD`

The example configuration is available in `.env.example`.

## Database Schema

The Employee entity contains the following fields:

| Field | Type | Description |
|---|---|---|
| id | Long | Primary key |
| employeeId | String | Employee identifier |
| address | String | Employee address |
| department | String | Employee department |
| phoneNumber | String | Employee contact number |

The application uses Hibernate with `spring.jpa.hibernate.ddl-auto=update`.

## REST API Endpoints

Base path: `/employee`

| Method | Endpoint | Description | Expected response |
|---|---|---|---|
| POST | `/employee/create` | Create an employee | 201 Created |
| GET | `/employee/getAll` | Retrieve all employees | 200 OK |
| PUT | `/employee/update` | Update an employee | 200 OK |

### Example Employee JSON

```json
{
  "employeeId": "EMP001",
  "address": "Thrissur",
  "department": "DevOps",
  "phoneNumber": "9999999999"
}
```

For an update request, provide the existing employee `id` in the JSON payload.

## Prerequisites

- Java 25 or a compatible configured JDK.
- Maven.
- MySQL database.
- Amazon RDS MySQL instance or another accessible MySQL instance.
- Git.

## Setup and Installation

### 1. Clone the repository

```bash
git clone https://github.com/YOUR_GITHUB_USERNAME/employee-directory-springboot-aws.git
cd employee-directory-springboot-aws
```

### 2. Configure environment variables

Set the database connection details in your terminal:

```bash
export DB_URL="jdbc:mysql://YOUR_RDS_ENDPOINT:3306/employee"
export DB_USERNAME="YOUR_DB_USERNAME"
export DB_PASSWORD="YOUR_DB_PASSWORD"
```

Replace the placeholders with your own database details.

Do not commit real database credentials to GitHub.

### 3. Build the application

```bash
./mvnw clean package
```

### 4. Run the application

```bash
./mvnw spring-boot:run
```

The application will start using the configured Spring Boot server port.

## Testing

The project includes a Spring Boot context-load test.

REST API endpoints were tested using Postman, and database connectivity and records were verified using SQLectron and MySQL.

## Screenshots

The following screenshots document AWS database provisioning, database connectivity, REST API testing, and database validation.

### 1. Amazon RDS Configuration

**Database Creation**

![Create Database](screenshots/aws-rds/01-create-database.png)

**Database Template Selection**

![Database Template](screenshots/aws-rds/02-database-template.png)

**Database Settings**

![Database Settings](screenshots/aws-rds/03-database-settings.png)

**Instance and Storage Configuration**

![Instance and Storage](screenshots/aws-rds/04-instance-storage.png)

**Connectivity Configuration**

![Connectivity Settings](screenshots/aws-rds/05-connectivity-settings.png)

### 2. Database Connectivity

![Database Connectivity Test](screenshots/database-connectivity/06-database-connection-test.png)

### 3. REST API Testing

![Postman API Testing](screenshots/api-testing/07-get-all-employees.png)

### 4. Database Validation

**MySQL Terminal Validation**

![MySQL Terminal](screenshots/database-validation/08-mysql-terminal-validation.png)

**SQLectron Table Validation**

![SQLectron Database Validation](screenshots/database-validation/09-sqlectron-table-validation.png)

## Security Considerations

- Database credentials are supplied through environment variables.
- Real credentials must never be committed to the repository.
- `.env` files are excluded through `.gitignore`.
- `.env.example` contains placeholders only.
- Restrict the RDS security group's inbound MySQL access to trusted IP addresses.
- Avoid exposing database connection details in screenshots or documentation.

## Future Improvements

- Add an endpoint to retrieve an employee by ID.
- Implement employee deletion.
- Add request validation and centralized exception handling.
- Add automated integration tests.
- Introduce API documentation using OpenAPI/Swagger.
- Improve database and application security.

## Learning Outcomes

- Building REST APIs using Spring Boot.
- Implementing layered application architecture.
- Using Spring Data JPA and Hibernate.
- Integrating an application with Amazon RDS MySQL.
- Configuring database connections using environment variables.
- Testing REST endpoints and validating database records.
- Documenting and version-controlling a cloud-connected application.
