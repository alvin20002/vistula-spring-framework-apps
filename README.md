# First Two Spring Framework Apps

This repository contains the two applications from exercise 16.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

## App 1: Spring MVC greeting

```powershell
cd app1-greeting
mvn spring-boot:run
```

Open `http://localhost:8080/hello` for the `@ResponseBody` response and `http://localhost:8080/greeting` for the Thymeleaf page with the Vistula logo.

## App 2: Product REST API

Stop the first app, then run:

```powershell
cd app2-product-api
mvn spring-boot:run
```

Swagger UI is at `http://localhost:8080/swagger-ui/index.html`, OpenAPI JSON at `http://localhost:8080/v3/api-docs`, and the H2 console at `http://localhost:8080/console` (JDBC URL: `jdbc:h2:mem:testdb`, user: `sa`, blank password).

### Example requests

Create a product:

```http
POST http://localhost:8080/api/v1/products
Content-Type: application/json

{"name":"Notebook"}
```

Then use the returned `id` with `GET /api/v1/products/{id}`, `PUT /api/v1/products/{id}` with `{"name":"Updated notebook"}`, or `DELETE /api/v1/products/{id}`. `GET /api/v1/products` returns all products. Missing product IDs return a clear 404 response.

The H2 database is in memory, so its data is cleared when the application stops.

## Presentation preparation

See `presentation-questions.pdf` in the repository root for short questions and answers, including why the empty `ProductRepository` interface still has database methods.
