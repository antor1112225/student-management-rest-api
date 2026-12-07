# Student Management REST API Using Spring Boot

A clean, layered **Student Management RESTful Web Application** built with **Java 17**, **Spring Boot**, **Spring Web**, **Bean Validation**, and an in-memory **HashMap** (`LinkedHashMap`) data store, modeled after the layered structure of [`rahmanziaur/TestSpringREST`](https://github.com/rahmanziaur/TestSpringREST).

---

## Features & Functional Requirements

- **Add a Student** (`POST /api/students`) — Stores `id`, `name`, `email`, `department`, and `semester` with input validation and duplicate-ID protection (`201 Created`, `400 Bad Request`, `409 Conflict`).
- **View All Students** (`GET /api/students`) — Retrieves all stored students (`200 OK`).
- **View Student by ID** (`GET /api/students/{id}`) — Retrieves a single student by ID (`200 OK` / `404 Not Found`).
- **Update Student** (`PUT /api/students/{id}`) — Updates an existing student's `name`, `email`, `department`, and `semester` (`200 OK` / `404 Not Found`).
- **Delete Student** (`DELETE /api/students/{id}`) — Deletes a student by ID (`200 OK` / `404 Not Found`).
- **Bonus Enhancements Implemented:**
  - Proper HTTP status codes (`200`, `201`, `400`, `404`, `409`) via `ResponseEntity`.
  - Jakarta Bean Validation (`@Valid`, `@NotBlank`, `@Email`) plus ID validation.
  - Centralized exception handling using `@RestControllerAdvice` (`GlobalExceptionHandler`).
  - JUnit 5 service unit tests and `@WebMvcTest` MockMvc controller tests.
  - Ready-to-import Postman collection (`postman/Student-Management-API.postman_collection.json`) and `test.http`.

---

## REST API Endpoints

| HTTP Method | Endpoint | Description | Success Status |
| :---: | :--- | :--- | :---: |
| `POST` | `/api/students` | Add a new student | `201 Created` |
| `GET` | `/api/students` | Get all students | `200 OK` |
| `GET` | `/api/students/{id}` | Get student by ID | `200 OK` |
| `PUT` | `/api/students/{id}` | Update student by ID | `200 OK` |
| `DELETE` | `/api/students/{id}` | Delete student by ID | `200 OK` |

### Sample Request & Response (`POST /api/students`)

**Request Body:**
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

**Response (`201 Created`):**
```json
{
  "id": 101,
  "name": "Rahim Ahmed",
  "email": "rahim@gmail.com",
  "department": "CSE",
  "semester": "5th"
}
```

---

## Project Structure

```text
student-management-rest-api/
├── pom.xml
├── README.md
├── REPORT.md
├── test.http
├── postman/
│   └── Student-Management-API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/studentapi/
    │   │   ├── StudentManagementApplication.java
    │   │   ├── controller/
    │   │   │   └── StudentController.java
    │   │   ├── exception/
    │   │   │   ├── ApiErrorResponse.java
    │   │   │   ├── DuplicateStudentException.java
    │   │   │   ├── GlobalExceptionHandler.java
    │   │   │   └── StudentNotFoundException.java
    │   │   ├── model/
    │   │   │   └── Student.java
    │   │   └── service/
    │   │       ├── StudentService.java
    │   │       └── impl/
    │   │           └── StudentServiceImpl.java
    │   └── resources/
    │       └── application.properties
    └── test/
        └── java/com/studentapi/
            ├── controller/
            │   └── StudentControllerTest.java
            └── service/
                └── StudentServiceImplTest.java
```

---

## Running & Testing Locally

### Prerequisites
- **JDK 17+**
- **Maven 3.8+** (or IntelliJ IDEA with built-in Maven)
- **Postman** (for manual API testing and screenshots)

### 1. Run the Spring Boot Application
```bash
git clone https://github.com/antor1112225/student-management-rest-api.git
cd student-management-rest-api
mvn spring-boot:run
```
The server starts on `http://localhost:8080`.

### 2. Run Automated Tests
```bash
mvn test
```

### 3. Test with Postman
1. Open **Postman** → **Import** → select [`postman/Student-Management-API.postman_collection.json`](./postman/Student-Management-API.postman_collection.json).
2. Execute the 5 CRUD requests (`POST`, `GET All`, `GET by ID`, `PUT`, `DELETE`) in order and capture screenshots for your submission.
3. See [`REPORT.md`](./REPORT.md) for the assignment report template ready for your Postman screenshots.
