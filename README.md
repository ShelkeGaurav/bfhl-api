# BFHL REST API

Campus Hiring Assignment

## Tech Stack

- Java 21
- Spring Boot 3.5
- Maven
- Lombok
- Swagger OpenAPI
- JUnit 5
- Mockito
- MockMvc
- Docker

---

## Run Locally

### Build

```bash
mvn clean package
```

### Run

```bash
java -jar target/bfhl-api-1.0.0.jar
```

---

## Swagger

http://localhost:8080/swagger-ui.html

---

## API Endpoint

POST /bfhl

Header:

X-Request-Id: REQ-1001

Request:

```json
{
  "data": [
    "A",
    "1",
    "22",
    "$",
    "B",
    "7"
  ]
}
```

---

## Features

- Duplicate Detection
- Alphanumeric Extraction
- Decimal Support
- Negative Number Support
- Frequency Analysis
- Vowel Count
- Async Processing
- O(n) Processing
- 100000 Element Support

---

## Run Tests

```bash
mvn test
```

---

## Coverage

```bash
target/site/jacoco/index.html
```