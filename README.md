# Employee Management System (Spring Boot + Thymeleaf)

A simple full-stack Employee Management System built with Spring Boot, Thymeleaf, and H2 in-memory DB.

## Features
- CRUD REST APIs at `/api/employees`
- Web UI at `/employees` with list/create/edit/delete
- H2 Console at `/h2-console`

## Prerequisites
- Java 17 or newer installed and on PATH
- Maven is optional (Maven Wrapper included)

## Run (Windows PowerShell)
```
./mvnw.cmd spring-boot:run
```
Then open http://localhost:8080

## Build Jar
```
./mvnw.cmd clean package
```
Run the jar from `target/employee-management-system-0.0.1-SNAPSHOT.jar`.

## API quick test
- GET: `http://localhost:8080/api/employees`
- POST: `http://localhost:8080/api/employees` with JSON body

## Default Data
Two employees are auto-loaded via `data.sql`.