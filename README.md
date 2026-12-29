# Volunteer Equipment Loan & Inventory Logistics System

A Spring Boot and PostgreSQL backend for managing volunteer-run equipment loans, inventory tracking, and sanitization workflows—featuring OAuth2/JWT role-based access control, optimistic locking for concurrent checkouts, event-driven waitlist notifications, and Testcontainers integration testing.

---

## Overview

The **Volunteer Equipment Loan & Inventory Logistics System** is a RESTful backend service designed to help volunteer-operated depots track medical or community equipment across its full lifecycle—from checkout and return to sanitization and restocking.

## Key Features

* **Role-Based Access Control (RBAC):** Stateless authentication and authorization using Spring Security and OAuth2/JWT, enforcing distinct permissions for:
  * **Clients:** Browse catalog, view own active loans, and join waitlists.
  * **Volunteers:** Process equipment checkouts and returns.
  * **Depot Admins:** Manage inventory lifecycle, execute sanitization transitions, and oversee operations.
* **Concurrency-Safe Checkouts:** Uses JPA optimistic locking (`@Version`) on PostgreSQL to prevent race conditions when multiple requests attempt to check out the last available item simultaneously, returning clean `409 Conflict` responses via RFC 7807 `ProblemDetail`.
* **Sanitization State Machine & Async Waitlists:** Enforces strict inventory state transitions (`CHECKED_OUT → RETURNED → SANITIZED → AVAILABLE`) and uses Spring Application Events (`@TransactionalEventListener(AFTER_COMMIT)` + `@Async`) to notify waitlisted clients in the background once an item becomes available.
* **Production-Style Database & Testing:** Manages schema evolution with versioned Flyway migrations and runs automated integration and multi-threaded concurrency tests against a real PostgreSQL instance using Docker and Testcontainers.

## Tech Stack

* **Backend:** Java 21, Spring Boot 3, Spring Web, Spring Data JPA, Spring Security (OAuth2 Resource Server / JWT)
* **Database & Migrations:** PostgreSQL 16, Flyway
* **Infrastructure & Testing:** Docker, Docker Compose, JUnit 5, Testcontainers

---

## Prerequisites

* **Java 21** (JDK 21)
* **Docker** & **Docker Compose** (for local PostgreSQL and Testcontainers)
* **Maven** (or use the included `./mvnw` wrapper)

---

## Getting Started

### 1. Clone the repository
```bash
git clone https://github.com/<your-username>/equipment-logistics.git
cd equipment-logistics
```

### 2. Start PostgreSQL with Docker Compose
```bash
docker compose up -d
```
Verify the container is healthy:
```bash
docker ps
```

### 3. Run the application
```bash
./mvnw spring-boot:run
```
*(On Windows PowerShell/CMD, run `.\mvnw.cmd spring-boot:run`.)*

Flyway will automatically apply all database migrations on startup, and the API will be available at `http://localhost:8080`.

### 4. Stop the database
```bash
docker compose down
```
*(To wipe all local database data and start fresh, run `docker compose down -v`.)*

---

## Project Roadmap

* [x] **Phase 1 — Foundation:** Project setup, Dockerized PostgreSQL, Flyway migrations, and Equipment CRUD API.
* [ ] **Phase 2 — Loans & Concurrency:** Checkout/return lifecycle, `@Version` optimistic locking, and Testcontainers concurrency tests.
* [ ] **Phase 3 — Security & RBAC:** Spring Security OAuth2/JWT setup with `CLIENT`, `VOLUNTEER`, and `DEPOT_ADMIN` method-level authorization.
* [ ] **Phase 4 — Workflows & Async:** Sanitization state machine (`RETURNED → SANITIZED → AVAILABLE`) and `@Async` waitlist notifications.