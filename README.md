# Profit Calculation Backend

Spring Boot backend for calculating profit or loss for shipments in a logistics company.

The backend receives shipment income and cost data, stores the related records, calculates the profit or loss, stores
the calculation result, and returns the calculated information to the frontend.

## Technologies

- Java 17
- Spring Boot 3.1.5
- Maven 3.9.3
- Spring Web
- Spring Data JPA
- H2 in-memory database
- Bean Validation

## Requirements

Make sure you have installed:

```bash
java -version
mvn -version
```

## Expected versions:

```bash
Java 17
Maven 3.9.x
```

## How to Run

From the backend project folder:

```bash
cd profit-calculation-backend
```

run the application

```bash
mvn spring-boot:run
```

The backend will start at:

```bash
http://localhost:9000
```

H2 Database

## The project uses an in-memory H2 database.

H2 console:

```bash
http://localhost:9000/h2-console
```

Connection values:

```bash
JDBC URL: jdbc:h2:mem:profitdb
User Name: sa
Password:
```

The database schema and initial data are loaded from:

```bash
src/main/resources/schema.sql
src/main/resources/data.sql
```

## API Endpoint

Calculate Profit

```bash
POST /api/profit-calculations
```

Full URL:

```bash
http://localhost:9000/api/profit-calculations
```

Example request:

```json
{
  "trackingNumber": "SHP-001",
  "income": 230.5,
  "cost": 200,
  "additionalCost": 0
}
```

Example response:

```json
{
  "calculationId": 1,
  "trackingNumber": "SHP-001",
  "customerName": "Acme Corporation",
  "totalIncome": 230.5,
  "totalCost": 200,
  "profitOrLoss": 30.5,
  "resultType": "PROFIT",
  "currency": "EUR",
  "calculatedAt": "2026-05-25T10:30:00"
}
```

## Formula

Profit or Loss = Income - Total Costs

Where:

Total Costs = Cost + Additional Cost
Test with curl

```bash
curl -X POST http://localhost:9000/api/profit-calculations \
-H "Content-Type: application/json" \
-d '{
"trackingNumber": "SHP-001",
"income": 230.5,
"cost": 200,
"additionalCost": 0
}'
```

Notes

The H2 database is in-memory, so the data is reset every time the backend application restarts.

The backend allows requests from the Angular frontend running on:

```bash
http://localhost:4200
```