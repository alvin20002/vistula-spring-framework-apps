# First Two Spring Framework Apps

## Purpose

This project contains two small Spring applications for Exercise 16. The first demonstrates a web page and a plain-text response. The second demonstrates a REST API that stores products in an in-memory database.

## Why the source code is visible

The GitHub repository is private. You can see its code because you are signed in to the account that owns it. People who are not invited to the private repository cannot view its files. The source code is included so you can inspect how the apps work, run them, and explain their structure.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

## App 1: Spring MVC greeting

From the project folder, run:

```powershell
cd app1-greeting
mvn spring-boot:run
```

Open `http://localhost:8080/hello` for a plain-text response. Open `http://localhost:8080/greeting` for the Thymeleaf page with the Vistula logo.

## App 2: Product REST API

Stop the first app, then run:

```powershell
cd app2-product-api
mvn spring-boot:run
```

The API provides create, read, update, and delete operations under `/api/v1/products`. Swagger UI is at `http://localhost:8080/swagger-ui/index.html`, and the OpenAPI description is at `http://localhost:8080/v3/api-docs`.

The H2 console is at `http://localhost:8080/console`. Use JDBC URL `jdbc:h2:mem:testdb`, username `sa`, and a blank password. The database is in memory, so its data is cleared when the app stops.

### Example request

```http
POST http://localhost:8080/api/v1/products
Content-Type: application/json

{"name":"Notebook"}
```

Use the returned `id` with `GET /api/v1/products/{id}`, `PUT /api/v1/products/{id}`, or `DELETE /api/v1/products/{id}`. `GET /api/v1/products` returns all products. A missing product ID returns a 404 response.
