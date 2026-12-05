# Mobile Phone Store – RESTful Web Service

A backend REST API for managing a mobile phone store: products, customers, addresses, orders and payments.
Built with **Java 17**, **Spring Boot 3.0**, **Spring Data JPA**, **MySQL** and **Maven**, using a classic
layered architecture (Controller → Service → Repository).

> University project for the course *Programming Languages* (Informatics, Academy of Vocational Studies Šumadija – Kragujevac).
> The full written report (in Serbian) is in [`docs/Seminarski_rad_REST_servis.pdf`](docs/Seminarski_rad_REST_servis.pdf).
> Srpska verzija: [README.sr.md](README.sr.md)

## Features

- CRUD for **products** (specs: model, color, screen, CPU/GPU, RAM/ROM, cameras, battery, price, stock), **customers** and **addresses**
- **Orders** with multiple products and quantities; price at time of ordering is stored per item
- Stock is checked and reduced when ordering, and **restored when an order is cancelled**
- Order status (`U_OBRADI`, `POSLATA`, `ISPORUCENA`) and payment status (`PLACENO`, `NEPLACENO`); payment method (`KARTICA`, `PAYPAL`, `GOTOVINA`)
- Defaults applied automatically on new orders (`@PrePersist`): status, payment status, creation date
- **DTOs** expose only the data the client needs (orders, statuses, payments)
- **Logging** of operations via SLF4J (see the console screenshot below)
- **Multithreading**: a background thread started on application startup prints all order statuses after 5 seconds
- All endpoints tested manually with **Postman** (JSON in/out)

## Tech stack

| Area | Technology |
|---|---|
| Language | Java 17 |
| Framework | Spring Boot 3.0.0 (Web, Data JPA) |
| Database | MySQL (Hibernate, `ddl-auto=update`) |
| Build | Maven |
| Other | Lombok, Jackson, Spring DevTools |
| Testing | Postman |

## Architecture

```
com.start
├── controller   REST endpoints (@RestController)
├── service      business logic (interfaces + *Impl)
├── dao          Spring Data JPA repositories
├── entity       JPA entities (+ Enums)
├── dto          data transfer objects
└── startup      StatusPrinter – background thread on startup
```

Client (Postman) → **Controller** → **Service** → **Repository** → **MySQL**

## Database

Five tables: `adresa`, `kupac`, `narudzbina`, `proizvod` and the join table `pomocna` (order items).

- `adresa` 1 — N `kupac`
- `kupac` 1 — N `narudzbina`
- `narudzbina` N — M `proizvod` (via `pomocna`, which also stores quantity and price)

![Database diagram](docs/screenshots/database-diagram.png)

## Getting started

**Requirements:** JDK 17, Maven, MySQL (e.g. via XAMPP/WAMP or Docker)

1. Create an empty database:
   ```sql
   CREATE DATABASE prodavnica;
   ```
2. Check credentials in `src/main/resources/application.properties` (defaults: user `root`, empty password, port 3306).
   Tables are created automatically by Hibernate on first start.
3. Run:
   ```bash
   mvn spring-boot:run
   ```
4. The API is available at `http://localhost:8080`.

## API overview

Every resource follows the same pattern (shown for `/adresa`):

| Method | Endpoint | Description |
|---|---|---|
| GET | `/adresa/` | List all |
| GET | `/adresa/{id}` | Get by ID |
| POST | `/adresa/create` | Create (JSON body) |
| PATCH | `/adresa/update/{id}` | Update |
| DELETE | `/adresa/delete/{id}` | Delete |

Resource-specific endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/kupac/{username}` | Find customer by username |
| POST | `/kupac/create-direct` | Create a customer |
| POST | `/kupac/create` | Attach an existing address to a customer (`{"username": "...", "adresaId": 1}`) |
| GET | `/proizvod/{naziv}` | Find product by name |
| GET | `/narudzbina/{id}/proizvodi` | List products in an order |
| POST | `/narudzbina/naruci` | Add product to an order (`{"narudzbinaId": 1, "proizvodId": 2, "kolicina": 3}`) |
| DELETE | `/narudzbina/{id}/otkazi` | Cancel an order and restore stock |
| GET | `/narudzbina/statusi` | Order statuses |
| GET | `/narudzbina/placanja` | Payment statuses |

Example – create an address:

```http
POST /adresa/create
Content-Type: application/json

{ "grad": "Novi Sad", "ulica": "Nebitna", "stan": 7, "postanskiBr": 3000 }
```

## Screenshots

| GET all | POST create |
|---|---|
| ![GET](docs/screenshots/postman-get-adresa-all.png) | ![POST](docs/screenshots/postman-post-adresa-create.png) |

Application logging:

![Logging](docs/screenshots/console-logging.png)

More Postman screenshots are in [`docs/screenshots`](docs/screenshots).

## Known limitations / possible improvements

This was my first Spring Boot project, so there are things I would do differently today:

- [ ] Add authentication (Spring Security) and **hash passwords** – currently `Kupac.password` is stored as plain text
- [ ] Global exception handling (`@ControllerAdvice`) with proper HTTP status codes instead of `RuntimeException`
- [ ] Bean validation (`@Valid`) on request bodies
- [ ] Unit and integration tests (JUnit 5, Mockito, Testcontainers) in addition to manual Postman testing
- [ ] Export a Postman collection and add OpenAPI/Swagger documentation
- [ ] Dockerfile + `docker-compose.yml` with MySQL
- [ ] Money as `BigDecimal` instead of `int`

## Author

**Marko Praštalo** – Informatics student, aspiring junior backend developer (Java, Spring Boot, databases).
