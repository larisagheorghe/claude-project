# Architecture

A fullstack e-commerce platform: Spring Boot REST API, Angular SPA, PostgreSQL database.

```
claude-project/
├── onlineshopapi/          # Spring Boot backend (Java 21)
├── onlineshopui/           # Angular 21 frontend
└── docker/development/     # PostgreSQL 18 via Docker Compose
```

---

## Backend

**Stack:** Java 21 · Spring Boot 4.0.3 · Maven · Flyway · Spring Security + JWT

Organized in a strict layered architecture: Controller → Service → Repository → DB. DTOs and mappers decouple the API contract from JPA entities.

```
src/main/java/msg/onlineshopapi/
├── controller/     # REST endpoints
├── dto/mapper/     # Entity ↔ DTO transformation
├── model/          # JPA entities
├── repository/     # Spring Data interfaces
├── service/        # Business logic
│   └── strategy/   # Pluggable order fulfillment
├── security/       # JWT filter, Spring Security config
├── exception/      # Global exception handler
└── config/         # OpenAPI/Swagger
```

### API endpoints

| Controller | Routes |
|---|---|
| `AuthController` | `POST /auth/login`, `POST /auth/register`, `GET /auth/profile` |
| `ProductController` | `GET/POST /products`, `GET/PUT/DELETE /products/{id}` |
| `ProductCategoryController` | `GET /categories`, `GET /categories/{id}` |
| `OrderController` | `POST /orders`, `GET /orders`, `GET /orders/{id}` |

Base URL: `http://localhost:3000/api` · Swagger UI: `/api/swagger-ui.html`

### Data model

| Entity | Key fields |
|---|---|
| `User` | UUID, email (unique), BCrypt password, role (`ADMIN`/`USER`) |
| `Product` | UUID, name, price, weight, imageUrl, category FK |
| `ProductCategory` | UUID, name, description |
| `Order` | UUID, user FK, createdAt, embedded shipping address |
| `OrderDetail` | composite PK (orderId + productId), shippedFromId FK, quantity |
| `Stock` | composite PK (productId + locationId), quantity |
| `Location` | UUID, name, country, city, county, streetAddress |

### Order fulfillment strategy

Swap strategies at config time via `app.order.strategy` — no code change required.

| Value | Behaviour |
|---|---|
| `SINGLE_LOCATION` (default) | Fulfils all items from one warehouse |
| `MOST_ABUNDANT` | Fulfils each item from the location with highest stock |

### Security

- JWT filter (`JwtAuthFilter`) validates tokens on every request
- Role-based access via `@PreAuthorize` — `ADMIN` gets full product CRUD, `USER` gets browse/cart/orders
- Public routes: `/auth/**`, Swagger UI
- CORS origins configured via `CORS_ALLOWED_ORIGINS` env var

### Database migrations

Flyway runs automatically on startup. JPA runs in `validate` mode — schema must match migrations exactly.

| File | Contents |
|---|---|
| `V1__create_tables.sql` | Schema: 7 tables with UUID PKs |
| `V1.1__populate_mock_data.sql` | Seed data for local development |

---

## Frontend

**Stack:** Angular 21 · TypeScript 5.9 · Tailwind CSS 4 · Vitest

Standalone components (no NgModules). Feature modules are lazy-loaded. Angular Signals manage reactive state.

```
src/app/
├── clib/       # Shared components: navbar, modal, card, spinner, notification, icon
├── core/       # DI tokens, constants, MSW mock handlers, shared types
└── features/   # Lazy-loaded: auth, products, cart, orders
```

### Routing

| Path | Guard |
|---|---|
| `/auth/login`, `/auth/register` | `guestGuard` — redirects if already authenticated |
| `/products`, `/products/:id` | `authGuard` |
| `/products/create`, `/products/:id/edit` | `authGuard` + `rolesGuard(ADMIN)` |
| `/cart/overview`, `/orders/**` | `authGuard` |

### Authentication flow

1. `POST /auth/login` returns a JWT
2. `auth.service` stores the token in `localStorage`
3. `AuthTokenInterceptor` appends `Authorization: Bearer {token}` to every request
4. `authGuard` / `rolesGuard` enforce access; `guestGuard` blocks authenticated users from login/register

### Mock mode

Run `npm run start:mock` to develop without a backend. `MockApiInterceptor` intercepts requests and returns data from `core/mocks/` — no backend process required.

### Build configurations

| Config | API target | Optimised |
|---|---|---|
| `development` | `http://localhost:3000/api` | No |
| `mock` | MSW interceptor | No |
| `production` | `${API_URL}` env var | Yes (500 kB budget) |

---

## Database

PostgreSQL 18 via Docker Compose (`docker/development/docker-compose.yml`).

| Setting | Value |
|---|---|
| Host | `localhost:5433` |
| Database | `shopdb` |
| User / Password | `shopuser` / `shoppassword` |
| Schema | `onlineshop` |

Data persists in the `shop-data-volume` Docker volume across container restarts.
