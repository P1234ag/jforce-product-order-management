# Product & Order Management System

## 1. Project Overview

This is a basic Product & Order Management System developed using Java and Spring Boot.

The application provides product management for ADMIN users and cart/order management for USER users.

The project follows a simple layered architecture using Controller, DTO, Entity, Repository and Service layers.

The project focuses on backend fundamentals, database design, REST APIs, cart management, inventory validation and order processing.

---

## 2. Technologies Used

- Java 17
- Spring Boot
- Spring Data JPA
- Hibernate
- PostgreSQL
- Thymeleaf
- REST APIs
- Maven

---

## 3. Roles

### ADMIN

ADMIN is responsible for:

- Add products
- Update product price
- Update product quantity
- Enable products
- Disable products
- View products

### USER

USER is responsible for:

- Register
- Login
- View available products
- Add products to cart
- View cart
- Update cart quantity
- Remove cart items
- Place order

---

## 4. Features

### Product Management

- Add product
- View all products
- View enabled products
- View product by ID
- Update product details
- Update product price
- Update product quantity
- Enable product
- Disable product

### Cart Management

- Add product to cart
- View cart
- Update cart quantity
- Remove cart item

### Order Management

- Place order
- Check product inventory
- Reject order when quantity is insufficient
- Reject disabled products
- Reduce inventory after successful order
- Create order items
- Clear cart after successful order
- Transactional order placement

### User Management

- User registration
- User login
- Basic validation
- Invalid login handling

---

## 5. Project Structure

```text
src/main/java
│
├── controller
│   ├── ProductController.java
│   ├── UserController.java
│   ├── CartController.java
│   ├── OrderController.java
│   └── WebController.java
│
├── dto
│   ├── UserDto.java
│   ├── ProductDto.java
│   └── CartItemDto.java
│
├── entity
│   ├── User.java
│   ├── Product.java
│   ├── Cart.java
│   ├── CartItem.java
│   ├── Order.java
│   └── OrderItem.java
│
├── repository
│   ├── UserRepository.java
│   ├── ProductRepository.java
│   ├── CartRepository.java
│   ├── CartItemRepository.java
│   ├── OrderRepository.java
│   └── OrderItemRepository.java
│
├── service
│   ├── UserService.java
│   ├── ProductService.java
│   ├── CartService.java
│   └── OrderService.java
│
└── exception
    ├── ResourceNotFoundException.java
    ├── InsufficientQuantityException.java
    └── GlobalExceptionHandler.java
```

### Frontend

```text
src/main/resources
│
├── templates
│   ├── index.html
│   ├── register.html
│   ├── login.html
│   ├── products.html
│   ├── cart.html
│   └── order-success.html
│
└── application.properties
```

---

## 6. Layered Architecture

The application follows a simple layered architecture.

### Controller Layer

Handles HTTP requests and responses.

### DTO Layer

Used to transfer data between the client and application.

### Entity Layer

Contains database entities and represents database tables.

### Repository Layer

Handles database operations using Spring Data JPA.

### Service Layer

Contains the main business logic.

### Exception Handling

Handles application errors, validation errors and business errors.

---

## 7. Database Configuration

Database used:

```text
PostgreSQL
```

Database name:

```text
product_order_db
```

Update the following properties in `application.properties`:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/product_order_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true

