# First Java CRUD – REST API

A Java **CRUD** (Create, Read, Update, Delete) application for managing customers, built with **Java**, **Spring Boot** and **Vaadin**, extended with a **REST API** that exchanges data in **JSON**.

The Vaadin web page and the REST API use the same `CustomerRepository`, so they work on the **same application data**: a customer created through the API appears in the Vaadin table, and the other way round.

**Author:** Mohamed Ayad
**Student ID:** 73180

This project continues my previous assignment, First Java CRUD (based on the Spring guide [Creating CRUD UI with Vaadin](https://spring.io/guides/gs/crud-with-vaadin/)).

---

## Technologies

| Technology | Version | Purpose |
|---|---|---|
| Java | 21 | Programming language |
| Spring Boot | 4.1.1 | Application framework |
| Spring Web MVC | (Spring Boot managed) | REST controllers and JSON |
| Spring Data JPA | (Spring Boot managed) | Saving and reading data from the database |
| H2 Database | (Spring Boot managed) | In-memory database |
| Vaadin | 25.3.2 | Web user interface written in Java |
| Maven | Wrapper included | Build tool |

## Project structure

```
src/main/java/com/example/crudwithvaadin/
├── CrudWithVaadinApplication.java   # Starts the app and loads 5 sample customers
├── Customer.java                    # JPA entity: id, firstName, lastName
├── CustomerRepository.java          # Spring Data repository (CRUD + filters)
├── CustomerRestController.java      # REST API: /api/customers
├── InfoController.java              # REST API: /api/info
├── StatisticsController.java        # REST API: /api/customers/statistics (by my partner)
├── MainView.java                    # Vaadin page: grid, filter field, "New customer" button
└── CustomerEditor.java              # Vaadin form with Save, Cancel and Delete
api-tests.http                       # Example requests (IntelliJ HTTP Client format)
doc/                                 # Screenshots
```

## How to run

**Requirements:** JDK 21 or newer.

**Option 1 – IntelliJ IDEA**
1. Open the project folder (the one with `pom.xml`).
2. Wait until Maven downloads the dependencies.
3. Run `CrudWithVaadinApplication`.
4. Open http://localhost:8080 for the Vaadin page, or http://localhost:8080/api/customers for the REST API.

**Option 2 – command line**
```bash
# Windows
mvnw.cmd spring-boot:run

# Linux / macOS
./mvnw spring-boot:run
```

The first start takes a few minutes because Vaadin downloads its frontend tools.

## REST API endpoints

| Method | Endpoint | Description | Status codes |
|---|---|---|---|
| GET | `/api/customers` | Return all customers | 200 |
| GET | `/api/customers?name=John` | Filter customers by first or last name (contains, case-insensitive) | 200 |
| GET | `/api/customers/{id}` | Return a customer by ID | 200, 404 |
| POST | `/api/customers` | Create a customer | 201, 400 |
| PUT | `/api/customers/{id}` | Update a customer | 200, 400, 404 |
| DELETE | `/api/customers/{id}` | Delete a customer | 204, 404 |
| GET | `/api/info` | Application information (no authentication) | 200 |
| GET | `/api/customers/statistics` | Number of customers + contributor ID (added by my partner) | 200 |

A customer must have a non-empty `firstName` and `lastName`; otherwise the API returns **400 Bad Request**.
Requesting, updating or deleting a customer that does not exist returns **404 Not Found**.

### Customer JSON

```json
{
  "id": 1,
  "firstName": "Jack",
  "lastName": "Bauer"
}
```

## Example API requests (curl)

On Windows PowerShell use `curl.exe` (not `curl`).

```bash
# Get all customers
curl -i http://localhost:8080/api/customers

# Get one customer
curl -i http://localhost:8080/api/customers/2

# Filter by name
curl -i "http://localhost:8080/api/customers?name=Jack"

# Create a customer
curl -i -X POST http://localhost:8080/api/customers \
     -H "Content-Type: application/json" \
     -d '{"firstName":"Mohamed","lastName":"Ayad"}'

# Update a customer
curl -i -X PUT http://localhost:8080/api/customers/2 \
     -H "Content-Type: application/json" \
     -d '{"firstName":"Chloe","lastName":"Palmer"}'

# Delete a customer
curl -i -X DELETE http://localhost:8080/api/customers/4

# Application info
curl -i http://localhost:8080/api/info

# Statistics
curl -i http://localhost:8080/api/customers/statistics
```

In PowerShell 5.1, the JSON quotes must be escaped, for example:
`-d '{\"firstName\":\"Mohamed\",\"lastName\":\"Ayad\"}'`

Example response of `GET /api/info`:

```json
{"studentId":"73180","applicationName":"First-Java-CRUD-REST","version":"1.0.0"}
```

## Screenshots

### Application running locally
![Run in IntelliJ](doc/02a-rest-intellij-run.png)
![Vaadin page](doc/02b-rest-app-running.png)

### GET all customers (browser)
![GET all in browser](doc/07-api-get-all-browser.png)

### GET all, GET by ID and POST (201 Created)
![GET and POST](doc/08-get-all-get-by-id-post.png)

### PUT – update a customer (200 OK)
![PUT](doc/11-put-update.png)

### DELETE – delete a customer (204 No Content)
![DELETE](doc/12-delete.png)

### Filtering, 404 Not Found and 400 Bad Request
![Filter and errors](doc/09-filter-404-400.png)

### Error responses and /api/info
![404, 400 and info](doc/10-404-400-info.png)

### Statistics endpoint (added by my partner via Pull Request #1)
![Statistics](doc/13-statistics.png)

### Earlier screenshots (First Java CRUD – Vaadin UI)
![Startup log](doc/01-startup-log.png)
![Application running](doc/02-application-running.png)
![Create customer](doc/03-create-customer.png)
![Update customer](doc/04-update-customer.png)
![Filter by last name](doc/05-filter-by-last-name.png)
![Delete customer](doc/06-delete-customer.png)

## Pull Requests

- Partner's Pull Request in my repository (statistics endpoint, by Assil Sediri 73476): https://github.com/MOHAMEDAYAD-73180/First-Java-CRUD-REST/pull/1
- My Pull Request in my partner's repository (statistics endpoint, by Mohamed Ayad 73180): https://github.com/Assil-sediri-73476/First-Java-CRUD-REST/pull/1

## Contributors

- Mohamed Ayad (73180) – author
- Assil Sediri (73476) – implemented `GET /api/customers/statistics` (`StatisticsController.java`) via Pull Request #1
