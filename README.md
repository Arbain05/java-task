# Simple Item API

A professional Spring Boot REST API for managing items. This project demonstrates a clean layered architecture, validation, exception handling, and in-memory data storage.

## Tech Stack

- **Java 17**
- **Spring Boot 3.2.2**
- **Spring Web**
- **Jakarta Validation**
- **Lombok**
- **Maven**

## Project Structure

```
src/main/java/com/example/simpleitemapi
├── controller  // REST Controllers
├── model       // Data Models
├── service     // Business Logic
├── exception   // Global Exception Handling
└── SimpleItemApiApplication.java // Entry Point
```

## Setup & Run

### Prerequisites
- JDK 17+ installed
- Maven installed (or use `./mvnw` if generated)

### Running the Application

1. **Clone/Navigate** to the project directory:
   ```bash
   cd simple-item-api
   ```

2. **Run using Maven**:
   ```bash
   mvn spring-boot:run
   ```
   Or if you have the wrapper (not included in this snippet but standard):
   ```bash
   ./mvnw spring-boot:run
   ```

The application will start at `http://localhost:8080`.

## API Endpoints

### 1. Add a New Item
**Endpoint:** `POST /items`

**Request Body:**
```json
{
  "name": "Headphones",
  "description": "Noise cancelling headphones"
}
```

**Curl Example:**
```bash
curl -X POST http://localhost:8080/items \
  -H "Content-Type: application/json" \
  -d '{"name": "Headphones", "description": "Noise cancelling headphones"}'
```

**Response (201 Created):**
```json
{
  "id": 1,
  "name": "Headphones",
  "description": "Noise cancelling headphones"
}
```

**Validation Error Example (Missing Name):**
```bash
curl -X POST http://localhost:8080/items \
  -H "Content-Type: application/json" \
  -d '{"description": "No name provided"}'
```
**Response (400 Bad Request):**
```json
{
  "name": "Name is required"
}
```

### 2. Get Item by ID
**Endpoint:** `GET /items/{id}`

**Curl Example:**
```bash
curl http://localhost:8080/items/1
```

**Response (200 OK):**
```json
{
  "id": 1,
  "name": "Headphones",
  "description": "Noise cancelling headphones"
}
```

**Not Found Example:**
```bash
curl http://localhost:8080/items/999
```
**Response (404 Not Found):**
`Item not found with id: 999`

### 3. Get All Items
**Endpoint:** `GET /items`

**Curl Example:**
```bash
curl http://localhost:8080/items
```

## Design Decisions
- **In-Memory Storage:** Used `ArrayList` in `ItemService` as requested, with `AtomicInteger` for thread-safe ID generation.
- **Layered Architecture:** strict separation of concerns (Controller -> Service -> Model).
- **Global Exception Handling:** `@ControllerAdvice` used to centralize error handling for cleaner controller code.
- **Validation:** Jakarta Validation (`@NotBlank`) ensures data integrity.
