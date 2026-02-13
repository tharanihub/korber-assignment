# Korber Assignment – Inventory & Order Microservices

## Project Overview

This repository contains two Spring Boot microservices:

- **Inventory Service** – Manages product stock availability.
- **Order Service** – Creates customer orders and checks product availability using the Inventory service.

Technologies used:
- Java 17  
- Spring Boot  
- Spring Data JPA  
- Maven  
- H2 In-Memory Database  

---

## Project Setup Instructions

### 1. Clone the Repository

git clone https://github.com/tharanihub/korber-assignment.git
cd korber-assignment

---

### 2. Run Inventory Service

cd inventory
mvn spring-boot:run

Inventory service runs on:
http://localhost:8081

---

### 3. Run Order Service

Open a new terminal and run:

cd order
mvn spring-boot:run

Order service runs on:
http://localhost:8082

---

## API Documentation

### Inventory Service

Check Product Availability

Endpoint:
GET /inventory

Example:
http://localhost:8081/inventory/1001

Response:
[
    {
        "batchId": 1,
        "productId": 1001,
        "productName": "Laptop",
        "quantity": 68,
        "expiryDate": "2026-06-25"
    }
]


---

### Order Service

Create Order

Endpoint:
POST /order

URL:
http://localhost:8082/order

Request Body:

{
"productId": 1002,
"quantity": 3
}

Response:
Order Placed Successfully

If the product is not available, the order will not be created.

---

## Testing Instructions

### Using Postman

1. Start both services.
2. Test Inventory API first.
3. Then test Order API using POST request.

---

### Using H2 Console 

for inventory
Open in browser:http://localhost:8081/h2-console
JDBC URL: jdbc:h2:mem:inventorydb
Username: sa
Password: (empty)

for order
Open in browser:http://localhost:8082/h2-console
JDBC URL:hdbc:h2:mem:orderdb
Username: sa
Password: (empty)

---

## Project Structure

korber-assignment
 ├── inventory
 └── order

---

## Author

Tharani S
