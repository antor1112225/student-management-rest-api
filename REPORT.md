# Assignment Report: Student Management REST API Using Spring Boot

---

## 1. Introduction

This assignment implements a RESTful web service for **Student Management** using **Java 17** and **Spring Boot 3.2.5** (`Spring Web` and `Spring Validation`). The application exposes standard HTTP CRUD endpoints (`POST`, `GET`, `PUT`, `DELETE`) under `/api/students` to create, retrieve, update, and delete student records (`id`, `name`, `email`, `department`, `semester`).

To keep deployment self-contained without requiring an external database server, student records are managed in an in-memory, insertion-ordered `LinkedHashMap<Long, Student>` inside the service layer with synchronized access. In addition to core CRUD requirements, the project implements structured `ResponseEntity` responses, HTTP status codes (`200 OK`, `201 Created`, `400 Bad Request`, `404 Not Found`, `409 Conflict`), Bean Validation (`@Valid`), and centralized error handling via `@RestControllerAdvice`.

---

## 2. Project Structure

The codebase follows a clean three-layer Spring Boot architecture inspired by [`rahmanziaur/TestSpringREST`](https://github.com/rahmanziaur/TestSpringREST):

```text
student-management-rest-api/
├── pom.xml                                       # Maven build configuration (Spring Web, Validation, Test)
├── postman/
│   └── Student-Management-API.postman_collection.json
└── src/
    ├── main/
    │   ├── java/com/studentapi/
    │   │   ├── StudentManagementApplication.java # Spring Boot entry point
    │   │   ├── model/
    │   │   │   └── Student.java                  # Student POJO with Jakarta validation constraints
    │   │   ├── service/
    │   │   │   ├── StudentService.java           # Service interface
    │   │   │   └── impl/StudentServiceImpl.java  # HashMap-backed CRUD & validation logic
    │   │   ├── controller/
    │   │   │   └── StudentController.java        # @RestController for /api/students
    │   │   └── exception/
    │   │       ├── ApiErrorResponse.java         # JSON error payload
    │   │       ├── DuplicateStudentException.java
    │   │       ├── StudentNotFoundException.java
    │   │       └── GlobalExceptionHandler.java   # @RestControllerAdvice exception mapper
    │   └── resources/
    │       └── application.properties            # Server port (8080) and application name
    └── test/java/com/studentapi/
        ├── controller/StudentControllerTest.java
        └── service/StudentServiceImplTest.java
```

---

## 3. API Endpoint Descriptions

Base URL: `http://localhost:8080/api/students`

| Method | Endpoint | Purpose | Request Body | Response Status |
| :--- | :--- | :--- | :--- | :--- |
| `POST` | `/api/students` | Add a new student | JSON (`id`, `name`, `email`, `department`, `semester`) | `201 Created` (or `400`/`409`) |
| `GET` | `/api/students` | Retrieve all students | None | `200 OK` (JSON array) |
| `GET` | `/api/students/{id}` | Retrieve student by ID | None | `200 OK` (or `404 Not Found`) |
| `PUT` | `/api/students/{id}` | Update existing student | JSON (`name`, `email`, `department`, `semester`) | `200 OK` (or `400`/`404`) |
| `DELETE` | `/api/students/{id}` | Delete student by ID | None | `200 OK` (or `404 Not Found`) |

---

## 4. Postman Testing & Screenshots Checklist

Import `postman/Student-Management-API.postman_collection.json` into **Postman** after starting the app (`mvn spring-boot:run`), then run and capture screenshots of all five operations:

1. **POST `/api/students` (Add Student)** — Send sample JSON for ID `101` (`Rahim Ahmed`, `rahim@gmail.com`, `CSE`, `5th`); verify `201 Created`.
   - *[Insert Postman Screenshot 1: POST /api/students]*
2. **GET `/api/students` (View All Students)** — Verify `200 OK` returning the JSON array containing student `101`.
   - *[Insert Postman Screenshot 2: GET /api/students]*
3. **GET `/api/students/101` (View Student by ID)** — Verify `200 OK` returning student `101` JSON object.
   - *[Insert Postman Screenshot 3: GET /api/students/101]*
4. **PUT `/api/students/101` (Update Student)** — Update department/semester and verify `200 OK` with updated JSON.
   - *[Insert Postman Screenshot 4: PUT /api/students/101]*
5. **DELETE `/api/students/101` (Delete Student)** — Verify `200 OK` confirmation message (`Student deleted successfully with id: 101`).
   - *[Insert Postman Screenshot 5: DELETE /api/students/101]*

---

## 5. Conclusion

The **Student Management REST API** demonstrates how Spring Boot eliminates boilerplate servlet configuration and enables rapid development of layered RESTful services. By combining `@RestController`, `ResponseEntity`, Bean Validation, `@RestControllerAdvice`, and an in-memory `LinkedHashMap` store, the application satisfies all functional, technical, and bonus requirements while remaining straightforward to test via Postman and automated JUnit/MockMvc tests.
