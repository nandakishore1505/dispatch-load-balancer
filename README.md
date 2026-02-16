# Dispatch Load Balancer System

A Spring Boot application for managing vehicle dispatch and order routing with optimized delivery planning based on priority, capacity constraints, and geographical proximity.

## Overview

The Dispatch Load Balancer System is a REST API-based backend application that manages delivery orders and fleet vehicles. It generates optimized dispatch plans by assigning orders to vehicles using:

- Priority-based processing (HIGH → MEDIUM → LOW)
- Capacity constraint enforcement
- Haversine distance calculation for geographical accuracy
- Transaction-safe updates

The system demonstrates clean layered architecture, validation, exception handling, and logging.

## Features

- **Order Management**: Create and manage delivery orders
- **Vehicle Management**: Register and track fleet vehicles
- **Dispatch Planning**: Intelligent assignment of orders to vehicles
- **Distance Calculation**: Haversine formula for accurate distance computation
- **Priority-based Routing**: Orders processed based on priority levels
- **Capacity Constraints**: Prevents vehicle overload
- **REST API**: Structured endpoints for system integration
- **Validation & Exception Handling**: Clean error responses
- **Transaction Management**: Safe and consistent dispatch updates
- **Logging**: Operational logs for dispatch processing

## Technology Stack

- **Framework**: Spring Boot 4
- **Language**: Java 17+
- **Build Tool**: Maven
- **ORM**: Hibernate / JPA
- **Database**: MySQL
- **Validation**: Jakarta Bean Validation
- **Logging**: SLF4J

## Project Structure

```
dispatchsystem/
├── src/main/java/com/dispatch/dispatchsystem/
│   ├── DispatchsystemApplication.java
│   ├── controller/
│   ├── service/
│   ├── entity/
│   ├── repository/
│   ├── dto/
│   ├── exception/
│   └── util/
└── src/main/resources/
    └── application.properties
```

## API Endpoints

### Orders

**POST** `/api/dispatch/orders` — Add delivery orders

Request Body:

```json
{
  "orders": [
    {
      "orderId": "ORD001",
      "latitude": 28.6139,
      "longitude": 77.2090,
      "address": "Connaught Place",
      "packageWeight": 15,
      "priority": "HIGH"
    }
  ]
}
```

### Vehicles

**POST** `/api/dispatch/vehicles` — Register fleet vehicles

Request Body:

```json
{
  "vehicles": [
    {
      "vehicleId": "VEH001",
      "capacity": 100,
      "currentLatitude": 28.7041,
      "currentLongitude": 77.1025,
      "currentAddress": "Karol Bagh"
    }
  ]
}
```

### Dispatch Planning

**GET** `/api/dispatch/plan` — Generate optimized dispatch plan

Response Example:

```json
{
  "dispatchPlan": [
    {
      "vehicleId": "VEH001",
      "totalLoad": 30,
      "totalDistance": "12 km",
      "assignedOrders": [
        {
          "orderId": "ORD001",
          "latitude": 28.6139,
          "longitude": 77.2090,
          "address": "Connaught Place",
          "packageWeight": 15,
          "priority": "HIGH"
        }
      ]
    }
  ]
}
```

### Reset System (For Testing)

**POST** `/api/dispatch/reset` — Resets order assignments and vehicle capacity

## Dispatch Strategy

The dispatch algorithm follows these steps:

1. Fetch all unassigned orders
2. Sort orders by priority (HIGH → MEDIUM → LOW)
3. For each order:
   - Select nearest vehicle with sufficient remaining capacity
   - Assign order
   - Update remaining capacity
   - Accumulate total distance
4. Persist updates in a single transaction

Distance calculation is performed using the Haversine formula for accurate geographical measurement.

## Getting Started

### Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL Server

### Database Setup

Create database:

```sql
CREATE DATABASE dispatch_db;
```

Update `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/dispatch_db
spring.datasource.username=root
spring.datasource.password=yourpassword
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
```

### Build the Project

```bash
mvn clean package
```

### Run the Application

**Windows:**

```bash
mvnw.cmd spring-boot:run
```

**Mac/Linux:**

```bash
./mvnw spring-boot:run
```

The application will start on `http://localhost:8080`

## Error Handling

The application includes:

- Field-level validation using Jakarta Bean Validation
- Global exception handler
- Capacity constraint enforcement
- Transaction rollback on dispatch failure

## Testing

Run tests using:

```bash
mvn test
```