spring.thymeleaf.cache=false
```

Replace `YOUR_PASSWORD` with your PostgreSQL password.

---

## 8. Database Tables

The application uses the following tables:

1. users
2. products
3. cart
4. cart_items
5. orders
6. order_items

### users

| Column | Type |
|---|---|
| id | BIGINT |
| name | VARCHAR |
| email | VARCHAR |
| password | VARCHAR |
| role | VARCHAR |

### products

| Column | Type |
|---|---|
| id | BIGINT |
| name | VARCHAR |
| description | VARCHAR |
| price | DOUBLE |
| quantity | INTEGER |
| enabled | BOOLEAN |

### cart

| Column | Type |
|---|---|
| id | BIGINT |
| user_id | BIGINT |

### cart_items

| Column | Type |
|---|---|
| id | BIGINT |
| cart_id | BIGINT |
| product_id | BIGINT |
| quantity | INTEGER |

### orders

| Column | Type |
|---|---|
| id | BIGINT |
| user_id | BIGINT |
| total_amount | DOUBLE |
| order_date | TIMESTAMP |

### order_items

| Column | Type |
|---|---|
| id | BIGINT |
| order_id | BIGINT |
| product_id | BIGINT |
| quantity | INTEGER |
| price | DOUBLE |

---

## 9. REST API Documentation

Base URL:

```text
http://localhost:8080
```

---

# 9.1 User API

## Register User

**POST**

```text
/api/users/register
```

### Request

```json
{
    "name": "Rahul",
    "email": "rahul@gmail.com",
    "password": "12345",
    "role": "USER"
}
```

### Response

```json
{
    "id": 1,
    "name": "Rahul",
    "email": "rahul@gmail.com",
    "role": "USER"
}
```

**Status:** `201 CREATED`

---

# 9.2 Product APIs

## Add Product

**POST**

```text
/api/products
```

### Request

```json
{
    "name": "Laptop",
    "description": "Dell Laptop",
    "price": 50000,
    "quantity": 10,
    "enabled": true
}
```

### Response

```json
{
    "id": 1,
    "name": "Laptop",
    "description": "Dell Laptop",
    "price": 50000.0,
    "quantity": 10,
    "enabled": true
}
```

**Status:** `201 CREATED`

---

## Get All Products

**GET**

```text
/api/products
```

### Response

```json
[
    {
        "id": 1,
        "name": "Laptop",
        "description": "Dell Laptop",
        "price": 50000.0,
        "quantity": 10,
        "enabled": true
    },
    {
        "id": 2,
        "name": "Mouse",
        "description": "Wireless Mouse",
        "price": 1000.0,
        "quantity": 20,
        "enabled": true
    }
]
```

**Status:** `200 OK`

---

## Get Enabled Products

**GET**

```text
/api/products/enabled
```

### Response

```json
[
    {
        "id": 1,
        "name": "Laptop",
        "description": "Dell Laptop",
        "price": 50000.0,
        "quantity": 10,
        "enabled": true
    }
]
```

**Status:** `200 OK`

---

## Get Product By ID

**GET**

```text
/api/products/1
```

### Response

```json
{
    "id": 1,
    "name": "Laptop",
    "description": "Dell Laptop",
    "price": 50000.0,
    "quantity": 10,
    "enabled": true
}
```

**Status:** `200 OK`

---

## Update Product

**PUT**

```text
/api/products/1
```

### Request

```json
{
    "name": "Dell Laptop",
    "description": "Updated Dell Laptop",
    "price": 55000,
    "quantity": 15,
    "enabled": true
}
```

### Response

```json
{
    "id": 1,
    "name": "Dell Laptop",
    "description": "Updated Dell Laptop",
    "price": 55000.0,
    "quantity": 15,
    "enabled": true
}
```

**Status:** `200 OK`

---

## Enable Product

**PUT**

```text
/api/products/1/status?enabled=true
```

### Response

```text
Product status updated successfully
```

**Status:** `200 OK`

---

## Disable Product

**PUT**

```text
/api/products/1/status?enabled=false
```

### Response

```text
Product status updated successfully
```

**Status:** `200 OK`

---

# 9.3 Cart APIs

## View Cart

**GET**

```text
/api/cart/1
```

Here `1` is the user ID.

### Response

```json
[
    {
        "id": 1,
        "quantity": 2
    }
]
```

**Status:** `200 OK`

---

## Add Product To Cart

**POST**

```text
/api/cart/1/items
```

Here `1` is the user ID.

### Request

```json
{
    "productId": 1,
    "quantity": 2
}
```

### Response

The updated cart item is returned.

**Status:** `200 OK`

---

## Update Cart Item

**PUT**

```text
/api/cart/items/1?quantity=3
```

Here `1` is the cart item ID.

### Response

The updated cart item is returned.

**Status:** `200 OK`

---

## Remove Cart Item

**DELETE**

```text
/api/cart/items/1
```

Here `1` is the cart item ID.

### Response

```text
Cart item removed successfully
```

**Status:** `200 OK`

---

# 9.4 Order API

## Place Order

**POST**

```text
/api/orders/1
```

Here `1` is the user ID.

No request body is required.

### Response

```json
{
    "id": 1,
    "totalAmount": 100000.0,
    "orderDate": "2026-08-25T14:30:00"
}
```

**Status:** `200 OK`

After a successful order:

- Cart is cleared.
- Product inventory is reduced.
- Order is created.
- Order items are created.

---

## 10. Complete API Summary

| # | Method | Endpoint | Purpose |
|---|---|---|---|
| 1 | POST | `/api/users/register` | Register user |
| 2 | POST | `/api/products` | Add product |
| 3 | GET | `/api/products` | Get all products |
| 4 | GET | `/api/products/enabled` | Get enabled products |
| 5 | GET | `/api/products/{id}` | Get product by ID |
| 6 | PUT | `/api/products/{id}` | Update product |
| 7 | PUT | `/api/products/{id}/status?enabled=true` | Enable product |
| 8 | PUT | `/api/products/{id}/status?enabled=false` | Disable product |
| 9 | GET | `/api/cart/{userId}` | View cart |
| 10 | POST | `/api/cart/{userId}/items` | Add product to cart |
| 11 | PUT | `/api/cart/items/{cartItemId}?quantity=3` | Update cart quantity |
| 12 | DELETE | `/api/cart/items/{cartItemId}` | Remove cart item |
| 13 | POST | `/api/orders/{userId}` | Place order |

---

## 11. Order Business Rules

The application follows these order rules:

1. Product must be enabled.
2. Requested quantity must be available.
3. Order fails when inventory is insufficient.
4. Inventory is reduced after successful order.
5. Cart is cleared after successful order.
6. Order items are created for the purchased products.
7. Order placement is transactional.

---

## 12. Validation

The application uses validation annotations for request data.

Examples:

- Product name should not be empty.
- Product price should be valid.
- Product quantity should be valid.
- User name should not be empty.
- Email should be valid.
- Required fields cannot be empty.

Invalid input returns a `400 BAD REQUEST` response.

---

## 13. Exception Handling

The application uses simple runtime exceptions for business errors.

Examples:

- User not found
- Product not found
- Cart not found
- Invalid login credentials
- Product is disabled
- Insufficient product quantity
- Empty cart

---

## 14. Transactional Order Placement

Order placement is handled using a transaction.

The order process is:

```text
Check User
    ↓
