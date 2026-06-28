# Ticket Booking System - Spring Boot Microservices

A backend Ticket Booking System built using **Spring Boot Microservices**, demonstrating an event-driven architecture with **Apache Kafka**, **Spring Cloud Gateway**, **Keycloak Authentication**, **PostgreSQL**, and **Resilience4j Circuit Breaker**.

---

## Tech Stack

- Java 21
- Spring Boot
- Spring Cloud Gateway (MVC)
- Spring Data JPA
- PostgreSQL
- Apache Kafka
- Keycloak (OAuth2 / JWT)
- Resilience4j
- Docker & Docker Compose
- Maven

---

## Microservices

### API Gateway
- Single entry point for clients
- Request routing
- JWT authentication using Keycloak
- Circuit Breaker with Resilience4j
- Swagger/OpenAPI routing

### Booking Service
- Accepts booking requests
- Validates booking details
- Publishes booking events to Kafka

### Order Service
- Consumes booking events from Kafka
- Creates customer orders
- Updates ticket inventory

### Inventory Service
- Manages event capacities
- Updates available tickets
- Exposes inventory APIs

---

## Architecture

```text
                    Client
                       │
                       ▼
                API Gateway
                       │
     ┌─────────────────┼─────────────────┐
     ▼                 ▼                 ▼
Booking Service   Order Service   Inventory Service
       │                 ▲
       │                 │
       └────── Kafka ────┘
```

---

## Booking Flow

1. Client sends a booking request to the API Gateway.
2. Gateway routes the request to the Booking Service.
3. Booking Service validates the request and publishes a booking event to Kafka.
4. Order Service consumes the booking event.
5. Order details are stored in PostgreSQL.
6. Inventory Service updates the available ticket capacity.

---

## Authentication

Authentication is implemented using Keycloak.

- OAuth2 Resource Server
- JWT Token Validation
- Protected APIs through API Gateway

---

## Fault Tolerance

Resilience4j is integrated with Spring Cloud Gateway MVC.

Implemented features:

- Circuit Breaker
- Fallback Response
- Actuator Monitoring

---

## Event-Driven Communication

Apache Kafka enables asynchronous communication between microservices.

Producer:
- Booking Service

Consumer:
- Order Service

Benefits:
- Loose coupling
- Scalability
- Fault tolerance
- Asynchronous processing

---

## Database

PostgreSQL is used for data persistence.

Each microservice manages its own database tables independently.

---

## Project Structure

```text
TicketBooking/
│
├── apigateway/
├── bookingservice/
├── inventoryservice/
├── orderservice/
├── docker-compose.yml
└── README.md
```

---

## Running the Project

### 1. Clone the repository

```bash
git clone <repository-url>
```

### 2. Start infrastructure

```bash
docker compose up -d
```

### 3. Start the microservices

- Inventory Service
- Booking Service
- Order Service
- API Gateway

### 4. Access the application

API Gateway:

```
http://localhost:8090
```

Swagger/OpenAPI (through Gateway):

```
http://localhost:8090/docs/bookingservice/v3/api-docs
```

---

## Features

- Microservices Architecture
- API Gateway Routing
- Event-Driven Architecture
- Kafka Producer & Consumer
- PostgreSQL Persistence
- JWT Authentication with Keycloak
- Circuit Breaker Pattern
- RESTful APIs
- Dockerized Infrastructure
- OpenAPI Documentation

---

## Author

**Sarthak Rawat**

GitHub: https://github.com/sarthakrawat498