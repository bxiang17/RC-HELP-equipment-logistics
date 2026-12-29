# Volunteer Equipment Loan & Inventory Logistics System

## Project Roadmap

* [x] **Phase 1 — Foundation:** Project setup, Dockerized PostgreSQL, Flyway migrations, and Equipment CRUD API.
* [ ] **Phase 2 — Loans & Concurrency:** Checkout/return lifecycle, `@Version` optimistic locking, and Testcontainers concurrency tests.
* [ ] **Phase 3 — Security & RBAC:** Spring Security OAuth2/JWT setup with `CLIENT`, `VOLUNTEER`, and `DEPOT_ADMIN` method-level authorization.
* [ ] **Phase 4 — Workflows & Async:** Sanitization state machine (`RETURNED → SANITIZED → AVAILABLE`) and `@Async` waitlist notifications.