Find Cart
    ↓
Check Cart Items
    ↓
Check Product Inventory
    ↓
Create Order
    ↓
Create Order Items
    ↓
Reduce Product Inventory
    ↓
Clear Cart
    ↓
Complete Transaction
```

If a failure occurs during the transaction, the database changes are rolled back.

---

## 15. Frontend

The application uses Thymeleaf for the basic frontend.

The following pages are available:

### Home Page

```text
/
```

### Register Page

```text
/register
```

### Login Page

```text
/login
```

### Products Page

```text
/products
```

### Cart Page

```text
/cart/{userId}
```

### Order Success Page

Displayed after successful order placement.

---

## 16. Application Flow

### USER Flow

```text
Register
   ↓
Login
   ↓
View Products
   ↓
Add Product To Cart
   ↓
View Cart
   ↓
Update / Remove Cart Item
   ↓
Place Order
   ↓
Inventory Reduced
   ↓
Cart Cleared
   ↓
Order Success
```

### ADMIN Flow

```text
Login
   ↓
Manage Products
   ↓
Add Product
   ↓
Update Product
   ↓
Update Price
   ↓
Update Quantity
   ↓
Enable / Disable Product
```

---

## 17. How to Run the Application

### Step 1: Install Java

Install Java 17.

Check the Java version:

```bash
java -version
```

---

### Step 2: Install PostgreSQL

Install PostgreSQL and make sure the PostgreSQL server is running.

---

### Step 3: Create Database

Open pgAdmin or PostgreSQL terminal and create the database:

```sql
CREATE DATABASE product_order_db;
```

---

### Step 4: Configure Database

Open:

```text
src/main/resources/application.properties
```

Update:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/product_order_db
spring.datasource.username=postgres
spring.datasource.password=YOUR_PASSWORD
```

---

### Step 5: Run the Application

Run the Spring Boot application from Eclipse or using Maven.

Using Maven:

```bash
mvn spring-boot:run
```

---

### Step 6: Open the Application

Open the following URL in the browser:

```text
http://localhost:8080/
```

---

## 18. Testing

The following important scenarios were tested.

### User

- User registration
- Duplicate email validation
- User login
- Invalid login credentials

### Product

- Add product
- View products
- Update product
- Update price
- Update quantity
- Enable product
- Disable product

### Cart

- Add product to cart
- View cart
- Update cart quantity
- Remove cart item
- Add insufficient quantity

### Order

- Successful order
- Insufficient inventory
- Disabled product
- Inventory reduction
- Cart clearing after order
- Order and order item creation

---

## 19. Example Order Scenario

Suppose the product has:

```text
Product: Laptop
Price: 50000
Inventory: 10
```

The user adds:

```text
Quantity: 2
```

to the cart.

When the order is placed:

```text
Order Total = 50000 × 2
            = 100000
```

Inventory becomes:

```text
10 - 2 = 8
```

The cart is then cleared.

---

## 20. Project Requirements Covered

The project covers the following major requirements:

- Product management
- Product enable/disable
- User registration
- User login
- Cart management
- Inventory validation
- Order placement
- Transactional order processing
- REST APIs
- PostgreSQL database
- JPA/Hibernate
- DTOs
- Validation annotations
- Layered architecture
- Basic Thymeleaf frontend
- Error handling
- API documentation
- Database schema documentation

---

## 21. Conclusion

This project demonstrates a simple Product & Order Management System using Spring Boot, PostgreSQL, Spring Data JPA and Thymeleaf.

The implementation focuses on simple and understandable code while covering the required product, cart, inventory and order functionality.
