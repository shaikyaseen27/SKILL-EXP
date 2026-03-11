# SKILL-5: Spring Autowiring with @Autowired

## Overview
Demonstrates Spring annotation-based dependency injection using `@Autowired`, `@Component`, and `context:component-scan`.

## Project Structure
```
Spring-Autowiring/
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
- `@Component` — marks a class as a Spring-managed bean
- `@Autowired` — injects the `Course` bean into `Student` automatically
- `context:component-scan` — enables annotation scanning

## Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.klu.App"
```

## Expected Output
```
Student ID   : 10
Student Name : Divya
Gender       : Female
Course       : Course [id=301, course=Spring Core, dateOfCompletion=25-Jan-2026]
```
