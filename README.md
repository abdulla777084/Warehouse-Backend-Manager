# Warehouse Backend Manager

## Keeping stock and sales in step

<a href="https://dev.java"><img src="docs/badge-java-22.svg" alt="Java 22"></a>
<a href="https://spring.io/projects/spring-boot"><img src="docs/badge-spring-boot.svg" alt="Spring Boot"></a>
<a href="https://spring.io/projects/spring-security"><img src="docs/badge-spring-security.svg" alt="Spring Security"></a>
<a href="https://spring.io/projects/spring-data-jpa"><img src="docs/badge-spring-data-jpa.svg" alt="Spring Data JPA"></a>
<a href="https://www.postgresql.org"><img src="docs/badge-postgresql.svg" alt="PostgreSQL"></a>
<a href="https://developer.mozilla.org/en-US/docs/Glossary/REST"><img src="docs/badge-rest-apis.svg" alt="REST APIs"></a>
<a href="https://maven.apache.org"><img src="docs/badge-maven.svg" alt="Maven"></a>

**Each recorded sale updates the stock straight away.**

<picture><source media="(max-width: 520px)" srcset="docs/overview-small.svg"><source media="(max-width: 1011px)" srcset="docs/overview-medium.svg"><img src="docs/overview.svg" width="100%" alt="Back-end systems. Problem: When stock and sales are recorded separately, they stop matching. Solution: One system in Java, Spring Boot and PostgreSQL that records the sale, stock and payment together, with REST APIs ready for a website or till. Impact: Staff can trust what the system says is in stock."></picture>

## Architecture

<picture><source media="(max-width: 520px)" srcset="docs/system-small.svg"><source media="(max-width: 1011px)" srcset="docs/system-medium.svg"><img src="docs/system.svg" width="100%" alt="Architecture. REST API: Connects a website, app or till. Spring Security: Keeps out anyone without a login. Spring Boot: Works out prices and stock. PostgreSQL: Keeps products, sales and customers linked."></picture>

## Built with

| Technology | What it does here |
| --- | --- |
| **Java 22** | Runs the system |
| **Spring Boot** | Starts the service and handles requests |
| **Spring Security** | Asks for a login on every request |
| **Spring Data JPA** | Saves and loads records |
| **PostgreSQL** | Stores stock, customers and sales |
| **REST APIs** | Let a website, app or till connect |
| **Maven** | Downloads the libraries and builds it |

*Learning project, 2024*

---

<details>
<summary><b>For the technically curious: how it works and how to set it up</b></summary>
<br>

### How it works, step by step

The same sale of 10 lamps, followed through the system. Nothing reaches the records without a correct login.

<picture><source media="(max-width: 520px)" srcset="docs/architecture-small.svg"><source media="(max-width: 1011px)" srcset="docs/architecture-medium.svg"><img src="docs/architecture.svg" width="100%" alt="One example followed through the system. 1. Request (REST API, addPurchase): New sale, Product lamp, Quantity 10, Customer on record. 2. Login check (Spring Security): Who is asking, Correct login let in, No login refused. 3. Sale rules (Spring Boot, ShopController): Worked out, 10 × £20 £200, 50 − 10 40 left. 4. Database (PostgreSQL, Spring Data JPA): Table Saved, Product 40 in stock, Purchase £200 to pay, £0 paid."></picture>

### How one sale updates everything

A single request sets the price, the stock, the payment and the customer together.

<picture><source media="(max-width: 520px)" srcset="docs/example-small.svg"><source media="(max-width: 1011px)" srcset="docs/example-medium.svg"><img src="docs/example.svg" width="100%" alt="Price: 10 lamps at £20 each £200 owed. Stock: 50 lamps, less the 10 sold 40 left. Payment: The sale starts as unpaid £0 paid. Customer: The sale is linked to the person who made it On record. One request keeps four records in step. "></picture>

### Before starting

- Java 22
- PostgreSQL, running on the same computer

### Set it up

1. Download the project.

   ```bash
   git clone https://github.com/abdulla777084/Warehouse-Backend-Manager.git
   cd Warehouse-Backend-Manager
   ```

2. Create an empty database.

   ```bash
   createdb shop
   ```

3. Create a certificate for the secure connection, and choose a password when asked.

   ```bash
   keytool -genkeypair -alias springboot -keyalg RSA -keysize 2048 \
     -storetype PKCS12 -validity 3650 -dname "CN=localhost" \
     -keystore my-keystore.p12
   ```

4. Open `src/main/resources/application.properties`. Enter your own database login, the full path to `my-keystore.p12`, and its password.

5. Start the service. Maven is downloaded automatically the first time.

   ```bash
   sh mvnw spring-boot:run
   ```

6. Ask for the product list. The example login is `user` with the password `change-me`, set in `ShopApplication.java`.

   ```bash
   curl -k -u user https://localhost:8080/shop/getAllProducts
   ```


### Inside the code

| File | What it does |
| --- | --- |
| `ShopController` | Receives each request and applies the sale rules |
| `Warehouse`, `Product`, `Customer`, `Purchase` | The four linked records |
| `…Repository` | Save and load each type of record |
| `SecurityConfig` | Requires HTTPS and a login |

There are 23 ready-made requests in `src/main/java/com/shop/springboot/shop/requests`. Many of the code comments are in Russian.

### What comes next

- Refusing a sale when there isn’t enough stock
- Storing passwords more safely
- Automated tests

</details>
