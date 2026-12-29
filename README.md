# EBIP

A REST API for managing trading partners, built with Spring Boot. I'm building it to learn backend development with Java, one concept at a time.

## Features

- Create, view, update and delete partners
- Input validation with clear error messages
- Duplicate email check
- One place that turns errors into JSON responses
- Notification service with email, SMS and WhatsApp versions (for now they only print to the console)

## Built with

Java 21, Spring Boot 4, Spring Data JPA, PostgreSQL and Maven

## API

| Method | Path | What it does |
| --- | --- | --- |
| `POST` | `/createPartner` | Create a partner |
| `GET` | `/partners/{id}` | Get one partner |
| `PUT` | `/updatePartner/{id}` | Update a partner |
| `DELETE` | `/deletePartner/{id}` | Delete a partner |
| `GET` | `/partners?status=ACTIVE` | Placeholder: returns the status you send |

Example body for create and update:

```json
{
  "name": "Acme Traders",
  "email": "orders@acme.example",
  "status": "ACTIVE"
}
```

All three fields are required. The name must be 3 to 30 characters and the email must be valid. Partner ids start at 101.

| Error | Status |
| --- | --- |
| Validation failed | `400` |
| Partner not found | `404` |
| Email already used | `409` |

## Project structure

```text
src/main/java/com/sabari/backendjourney
├── controller   REST endpoints
├── service      Business logic and notifications
├── repositary   Partner storage (in memory)
├── entity       Database mapping
├── model        Partner class
├── dto          Request and response objects
└── exception    Custom exceptions and error handling
```

## Status

This is a learning project and still in progress. Partners are kept in memory, so they are lost when the app stops. Saving them to PostgreSQL is the part I'm working on now, so the app may not start cleanly yet.

## How to run

You need JDK 21 and PostgreSQL.

1. Create a database called `ebip_db`.
2. Create a file called `local.properties` in the project folder with your database password:

   ```properties
   spring.datasource.password=your_password
   ```

   The username is `postgres`. You can change it in `application.properties`.
3. Start the app:

   ```bash
   ./mvnw spring-boot:run
   ```

The API runs at `http://localhost:8080`.
