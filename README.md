# Inventory Management System API

A backend-heavy API to track products in a warehouse.  
This project provides CRUD operations for products, stock management endpoints (increase/decrease stock), and an endpoint to list low-stock products.
## Prerequisites

- Java JDK 17 or above
- Maven 
- Git
- Postman or any API testing tool (optional)
## Setup and Run

1. Clone the repository:
   ```bash
   git clone https://github.com/JayKadam007/Inventory-Management.git
2. Navigate to the project folder:
   cd Inventory-Management
3. Build the project:
   mvn clean install
4. Run the application:
   mvn spring-boot:run
5. The API will run at: http://localhost:8080

 API Endpoints

- Create Product: POST /products
- Get All Products: GET /products
- Get Product by ID: GET /products/{id}
- Update Product: PUT /products/{id}
- Delete Product: DELETE /products/{id}
- Increase Stock: POST /products/{id}/increase?quantity={amount}
- Decrease Stock: POST /products/{id}/decrease?quantity={amount}
- Low Stock Products: GET /products/low-stock

Example JSON Requests

Create Product
POST /products
{
  "name": "Pen",
  "description": "Blue ink pen",
  "stockQuantity": 10,
  "lowStockThreshold": 5
}

Increase Stock
POST /products/1/increase?quantity=5

Decrease Stock
POST /products/1/decrease?quantity=3

Running Tests

Run unit tests using Maven:
mvn test

All test results will be displayed in the console.
Tests include edge cases like attempting to remove more stock than available.

Assumptions and Design Choices

- stockQuantity cannot be negative; if updated below 0, defaults to 0.
- lowStockThreshold defaults to 5 if not provided.
- Spring Boot with JPA is used for persistence.
- ModelMapper is used to map DTOs to entities.
- All endpoints return meaningful HTTP status codes and messages.
- Only essential project files are included; IDE-specific files are ignored via .gitignore.
