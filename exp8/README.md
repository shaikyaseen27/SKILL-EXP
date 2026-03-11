# Experiment-8: Course Management API via ResponseEntity

## Overview
A Spring Boot REST API for managing courses using JPA (MySQL) and `ResponseEntity` for proper HTTP response handling.

## Prerequisites
- Java 17+, Maven, MySQL

## Database Setup
```sql
CREATE DATABASE coursedb;
```

## Configuration
Edit `src/main/resources/application.properties`:
- Set `spring.datasource.password` to your MySQL password

## API Endpoints

| Method | Endpoint              | Description         |
|--------|-----------------------|---------------------|
| POST   | /courses              | Add a new course    |
| GET    | /courses              | Get all courses     |
| GET    | /courses/{id}         | Get course by ID    |
| PUT    | /courses/{id}         | Update a course     |
| DELETE | /courses/{id}         | Delete a course     |
| GET    | /courses/search/{title} | Search by title   |

## Sample Request (POST /courses)
```json
{
  "courseId": 1,
  "title": "Spring Boot",
  "duration": "3 months",
  "fee": 5000.0
}
```

## Run
```bash
mvn spring-boot:run
```
