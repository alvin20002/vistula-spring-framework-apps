# First Two Spring Framework Apps

## Purpose

This project contains two small Spring Boot applications for Exercise 16. Their purpose is to practise handling browser requests with Spring MVC and building a REST API with Spring Data JPA.

## App 1: Greeting website

The first app displays a greeting page with the Vistula logo and also provides a plain-text greeting endpoint. It demonstrates how a Spring MVC controller handles requests and how a Thymeleaf template displays a web page.

### Greeting page

![Greeting page showing the Vistula logo](https://github.com/user-attachments/assets/26478d5d-f73c-461e-8844-1feb43e78ec6)

## App 2: Product REST API

The second app manages products with create, read, update, and delete operations. It uses Spring Data JPA with an in-memory H2 database. Swagger UI provides a browser interface for trying the API endpoints under `/api/v1/products`. The database data is cleared when the app stops.

### Creating a product

This screenshot shows a successful request that creates a Notebook product and returns its ID and name.

![Swagger UI successfully creates a Notebook product](https://github.com/user-attachments/assets/248e8e20-c365-4381-bc4a-928b7b77f97a)
