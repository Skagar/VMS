# Volunteer Information Management System (VMS)

A simple Spring Boot REST API for managing volunteer information. This project was developed as an internship-level backend project to demonstrate concepts such as layered architecture, DTOs, validation, exception handling, and PostgreSQL integration.

---

## 🚀 Features

- Register a new volunteer
- View all volunteers
- Find volunteer by ID
- Find volunteer by Email
- Find volunteers by City
- Find volunteers by Availability
- Update volunteer details
- Delete volunteer records
- Input validation using Bean Validation
- Global exception handling
- PostgreSQL database integration

---

## 🛠️ Tech Stack

- Java 17
- Spring Boot
- Spring Data JPA (Hibernate)
- PostgreSQL
- Maven
- Lombok
- Jakarta Validation
- Postman
- Git & GitHub

---

## 📂 Project Structure

```
src
└── main
    └── java
        ├── controller
        ├── service
        ├── repo
        ├── entity
        ├── dto
        └── exception
```

---

## 🗄️ Database Configuration

PostgreSQL is used as the database.

Example `application.properties`:

```properties
spring.application.name=volunteer-management-system

spring.datasource.url=jdbc:postgresql://localhost:5432/volunteer_db
spring.datasource.username=postgres
spring.datasource.password=your_password

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.PostgreSQLDialect

server.port=8080
```

---

## 📌 Volunteer Entity

Each volunteer record contains:

| Field | Description |
|---------|-------------|
| id | Auto-generated primary key |
| name | Volunteer name |
| email | Unique email address |
| gender | Gender |
| phone | Unique 10-digit phone number |
| availability | Availability status |
| city | City of residence |
| registrationDate | Date of registration |

---

## ✅ Validation Rules

| Field | Validation |
|---------|------------|
| name | Cannot be blank |
| email | Must be a valid email |
| gender | Cannot be blank |
| phone | Must contain exactly 10 digits |
| availability | Cannot be null |
| city | Cannot be blank |

---

# API Endpoints

Base URL:

```
http://localhost:8080/api/volunteers
```

---

## 1. Create Volunteer

### Request

```http
POST /api/volunteers
```

### Request Body

```json
{
    "name": "Rahul Sharma",
    "email": "rahul.sharma@example.com",
    "gender": "Male",
    "phone": "9876543210",
    "availability": true,
    "city": "Lucknow"
}
```

### Response

```http
201 CREATED
```

---

## 2. Get All Volunteers

### Request

```http
GET /api/volunteers
```

---

## 3. Get Volunteer By ID

### Request

```http
GET /api/volunteers/{id}
```

### Example

```http
GET /api/volunteers/1
```

---

## 4. Get Volunteer By Email

### Request

```http
GET /api/volunteers/email/{email}
```

### Example

```http
GET /api/volunteers/email/rahul.sharma@example.com
```

---

## 5. Get Volunteers By City

### Request

```http
GET /api/volunteers/city/{city}
```

### Example

```http
GET /api/volunteers/city/Lucknow
```

---

## 6. Get Volunteers By Availability

### Request

```http
GET /api/volunteers/availability/{availability}
```

### Examples

```http
GET /api/volunteers/availability/true
```

```http
GET /api/volunteers/availability/false
```

---

## 7. Update Volunteer

### Request

```http
PUT /api/volunteers/{id}
```

### Example

```http
PUT /api/volunteers/1
```

### Request Body

```json
{
    "name": "Rahul Sharma",
    "email": "rahul.updated@example.com",
    "gender": "Male",
    "phone": "9876543210",
    "availability": false,
    "city": "Kanpur"
}
```

---

## 8. Delete Volunteer

### Request

```http
DELETE /api/volunteers/{id}
```

### Example

```http
DELETE /api/volunteers/1
```

### Response

```http
204 NO CONTENT
```

---

## ⚠️ Exception Handling

The application handles:

- Volunteer not found exceptions
- Validation errors
- Duplicate email conflicts
- Invalid requests

Example error response:

```json
{
    "timestamp": "2026-06-15T12:30:00",
    "status": 404,
    "error": "Not Found",
    "message": "Volunteer Not Found With Id 1",
    "path": "uri=/api/volunteers/1"
}
```

---

## ▶️ Running the Application

### Clone Repository

```bash
git clone https://github.com/<your-username>/VMS.git
```

### Navigate to Project

```bash
cd VMS
```

### Build Project

```bash
mvn clean install
```

### Run Application

```bash
mvn spring-boot:run
```

The application will start on:

```
http://localhost:8080
```

---

## 📮 Testing

Use Postman to test all API endpoints.

Recommended test scenarios:

- Create multiple volunteers
- Search by ID
- Search by Email
- Search by City
- Search by Availability
- Update volunteer details
- Delete volunteers
- Verify validation rules

---

## 🎯 Learning Outcomes

This project demonstrates understanding of:

- REST API development using Spring Boot
- Layered architecture
- DTO pattern
- Entity-DTO mapping
- Spring Data JPA
- PostgreSQL integration
- Validation and exception handling
- Git and GitHub workflow

---

## 👨‍💻 Author

**Samaksha Agarwal**

Internship Project – Volunteer Information Management System
