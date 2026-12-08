# Invexa – Inventory Management System

Invexa is a RESTful backend application built using Java and Spring Boot to manage products and categories efficiently. It provides product and category management, search, filtering, pagination, sorting, and low-stock tracking.

## Features

- **Product Management:** Create, retrieve, update, and delete products.
- **Category Management:** Manage product categories.
- **Product–Category Relationship:** Associate products with categories using JPA relationships.
- **Search:** Search products by name (case-insensitive).
- **Category Filtering:** Retrieve products belonging to a specific category.
- **Pagination:** Retrieve products in manageable pages.
- **Sorting:** Sort products by ID, name, price, or quantity.
- **Low-Stock Alerts:** Find products whose quantity is below or equal to a specified threshold.
- **Input Validation:** Validate incoming product and category data.
- **Global Exception Handling:** Handle invalid requests, missing records, and duplicate categories.

## Tech Stack

| Technology | Purpose |
|---|---|
| Java | Programming language |
| Spring Boot | Backend application framework |
| Spring Data JPA | Database operations |
| Hibernate | ORM |
| MySQL | Relational database |
| Maven | Dependency management |
| Postman | API testing |

## Project Structure

```text
src/main/java/com/invexa/
├── controller/
├── entity/
├── exception/
├── repository/
├── service/
└── InvexaApplication.java
```

## API Endpoints

### Product APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Get all products |
| GET | `/api/products/{id}` | Get product by ID |
| POST | `/api/products` | Create a product |
| PUT | `/api/products/{id}` | Update a product |
| DELETE | `/api/products/{id}` | Delete a product |
| GET | `/api/products/page` | Paginated and sorted products |
| GET | `/api/products/search?name=keyboard` | Search products by name |
| GET | `/api/products/category/{categoryId}` | Filter products by category |
| GET | `/api/products/low-stock?threshold=10` | Find low-stock products |

### Category APIs

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/categories` | Get all categories |
| GET | `/api/categories/{id}` | Get category by ID |
| POST | `/api/categories` | Create a category |
| PUT | `/api/categories/{id}` | Update a category, if implemented |
| DELETE | `/api/categories/{id}` | Delete a category, if implemented |

## Sample Requests

### Create Product

`POST /api/products`

```json
{
  "name": "Wireless Keyboard",
  "description": "Bluetooth wireless keyboard",
  "price": 899,
  "quantity": 25,
  "category": {
    "id": 1
  }
}
```

### Pagination and Sorting

`GET /api/products/page?page=0&size=5&sortBy=price&direction=asc`

### Search Products

`GET /api/products/search?name=keyboard`

### Low-Stock Products

`GET /api/products/low-stock?threshold=10`

## Setup and Installation

### Prerequisites

- Java 21 or later
- Maven
- MySQL 8 or later
- Git

### 1. Clone the repository

```bash
git clone https://github.com/Somit-2728/Invexa.git
cd Invexa
```

### 2. Create the database

```sql
CREATE DATABASE invexa_db;
```

### 3. Configure environment variables

Configure your MySQL credentials using:

```text
DB_USERNAME=root
DB_PASSWORD=your_mysql_password
```

The application reads these values through environment variables in `application.properties`.

### 4. Run the application

```bash
mvn spring-boot:run
```

The application runs at:

`http://localhost:8081`

## Database Relationship

- One category can contain multiple products.
- Each product belongs to one category.
- The relationship is implemented using `@OneToMany` and `@ManyToOne`.

## API Testing

All REST API endpoints were tested using Postman.

## Future Enhancements

- Spring Security and JWT authentication
- Role-based authorization
- Swagger/OpenAPI documentation
- Unit and integration testing
- Docker containerization
- Cloud deployment

## Author

**Somit Kadam**

GitHub: https://github.com/Somit-2728

LinkedIn: https://www.linkedin.com/in/somit-kadam-1697a035a
