# Spring Boot Security Task

# My name: AKINTOYE TEMITOPE BENEDICT
# Owner: AKINTOYE TEMITOPE BENEDICT

## Overview

This repository demonstrates a modular Spring Boot solution for authentication and authorization. It is designed for reusability and clean architecture. The solution consists of two modules:

1. **security** – A reusable Spring Boot starter library providing authentication, JWT-based authorization, exception handling, and logging.
2. **akintoye** – A sample Spring Boot application consuming the starter, with endpoints demonstrating public, authenticated, and role-restricted access.

---

## Code Architecture

- **security**:
    - Auto-configuration via Spring Boot mechanisms
    - JWT token creation and validation
    - Role-based access control
    - Common error handling (401/403)
    - Logging of authenticated user and endpoint

- **akintoye**:
    - Demonstrates starter usage
    - Endpoints:
        - `GET /api/public/health` – public
        - `GET /api/user/me` – authenticated
        - `GET /api/admin/users` – requires `ROLE_ADMIN`


## Building & Running

### Prerequisites

- Java 24+
- Maven 3.8+
- Git

### Clone the repository

```bash
git clone <repo-url>
cd spring-boot-security-task

Build the projetct
mvn clean install

sample request

curl http://localhost:8081/api/public/health

response
{
  "status": "UP"
}


login

request
POST http://localhost:8080/api/auth/login
Content-Type: application/json

{
  "username": "admin",
  "password": "admin123"
}

response
{
  "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6..."
}

