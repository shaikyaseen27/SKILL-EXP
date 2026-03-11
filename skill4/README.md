# SKILL-4: Spring Dependency Injection — Constructor & Setter Injection

## Overview
Demonstrates Spring IoC using XML-based configuration with both constructor injection and setter injection for a Student-Course relationship.

## Project Structure
```
springcore-student/
├── src/main/java/com/klu/
│   ├── Course.java
│   ├── Student.java
│   └── App.java
├── src/main/resources/applicationContext.xml
├── pom.xml
├── .gitignore
└── README.md
```

## Concepts Covered
- **Constructor Injection** — used for `studentId`, `name`, `year`, and `Course` bean
- **Setter Injection** — used for `email`, `phoneNumber`, and `course` reference
- **Bean wiring** via `applicationContext.xml`

## Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.klu.App"
```

## Expected Output
```
Student ID    : 101
Student Name  : ram
Academic Year : 2026
Email         : ram@klu.edu
Phone Number  : 9876543210
Course        : Spring Framework (6 months)
```
