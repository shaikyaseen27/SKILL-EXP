# SKILL-3: HQL Lab — Sorting, Pagination & Aggregates

## Overview
Advanced HQL operations on the `products` table from SKILL-2, covering sorting, pagination, filtering, and aggregate functions.

## Prerequisites
- SKILL-2 database (`inventory_db`) set up and running
- Java 17+, Maven, MySQL

## Configuration
Edit `src/main/resources/hibernate.cfg.xml` with your MySQL password.

## Project Structure
```
HibernateHQL/
├── src/main/java/com/inventory/
│   ├── entity/Product.java
│   ├── util/HibernateUtil.java
│   └── hql/
│       ├── ProductDataLoader.java
│       ├── SortingQueries.java
│       ├── PaginationQueries.java
│       ├── FilterQueries.java
│       ├── AggregateQueries.java
│       └── App.java
├── src/main/resources/hibernate.cfg.xml
├── pom.xml
├── .gitignore
└── README.md
```

## Run
```bash
mvn compile
mvn exec:java -Dexec.mainClass="com.inventory.hql.App"
```
