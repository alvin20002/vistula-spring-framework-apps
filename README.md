# First Two Spring Framework Apps

## Purpose

This project contains two small Spring Boot apps for Exercise 16. I made them to practise handling web requests with Spring MVC and building a REST API with Spring Data JPA.

## App 1: Greeting website

The first app shows a greeting page with the Vistula logo. It also has a plain-text greeting endpoint. This app demonstrates a Spring MVC controller and a Thymeleaf page.

Run it from the project folder:

```powershell
cd app1-greeting
mvn spring-boot:run
```

Open [http://localhost:8080/greeting](http://localhost:8080/greeting) to see the page. The plain-text endpoint is [http://localhost:8080/hello](http://localhost:8080/hello).

## App 2: Product REST API

The second app lets me create, view, update, and delete products. It uses Spring Data JPA with an in-memory H2 database. I can try the requests in Swagger UI.

Run it after stopping App 1 with Ctrl+C:

```powershell
cd app2-product-api
mvn spring-boot:run
```

Open [Swagger UI](http://localhost:8080/swagger-ui/index.html). The API endpoints are under `/api/v1/products`. The database is in memory, so its data is cleared when the app stops.

## Screenshots showing the apps in action

### App 1: Greeting page

The page displays the greeting and Vistula logo.

![Greeting page showing the Vistula logo](https://github.com/user-attachments/assets/26478d5d-f73c-461e-8844-1feb43e78ec6)

### App 2: Creating a product

This screenshot shows a successful POST request creating a Notebook product. The response includes the new product ID and name.

![Swagger UI successfully creates a Notebook product](https://github.com/user-attachments/assets/248e8e20-c365-4381-bc4a-928b7b77f97a)

## Requirements

- Java 17 or newer
- Maven 3.6.3 or newer
