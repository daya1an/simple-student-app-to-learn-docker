Here is a brief documentation for your Spring Boot Student App project.

---

# Student App Documentation

## Overview

A Spring Boot application for managing student data, using PostgreSQL as the database. The app exposes REST endpoints to interact with student records.

## Technologies

- Java
- Spring Boot
- Gradle
- PostgreSQL
- Docker & Docker Compose

## Project Structure

- `src/main/java/com/demo/student_app/Student.java` — Student entity class
- `src/main/java/com/demo/student_app/StudentController.java` — REST controller
- `docker-compose.yml` — Docker Compose configuration

## Setup

### 1. Database Initialization

Create a file named `init.sql` in your project root with:

```sql
CREATE TABLE student (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    age INT
);
```

Update `docker-compose.yml` to mount this file:

```yaml
volumes:
  - ./init.sql:/docker-entrypoint-initdb.d/init.sql
```

### 2. Running the Application

1. Build the app:  
   `./gradlew build`

2. Start services:  
   `docker-compose up --build`

3. The app runs on `http://localhost:1111`

## API Endpoints

- `GET /getStudents` — Returns a list of students

## Environment Variables

- `POSTGRES_USER`: postgres
- `POSTGRES_PASSWORD`: student123
- `POSTGRES_DB`: student

## Troubleshooting

- **relation "student" does not exist**: Ensure the table is created via `init.sql`.
- **Whitelabel Error Page**: Check for constructor issues in `Student.java`.

---

This document covers setup, structure, and usage for your project.