# 👨‍💼 Employee Management System

A **REST API** built with **Spring Boot**, **Spring Data JPA**, and **MySQL** for managing employee records.

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Language | Java 17 |
| Framework | Spring Boot 3.2.5 |
| ORM | Spring Data JPA / Hibernate |
| Database | MySQL 8 |
| Build Tool | Maven |
| Testing | JUnit 5 + Mockito |
| API Testing | Postman |

---

## 🏗️ Project Architecture

```
Controller  →  Service (Interface)  →  ServiceImpl  →  Repository  →  MySQL
     ↑                                                                    ↓
  RequestDTO                                                         Entity (Employee)
  ResponseDTO
```

This follows the standard **Layered Architecture** pattern:
- **Controller** — handles HTTP requests, calls service
- **Service** — business logic interface
- **ServiceImpl** — actual business logic implementation
- **Repository** — Spring Data JPA handles all SQL
- **DTO** — decouples API contract from database entity
- **Exception Handling** — global error handler returns clean JSON

---

## 🚀 How to Run Locally

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8+

### Steps

**1. Clone the repository**
```bash
git clone https://github.com/YOUR_USERNAME/employee-management-system.git
cd employee-management-system
```

**2. Set up the database**
```sql
CREATE DATABASE ems_db;
```

**3. Configure your database credentials**
```bash
cp src/main/resources/application.properties.example src/main/resources/application.properties
# Open application.properties and update your MySQL username/password
```

**4. Build and run**
```bash
mvn spring-boot:run
```

Server starts at: `http://localhost:8080`

---

## 📡 API Endpoints

Base URL: `http://localhost:8080/api/v1/employees`

| Method | Endpoint | Description |
|--------|----------|-------------|
| `POST` | `/` | Create a new employee |
| `GET` | `/{id}` | Get employee by ID |
| `GET` | `/` | Get all employees (paginated) |
| `PUT` | `/{id}` | Update employee |
| `DELETE` | `/{id}` | Delete employee |
| `GET` | `/department/{name}` | Get employees by department |
| `GET` | `/search?q={keyword}` | Search by name or email |

---

## 📝 Sample Requests (Postman)

### ✅ Create Employee
**POST** `http://localhost:8080/api/v1/employees`
```json
{
  "firstName": "Ashwani",
  "lastName": "Kumar",
  "email": "ashwani@example.com",
  "phone": "9717463764",
  "department": "Engineering",
  "designation": "Java Developer",
  "salary": 50000
}
```

**Response (201 Created):**
```json
{
  "success": true,
  "message": "Employee created successfully",
  "data": {
    "id": 1,
    "firstName": "Ashwani",
    "lastName": "Kumar",
    "email": "ashwani@example.com",
    "phone": "9717463764",
    "department": "Engineering",
    "designation": "Java Developer",
    "salary": 50000.0
  }
}
```

---

### 🔍 Get Employee by ID
**GET** `http://localhost:8080/api/v1/employees/1`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Employee fetched successfully",
  "data": { ... }
}
```

---

### 📋 Get All Employees (Paginated)
**GET** `http://localhost:8080/api/v1/employees?page=0&size=5`

---

### ✏️ Update Employee
**PUT** `http://localhost:8080/api/v1/employees/1`
```json
{
  "firstName": "Ashwani",
  "lastName": "Kumar",
  "email": "ashwani.updated@example.com",
  "phone": "9717463764",
  "department": "Engineering",
  "designation": "Senior Java Developer",
  "salary": 70000
}
```

---

### 🗑️ Delete Employee
**DELETE** `http://localhost:8080/api/v1/employees/1`

**Response (200 OK):**
```json
{
  "success": true,
  "message": "Employee deleted successfully",
  "data": null
}
```

---

### 🔎 Search Employees
**GET** `http://localhost:8080/api/v1/employees/search?q=ashwani&page=0&size=10`

---

### ❌ Error Response Example (404)
```json
{
  "success": false,
  "message": "Employee not found with ID: 99",
  "data": null
}
```

---

## 🧪 Running Tests

```bash
mvn test
```

Tests use H2 in-memory database — no MySQL needed for testing.

---

## 📁 Project Structure

```
src/
├── main/
│   ├── java/com/ashwani/ems/
│   │   ├── controller/         # REST Controllers
│   │   ├── service/            # Service interfaces
│   │   ├── serviceimpl/        # Business logic
│   │   ├── repository/         # Spring Data JPA repositories
│   │   ├── entity/             # JPA entities (DB tables)
│   │   ├── dto/                # Request & Response DTOs
│   │   ├── exception/          # Custom exceptions + global handler
│   │   └── response/           # ApiResponse wrapper
│   └── resources/
│       ├── application.properties.example
└── test/
    └── java/com/ashwani/ems/   # JUnit + Mockito tests
```

---

## 👤 Author

**Ashwani Kumar**
- Email: hyashwani@gmail.com
- Phone: 9717463764
