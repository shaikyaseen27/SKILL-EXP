# SKILL-2: Hibernate CRUD Operations

## Overview
A retail inventory system using Hibernate ORM to perform CRUD operations on a `products` table in MySQL.

## Prerequisites
- Java 17+
- MySQL running locally
- Maven

## Database Setup
```sql
CREATE DATABASE inventory_db;
USE inventory_db;
```

## Configuration
Edit `src/main/resources/hibernate.cfg.xml` and replace `YOUR_PASSWORD` with your MySQL password.

## Project Structure
```
HibernateInventory/
├── src/main/java/com/inventory/
│   ├── entity/Product.java
│   ├── util/HibernateUtil.java
│   ├── dao/ProductDAO.java
│   └── main/App.java
├── src/main/resources/hibernate.cfg.xml
├── pom.xml
├── .gitignore
└── README.md
```

## Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.inventory.main.App"
```

## ID Generation Strategies
- `GenerationType.AUTO` — Hibernate chooses automatically
- `GenerationType.IDENTITY` — Uses MySQL AUTO_INCREMENT
- `GenerationType.SEQUENCE` — Uses a DB sequence
