# Inve# Invexa – Inventory Management System

Invexa is a Java Spring Boot backend application designed to simplify inventory management through RESTful APIs. It provides functionality for managing products and categories, maintaining database relationships, validating input data, and handling exceptions.

## Features

- Product CRUD operations
- Category CRUD operations
- One-to-Many relationship between Products and Categories
- Input validation
- Centralized exception handling
- RESTful API architecture
- MySQL database integration

## Tech Stack

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- Postman

## Project Structure

- Controller – Handles incoming REST API requests.
- Service – Contains business logic.
- Repository – Handles database operations.
- Entity – Defines database entities.
- Exception – Provides centralized exception handling.

## Database Relationship

One Category can contain multiple Products, while each Product belongs to one Category.

## Getting Started

1. Clone this repository.
2. Create a MySQL database named `invexa_db`.
3. Configure your database credentials using environment variables.
4. Build the project using Maven.
5. Run `InvexaApplication.java`.

## API Base URL

`http://localhost:8080/api`

## Current Development Status

Core product and category management features are implemented and tested. Inventory enhancements, authentication, API documentation, and deployment are planned for future development.
