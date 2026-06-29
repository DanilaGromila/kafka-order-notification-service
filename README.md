# Kafka Order Notification Service

Microservice demo application for order status notifications.

The project contains two Spring Boot services connected through Kafka:

- `order-service` creates orders, updates order statuses, publishes Kafka events, and aggregates order details with notifications.
- `notification-service` consumes order status events from Kafka and stores notification records.
- `common` contains shared Kafka event contracts.

## Tech Stack

- Java 21
- Spring Boot
- Spring Web, Spring Data JPA
- Kafka
- PostgreSQL
- Liquibase migrations
- MapStruct
- Lombok
- Swagger/OpenAPI
- Docker Compose

## Architecture

```text
Client
  |
  v
order-service ---> Kafka ---> notification-service
  | 
  |                                                      
  | direct HTTP call                 
  +-------------------> notification-service                                                   
```

Liquibase creates database schemas and tables. Hibernate uses `ddl-auto=validate`.

## Run

Start the whole application:

```bash
docker compose up --build
```

## Local Development

Start only infrastructure:

```bash
docker compose up -d postgres kafka
```

Run services locally:

```bash
./gradlew :notification-service:bootRun
./gradlew :order-service:bootRun
```

## API

Swagger UI:

- `order-service`: http://localhost:8080/swagger-ui.html
- `notification-service`: http://localhost:8081/swagger-ui.html

## Database

Docker Compose starts one PostgreSQL database:

```text
jdbc:postgresql://localhost:5432/postgres
```

Credentials:

```text
username: postgres
password: postgres
```

Liquibase creates:

- schema `order_service`, table `orders`
- schema `notification_service`, table `notifications`

## Kafka

Topic:

```text
order-status-updates
```

`order-service` publishes `OrderStatusChangedEvent`.

`notification-service` consumes the event and creates a notification record.

The Kafka topic is declared in both microservices intentionally. Spring Kafka creates topics idempotently: if
`order-status-updates` already exists, the second declaration does not create a duplicate topic.

This avoids startup-order issues. `notification-service` can start first and ensure the topic exists before its consumer
subscribes, while `order-service` can also start independently and ensure the topic exists before publishing events.
