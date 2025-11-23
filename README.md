Spring Boot 3 • JWT • MySQL • JPA/Hibernate • Clean Architecture

A fully featured E-Commerce Backend built with Spring Boot 3, implementing secure JWT authentication, category & product management, cart handling, and order processing.
Designed using industry-standard Layered Architecture, DTO patterns, Global Exception Handling, and clean separation of concerns.

📘 Table of Contents

Overview

Features

Architecture

ER Diagram

Tech Stack

Project Structure

API Endpoints

Request/Response Examples

Setup & Run

Future Enhancements

Author

📖 Overview

This backend provides all the core functionality required for an online shopping platform:

User authentication (JWT)

Product & category management

Cart operations

Order creation and order history

Database persistence with JPA/Hibernate

Clean DTO-based API responses

It is designed to work with any frontend such as Angular, React, Vue, Flutter, etc.

✨ Features
🔐 Authentication

Register & Login

JWT-based security

BCrypt password encoding

Stateless Spring Security setup

🏷 Categories

Create, update, fetch & delete

Linked with products

Validations using DTO

📦 Products

CRUD operations

Assigned to categories

Handles price, stock, image, description

🛒 Cart

One cart per user

Add/remove product

Clear cart

Dynamic total calculation

📬 Orders

Order from cart

OrderItems include price snapshot

Order history

Status tracking

🧱 Architecture
┌──────────────────────────┐
│        Controller        │  → Request Handling
└─────────────┬────────────┘
              ↓
┌──────────────────────────┐
│         Service          │  → Business Logic
└─────────────┬────────────┘
              ↓
┌──────────────────────────┐
│        Repository        │  → Database Access
└─────────────┬────────────┘
              ↓
┌──────────────────────────┐
│          Entity          │  → DB Models
└──────────────────────────┘


Security Flow:

Client → JWT Filter → SecurityConfig → Controller

🗄 ER Diagram
 USERS 1 — 1 CART — M CART_ITEMS — 1 PRODUCTS — M CATEGORIES

 USERS 1 — M ORDERS — M ORDER_ITEMS — 1 PRODUCTS

🧰 Tech Stack
Backend

Spring Boot 3

Spring Security + JWT

JPA/Hibernate

MySQL

Lombok

Maven

Tools

Swagger

Postman

📁 Project Structure
src/main/java/com/example/ecommerce
│
├── controller
├── service
├── service/impl
├── repository
├── entity
├── dto
├── security
├── exception
└── EcommerceApplication.java

📌 API Endpoints
Authentication
POST /api/auth/register
POST /api/auth/login

Categories
GET    /api/categories
POST   /api/categories
PUT    /api/categories/{id}
DELETE /api/categories/{id}

Products
GET    /api/products
POST   /api/products
GET    /api/products/{id}
PUT    /api/products/{id}
DELETE /api/products/{id}

Cart
GET    /api/cart
POST   /api/cart/items
DELETE /api/cart/items/{productId}
DELETE /api/cart

Orders
POST /api/orders
GET  /api/orders

▶️ Request/Response Example
Add Product

POST /api/products

{
  "name": "iPhone 16",
  "description": "Latest Apple Flagship",
  "price": 89999,
  "stockQuantity": 100,
  "categoryId": 1
}

⚙️ Setup & Run
1️⃣ Clone Repo
git clone [https://github.com/your-username/your-repo.git](https://github.com/shubz4525/E-Commerce-Backend-SpringBoot3-JWT-MySQL-JPA)

2️⃣ Setup DB
CREATE DATABASE ecommerce_db;


Update application.properties:

spring.datasource.username=root
spring.datasource.password=your_password

3️⃣ Run
mvn spring-boot:run

🚀 Future Enhancements

Admin dashboard

Product images upload

Payment gateway integration

Pagination & Search

Wishlist

👨‍💻 Author

Shubham Bhakare
Full-stack Java Developer
