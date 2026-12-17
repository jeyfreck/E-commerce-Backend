# 🛒 E-Commerce Backend API

[![Java](https://img.shields.io/badge/Java-17-ED8B00?style=for-the-badge&logo=openjdk&logoColor=white)](https://openjdk.org/)
[![Spring Boot](https://img.shields.io/badge/Spring_Boot-3.4.4-6DB33F?style=for-the-badge&logo=springboot&logoColor=white)](https://spring.io/projects/spring-boot)
[![Spring Security](https://img.shields.io/badge/Spring_Security-JWT-6DB33F?style=for-the-badge&logo=springsecurity&logoColor=white)](https://spring.io/projects/spring-security)
[![MySQL](https://img.shields.io/badge/MySQL_/_H2-JPA_&_Hibernate-4479A1?style=for-the-badge&logo=mysql&logoColor=white)](https://www.mysql.com/)
[![OpenAPI](https://img.shields.io/badge/Swagger-OpenAPI_3-85EA2D?style=for-the-badge&logo=swagger&logoColor=black)](https://swagger.io/)
[![License](https://img.shields.io/badge/License-MIT-blue?style=for-the-badge)](LICENSE)

Modular, enterprise-ready **RESTful E-Commerce Backend API** built with **Java 17** and **Spring Boot 3.4**. Engineered with layered separation of concerns, JWT authentication structures, Aspect-Oriented Programming (AOP) execution logging, automatic JPA entity auditing, and dual relational persistence support (**MySQL 8** for production and **H2** for rapid local development).

---

## 🌟 Key Engineering Features

- **Complete E-Commerce Domain Model**: End-to-end lifecycle covering Users, Roles, Products, Real-Time Inventory, Shopping Carts, Cart Items, Orders, Payments, Shipping Addresses, Product Reviews, and Media File Uploads.
- **Layered Clean Architecture**: Strict separation across `controller`, `service`, `repository`, `model`, `dto`, `security`, `audit`, `logging`, and centralized `exception` handling.
- **JPA Entity Auditing (`@EntityListeners`)**: Custom `Auditable` base abstraction and `AuditListener` lifecycle hooks tracking creation and modification metadata automatically.
- **Aspect-Oriented Logging (Spring AOP)**: Centralized `LoggingAspect` providing non-invasive cross-cutting observability across service and controller execution paths.
- **Centralized Error Handling**: `GlobalExceptionHandler` translating domain and validation exceptions into clean, standardized HTTP JSON responses.
- **Interactive API Documentation**: Integrated OpenAPI / Swagger UI for testing all endpoints directly in the browser.

---

## 🏛️ Project Structure

```text
E-commerce-Backend/
├── pom.xml                                # Maven dependencies & Spring Boot 3.4 build config
├── mvnw / mvnw.cmd                        # Maven Wrapper scripts
└── src/
    └── main/
        ├── java/com/
        │   ├── audit/                     # Auditable base class & JPA AuditListener
        │   ├── controller/                # REST Controllers (Cart, Order, Product, Payment, etc.)
        │   ├── dto/                       # Request/Response DTOs & Auth payloads
        │   ├── exception/                 # GlobalExceptionHandler (@ControllerAdvice)
        │   ├── grade/demo/                # Spring Boot application entry point
        │   ├── logging/                   # Spring AOP LoggingAspect
        │   ├── model/                     # JPA Entities (User, Product, Order, Cart, Inventory...)
        │   ├── repository/                # Spring Data JPA Repositories
        │   ├── security/                  # Spring Security & JWT configuration
        │   └── service/                   # Business logic & transactional services
        └── resources/
            └── application.properties     # Server & H2 / MySQL database configuration
```

---

## 🔌 Core REST API Modules

| Module | Controller | Primary Responsibilities |
| :--- | :--- | :--- |
| **Users & Auth** | `UserController` | User registration, profile management, and role assignment (`Role`) |
| **Catalog** | `ProductController` | Product CRUD, pricing, descriptions, and catalog querying |
| **Inventory** | `InventoryController` | Stock tracking, availability checks, and quantity updates |
| **Shopping Cart** | `CartController` / `CartItemController` | Active cart lifecycle, item additions, quantity updates, and removal |
| **Orders** | `OrderController` | Checkout processing, order status tracking, and purchase history |
| **Payments** | `PaymentController` | Payment transaction recording and order reconciliation |
| **Shipping** | `ShippingAddresController` | Customer delivery address management |
| **Reviews** | `ReviewController` | Verified customer ratings and product reviews |
| **Files** | `FileController` | Product image and static asset upload/retrieval |

---

## 🚀 Getting Started

### Prerequisites
- **JDK 17** or newer
- **Maven 3.9+** *(optional — Maven Wrapper `./mvnw` is included)*
- **MySQL 8.0+** *(optional — runs out of the box with embedded H2 database)*

### 1. Clone the Repository
```bash
git clone https://github.com/jeyfreck/E-commerce-Backend.git
cd E-commerce-Backend
```

### 2. Build & Run Locally
```bash
# Linux / macOS
./mvnw spring-boot:run

# Windows (PowerShell / CMD)
.\mvnw.cmd spring-boot:run
```

The API server starts on **`http://localhost:8080`**.

- **H2 Database Console** *(local dev)*: `http://localhost:8080/h2-console`
- **Swagger / OpenAPI UI**: `http://localhost:8080/swagger-ui/index.html`

### 3. Switching to MySQL (Production)
Update `src/main/resources/application.properties` (or inject via environment variables):
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/ecommerce_db
spring.datasource.username=${DB_USER}
spring.datasource.password=${DB_PASSWORD}
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver
spring.jpa.database-platform=org.hibernate.dialect.MySQL8Dialect
```

---

## 👤 Author

**Alexander Freckleton** ([@jeyfreck](https://github.com/jeyfreck))

## 📄 License

Licensed under the [MIT License](LICENSE).
