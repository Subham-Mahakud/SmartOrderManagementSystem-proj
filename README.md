# Order Management System (OMS)

A RESTful Order Management System built using Spring Boot and Spring Data JPA to manage Customers, Products, and Orders with transactional consistency and clean layered architecture.

---

## Features

- Create and manage Customers
- Add and manage Products with stock tracking
- Place Orders with multiple items
- Automatic stock deduction during order placement
- Transactional order processing using `@Transactional`
- Retrieve order history per customer
- Custom exception handling with structured API responses
- Environment-based configuration using Spring Profiles
- Application monitoring using Spring Boot Actuator
- Dockerized for containerized deployment

---

## Architecture

The project follows a layered architecture:

Controller → Service → Repository → Database

### Layers

- **Controller Layer** – Handles REST API requests and responses
- **Service Layer** – Contains business logic and transaction management
- **Repository Layer** – Handles database operations using Spring Data JPA
- **Entity Layer** – Represents relational data model

---

## Data Model

### Entities

- Customer
- Product
- Order
- OrderItem

### Relationships

- One Customer → Many Orders
- One Order → Many OrderItems
- One OrderItem → One Product

Stock is validated and reduced during order placement inside a transactional boundary.

---

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA (Hibernate)
- MySQL
- Spring Profiles
- Spring Boot Actuator
- Docker

---

## Transaction Management

Order placement is handled using `@Transactional` to ensure:

- Stock validation
- Stock deduction
- Order creation
- OrderItem persistence

All operations either complete successfully or roll back entirely in case of failure.

---

## Spring Profiles

Environment-specific configurations are managed using Spring Profiles:

- `dev`
- `test`
- `prod`

This allows flexible configuration management across different environments.

---

## Monitoring

Spring Boot Actuator is integrated to provide:

- Application health status
- Metrics
- Environment information
- Application insights

Example endpoint:http://localhost:8080/actuator/health

---

## Docker Support

The application includes a Dockerfile for containerized deployment.

### Build Docker Image
docker build -t oms-app

### Run Docker Container
docker run -p 8080:8080 oms-app

---

## Running the Application Locally

1. Clone the repository
2. Configure database properties in `application.yml`
3. Run the application:mvn spring-boot:run

Application runs at:http://localhost:8080

---

## Key Concepts Demonstrated

- RESTful API Design
- Layered Architecture
- DTO Pattern
- Transaction Management
- Entity Relationships (OneToMany, ManyToOne)
- Business Validation Logic
- Custom Exception Handling
- Spring Profiles
- Spring Boot Actuator
- Containerization with Docker

---

## Author

Developed as a backend practice project to demonstrate real-world order processing and system design concepts.