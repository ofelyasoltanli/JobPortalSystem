## Job Portal System

A backend REST API for a job portal application. Built with Spring Boot and PostgreSQL, secured with JWT authentication.

## Tech Stack

- Java 17
- Spring Boot
- Spring Security + JWT
- PostgreSQL 16
- Spring Data JPA / Hibernate
- MapStruct
- Swagger UI (Springdoc OpenAPI)
- Gradle
- Lombok

## Getting Started

**Requirements:** Java 17+, PostgreSQL 16

**Database setup:**
```sql
CREATE USER admin1 WITH PASSWORD 'admin1';
CREATE DATABASE postgres_job OWNER admin1;
GRANT ALL PRIVILEGES ON DATABASE postgres_job TO admin1;
```

**application.properties:**
```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/postgres_job
spring.datasource.username=admin1
spring.datasource.password=admin1
spring.jpa.hibernate.ddl-auto=update
server.port=8080
```

**Run:**
```bash
./gradlew bootRun
```

## API Documentation

```
http://localhost:8080/swagger-ui/index.html
```

## Authentication

Login through `/api/v1/auths/**` to get a JWT token, then pass it in the header:
```
Authorization: Bearer <token>
```
Public routes don't require a token. All other endpoints expect a valid JWT.

## Project Structure

```
src/main/java/org/example/jobportalsystem/
├── config/
├── controller/
├── service/
│   └── security/
├── repository/
├── model/
└── dto/
```