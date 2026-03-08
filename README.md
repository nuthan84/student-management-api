# student-management-api
Spring Boot REST API with JWT Authentication

# Student Management API

A REST API built with Spring Boot

## Technologies Used
- Java 17
- Spring Boot 3.x
- MySQL Database
- Spring Security + JWT
- Lombok
- Validation

## Features
- CRUD operations for Students
- JWT Authentication
- Register and Login system
- Exception Handling
- Input Validation

## API Endpoints

### Auth
- POST /auth/register - Register new user
- POST /auth/login - Login and get JWT token

### Students (Protected - need JWT token)
- GET /students - Get all students
- GET /students/{id} - Get student by ID
- POST /students - Add new student
- PUT /students/{id} - Update student
- DELETE /students/{id} - Delete student
