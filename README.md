# E-Commerce Microservices Platform

A scalable e-commerce backend built with **Spring Boot**, following a microservices architecture with hybrid communication (REST, RPC, and Event-Driven messaging).

## Tech Stack

* **Framework:** Spring Boot, Spring Cloud Gateway
* **Communication:**
  * **Client $\leftrightarrow$ Gateway:** REST API
  * **Internal Sync (Real-time):** RPC
  * **Internal Async (Event-driven):** RabbitMQ
* **Data Persistence:** PostgreSQL, Spring Data JPA, Jakarta Persistence (Hibernate)
* **Observability:** EFK Stack (Elasticsearch, Fluent Bit, Kibana)

---

## Microservices Overview

| Service | Responsibility |
| :--- | :--- |
| **Gateway Service** | Single entry point, request routing, JWT authentication, and rate limiting. |
| **User Service** | User registration, authentication, profile, and address management. |
| **Product Service** | Product catalog, categories, and product variants (SKUs). |
| **Cart Service** | Shopping cart management for authenticated users. |
| **Promo Service** | Discount rules, voucher validation, and promotion calculations. |
| **Order Service** | Order lifecycle management and checkout orchestration. |
| **Payment Service** | Payment processing, payment gateway integration, and transaction status. |
| **Shipping Service** | Shipment creation, delivery tracking, and courier integration. |
| **Notification Service** | Email, SMS, and push notifications triggered by system events. |
| **EFK Stack** | Centralized log aggregation and monitoring across all services. |

---

## System Architecture

```mermaid
flowchart TD
    Client([Frontend / Mobile App]) -->|REST API| GW[Spring Cloud Gateway]

    %% Gateway Routing
    GW --> User[User Service]
    GW --> Product[Product Service]
    GW --> Cart[Cart Service]
    GW --> Promo[Promo Service]
    GW --> Order[Order Service]
    GW --> Payment[Payment Service]
    GW --> Shipping[Shipping Service]

    %% Real-time RPC Calls (Validation & Stock Reservation)
    Order -.->|RPC Real-time| Cart
    Order -.->|RPC Real-time| Product
    Order -.->|RPC Real-time| Promo

    %% Async Messaging via RabbitMQ
    Order -->|Publish OrderCreated| MQ((RabbitMQ))
    MQ -->|Consume| Payment

    Payment -->|Publish PaymentSucceeded / Failed| MQ
    MQ -->|Consume| Order
    MQ -->|Consume| Product
    MQ -->|Consume| Cart
    MQ -->|Consume| Shipping
    MQ -->|Consume| Notif[Notification Service]

    %% Database per Service
    User --- DB1[(user_db)]
    Product --- DB2[(product_db)]
    Cart --- DB3[(cart_db)]
    Promo --- DB4[(promo_db)]
    Order --- DB5[(order_db)]
    Payment --- DB6[(payment_db)]
    Shipping --- DB7[(shipping_db)]
    Notif --- DB8[(notification_db)]

    %% Centralized Logging
    Order -.->|Logs| EFK[EFK Stack]
    Payment -.->|Logs| EFK
    Shipping -.->|Logs| EFK
```