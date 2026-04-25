

# Dream Shops – E-Commerce REST API

## 📌 Project Overview

**Dream Shops** is a comprehensive e-commerce REST API designed to manage products, categories, shopping carts, and user interactions.

This project is built as a **learning journey** to apply **Clean Code principles** and **Clean Architecture patterns** using Spring Boot.
It serves as a foundation for understanding enterprise-level backend development.

> ⚠️ Note: This project is still **in development** and not completed yet.

---

## 🧱 Technology Stack

| Layer      | Technology         |
| ---------- | ------------------ |
| Framework  | Spring Boot 3.x    |
| Language   | Java 17+           |
| Database   | MySQL / PostgreSQL |
| ORM        | JPA / Hibernate    |
| Build Tool | Maven              |

---

## ✨ Features Implemented

### 📂 Category Management

* Create, Read, Update, Delete (CRUD)

### 📦 Product Management

* Full CRUD operations

### 🖼️ Image Management

* Upload and manage product images

### 🛒 Shopping Cart

* (In Development)

### ⚙️ System Features

* Global Exception Handling
* DTO Pattern Implementation
* Repository Pattern

---

## 🧠 Code Quality & Architecture

This project follows a **Clean Architecture (Layered Architecture)** approach:

* 🧩 Controller Layer → Handles HTTP requests only
* 🧠 Service Layer → Contains business logic
* 🗄️ Repository Layer → Handles database operations
* 📦 DTOs → API request/response contracts

### 💡 Principles Applied

* Separation of Concerns
* Clean Code practices
* SOLID principles (basic implementation)
* DTO-based communication (no direct entity exposure)

---

## 🚀 Getting Started

### 📋 Prerequisites

* Java 17+
* Maven 3.6+
* MySQL 8.0 / PostgreSQL 12+

---

### ⚙️ Installation

```bash
git clone <repository-url>
```

### Configure Database

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dream_shops
spring.datasource.username=your_username
spring.datasource.password=your_password
```

---

### Build Project

```bash
mvn clean install
```

---

### Run Application

```bash
mvn spring-boot:run
```

---

## 📡 API Endpoints

### 📂 Categories

* `GET /api/v1/categories` → Get all categories
* `GET /api/v1/categories/{id}` → Get category by ID
* `POST /api/v1/categories` → Create category
* `PUT /api/v1/categories/{id}` → Update category
* `DELETE /api/v1/categories/{id}` → Delete category

---

### 📦 Products

* `GET /api/v1/products` → Get all products
* `GET /api/v1/products/{id}` → Get product by ID
* `POST /api/v1/products` → Create product
* `PUT /api/v1/products/{id}` → Update product
* `DELETE /api/v1/products/{id}` → Delete product

---

## 🎯 Learning Outcomes

This project helped me understand:

* Spring Boot fundamentals
* RESTful API design
* Layered / Clean Architecture
* JPA & Hibernate relationships
* DTO design pattern
* Exception handling strategy
* Repository pattern implementation
* Service-oriented architecture

---

## 📌 Project Status

🚧 **Work in Progress (WIP)**
This is my **first backend project using Spring Boot after learning it**, and it is still under active development.

---

