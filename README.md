# My Spring Framework Exercise 16 Project

## What this project does

I made two small Spring Boot applications to practise the basics of Spring. They are separate projects, so I run one at a time.

### App 1: Greeting website

The first app shows a simple web page with the Vistula logo. It also has a plain-text greeting endpoint. I made it to learn how a Spring MVC controller handles browser requests and how a Thymeleaf template displays a page.

Run it from the project folder:

```powershell
cd app1-greeting
mvn spring-boot:run
```

Open `http://localhost:8080/greeting` to see the page, or `http://localhost:8080/hello` for the text greeting. Stop the app with Ctrl+C before starting the other one.

### App 2: Product REST API

The second app is a REST API for products. It lets me create, view, update, and delete products. I made it to practise REST endpoints, Spring Data JPA, and storing data in an in-memory H2 database. Swagger UI lets me try the requests in a browser.

Run it from the project folder:

```powershell
cd app2-product-api
mvn spring-boot:run
```

Open `http://localhost:8080/swagger-ui/index.html` to test the API. The endpoints are under `/api/v1/products`. The H2 database is in memory, so its data is cleared when the app stops.

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer

The source folders are included here so I can read, run, and explain how each app works.
