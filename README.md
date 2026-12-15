# E-Commerce Microservices Application

A full-stack e-commerce application developed using **Angular, Spring Boot, Spring Data JPA and Keycloak**. The project follows a microservices architecture to separate product inventory management from order management, with centralized authentication and authorization.

## Overview

The application provides a web interface for managing and consulting e-commerce data. It is composed of an Angular frontend and two independent Spring Boot microservices.

The system includes:
- **Product Management:** Retrieve and consult available products.
- **Order Management:** Retrieve orders and display their associated details.
- **Authentication & Authorization:** Secure application access using Keycloak and JWT.
- **Microservices Communication:** Communication between services using OpenFeign.
- **Web Interface:** Angular dashboard for accessing products, customers and orders.

## Architecture

The application is organized into three main components:

| Component | Technology | Port |
|---|---|---|
| Frontend | Angular 21 | 4200 |
| Inventory Service | Spring Boot | 8087 |
| Order Service | Spring Boot | 8088 |
| Keycloak | Identity and Access Management | 8080 |

### Architecture Diagram

```text
                  Angular Frontend
                    (Port 4200)
                         |
                         |
                  Keycloak Authentication
                    (Port 8080)
                         |
                    JWT Access Token
                         |
              +----------+----------+
              |                     |
              v                     v
       Inventory Service      Order Service
          (8087)                 (8088)
              |                     |
              v                     v
          H2 Database           H2 Database
                                    |
                                    |
                              OpenFeign Client
                                    |
                                    v
                             Inventory Service
```

## Technologies Used

### Frontend
- Angular 21
- TypeScript
- Bootstrap 5
- Bootstrap Icons
- RxJS
- Keycloak Angular
- Keycloak JavaScript Adapter

### Backend
- Java 21
- Spring Boot 4
- Spring Data JPA
- Spring Security
- Spring OAuth2 Resource Server
- Spring Cloud OpenFeign
- Spring Cloud Netflix Eureka Client
- Spring Cloud Config Client
- Lombok
- Maven

### Database
- H2 Database
- Spring Data JPA

### Authentication
- Keycloak 26
- OAuth 2.0
- JSON Web Tokens (JWT)

## Project Structure

```text
ecom-bdcc-app/
│
├── ecom-app-angular/
│   ├── src/
│   │   └── app/
│   │       ├── guards/
│   │       └── ui/
│   │           ├── customers/
│   │           ├── orders/
│   │           ├── order-details/
│   │           └── products/
│   ├── package.json
│   └── angular.json
│
├── inventory-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── org/lahlou/net/inventoryservice/
│   │       │       ├── entities/
│   │       │       ├── repository/
│   │       │       ├── security/
│   │       │       └── web/
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
├── order-service/
│   ├── src/
│   │   └── main/
│   │       ├── java/
│   │       │   └── org/lahlou/net/orderservice/
│   │       │       ├── entities/
│   │       │       ├── interceptors/
│   │       │       ├── model/
│   │       │       ├── repositories/
│   │       │       ├── restclients/
│   │       │       ├── security/
│   │       │       └── web/
│   │       └── resources/
│   │           └── application.properties
│   └── pom.xml
│
├── pom.xml
└── README.md
```

## Getting Started

### Prerequisites

Make sure you have installed:

- Java Development Kit (JDK) 21
- Node.js and npm
- Angular CLI
- Maven (or use the included Maven Wrapper)
- Keycloak 26
- Git

### 1. Clone the repository

```bash
git clone https://github.com/lahlou4chaimaa/ecom-bdcc-app.git
cd ecom-bdcc-app
```

### 2. Configure Keycloak

Start your Keycloak server and access:

```text
http://localhost:8080
```

Configure the following:

- Create or import the realm: `chaimaa-bdcc-realm`
- Create the frontend client: `ecom-client-ang`
- Configure the client authentication and valid redirect URIs.
- Create the required users and roles.

The backend services are configured to validate JWT tokens using this realm:

```text
http://localhost:8080/realms/chaimaa-bdcc-realm
```

### 3. Run the Inventory Service

Open a terminal:

```bash
cd inventory-service
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The service runs on:

```text
http://localhost:8087
```

Available endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/products` | Retrieve all products |
| GET | `/api/products/{id}` | Retrieve a product by ID |

### 4. Run the Order Service

Open another terminal:

```bash
cd order-service
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

On Linux/macOS:

```bash
./mvnw spring-boot:run
```

The service runs on:

```text
http://localhost:8088
```

Available endpoints:

| Method | Endpoint | Description |
|---|---|---|
| GET | `/api/orders` | Retrieve all orders |
| GET | `/api/orders/{id}` | Retrieve an order with its product details |

The Order Service uses OpenFeign to communicate with the Inventory Service and retrieve product information associated with an order.

### 5. Run the Angular Frontend

Open another terminal:

```bash
cd ecom-app-angular
```

Install dependencies:

```bash
npm install
```

Start the development server:

```bash
npm start
```

Open your browser:

```text
http://localhost:4200
```

The frontend is configured to communicate with the backend services and automatically include JWT bearer tokens in requests to the configured API endpoints.

## Database Configuration

The application uses H2 in-memory databases.

**Inventory Service:**

```properties
spring.datasource.url=jdbc:h2:mem:products-db
spring.h2.console.enabled=true
```

**Order Service:**

```properties
spring.datasource.url=jdbc:h2:mem:orders-db
spring.h2.console.enabled=true
```

The H2 databases are configured in memory, so their data is not persisted after the corresponding application stops.

## Security

Keycloak is used as the Identity and Access Management solution.

The security architecture includes:

- User authentication through Keycloak.
- JWT-based authentication.
- Spring Security OAuth2 Resource Server.
- JWT validation by backend microservices.
- Bearer token integration in Angular HTTP requests.
- Route protection through Angular authentication guards.

## Main Features

- Product listing and consultation.
- Order listing and consultation.
- Order details with associated product information.
- Communication between independent microservices.
- Centralized user authentication.
- JWT-based API security.
- Angular-based web interface.

## Future Improvements

- Implement complete CRUD operations for products and orders.
- Add customer management functionality.
- Introduce persistent database storage.
- Implement an API Gateway.
- Enable service discovery with Eureka.
- Add Docker and Docker Compose support.
- Improve role-based access control.

## Author

**Chaimaa Lahlou**

Engineering Student – Computer Science and Networks  
EMSI Casablanca

GitHub: [@lahlou4chaimaa](https://github.com/lahlou4chaimaa)

---

*Academic project focused on microservices architecture, backend development, frontend integration and identity management.*
