# TalentFlow — Modular Backend & REST API Service

Modular Java (Spring Boot 3) recruiting & applicant-tracking REST API backed by **6 normalized PostgreSQL tables**, **24 REST API endpoints**, **centralized exception handling**, **Docker containerization**, and a **26-case Postman API edge-case test collection**.

## Architecture
- **Controller Layer (`controller/`)**: Thin HTTP request/response handlers with Bean Validation (`@Valid`) across 6 resources.
- **Service Layer (`service/`)**: Business logic, duplicate-record protection, and enforced application state-machine transitions (`APPLIED -> SCREENING -> INTERVIEW -> OFFER -> HIRED / REJECTED`).
- **Data-Access Layer (`repository/`)**: Spring Data JPA repositories mapped to 6 normalized PostgreSQL tables (`departments`, `users`, `jobs`, `candidates`, `applications`, `interviews`).
- **Centralized Exception Handling (`exception/GlobalExceptionHandler.java`)**: `@RestControllerAdvice` returning consistent JSON error responses (`400`, `404`, `409`, `422`, `500`).
- **Postman Suite (`postman/TalentFlow_API_Tests.postman_collection.json`)**: 26 automated edge-case and happy-path tests ready to import into Postman or run via Newman.

## Quick Start (Docker Compose)
```bash
docker compose up --build
```
API will be live at `http://localhost:8080/api/v1`.

## Local Maven Run (Java 17 + PostgreSQL)
```bash
export SPRING_DATASOURCE_URL=jdbc:postgresql://localhost:5432/talentflow
export SPRING_DATASOURCE_USERNAME=talentflow
export SPRING_DATASOURCE_PASSWORD=talentflow_pass
mvn spring-boot:run
```

## Run Postman Edge-Case Tests
1. Import `postman/TalentFlow_API_Tests.postman_collection.json` into Postman.
2. Set collection variable `baseUrl` = `http://localhost:8080`.
3. Click **Run Collection** (or run via CLI: `newman run postman/TalentFlow_API_Tests.postman_collection.json`).

See `docs/API_ENDPOINTS.md` for the full 24-endpoint reference.
