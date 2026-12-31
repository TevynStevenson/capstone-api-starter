# Video Game Store - Capstone Backend API

Video Game Store is a Spring Boot REST API for a video game e-commerce application. It supports user registration and login, product browsing, category management, shopping cart actions, profile updates, and checkout.

The API uses JWT bearer-token authentication and a MySQL database, and it is designed to be tested with tools like Insomnia or Postman.

## Features

- **User Authentication** - Register a new user and log in to receive a JWT token.
- **Product Browsing** - View all products, search/filter products, and get a product by ID.
- **Category Browsing** - View categories and view products by category.
- **Admin Product Management** - Add, update, and delete products.
- **Admin Category Management** - Add, update, and delete categories.
- **Shopping Cart** - View cart, add products, update quantities, and clear the cart for the logged-in user.
- **Profile Management** - View and update the logged-in user's profile.
- **Checkout** - Convert the current shopping cart into an order.

## Tech Stack

- **Java 17**
- **Spring Boot 4.0.2**
- **Spring Web MVC**
- **Spring Security**
- **JWT (`jjwt`)**
- **Spring Data JPA / Hibernate**
- **MySQL**
- **Maven**
- **Springdoc OpenAPI / Swagger UI**

## Project Structure

```text
Capstone Backend/
├── database/                        # Database scripts/assets
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/yearup/
│   │   │       ├── controllers/     # REST API controllers
│   │   │       ├── models/          # Entities, DTOs, cart/order models
│   │   │       ├── repository/      # JPA repositories
│   │   │       ├── security/        # JWT and Spring Security config
│   │   │       └── service/         # Business logic
│   │   └── resources/
│   │       └── application.properties
│   └── test/
├── openapi.yaml
├── pom.xml
└── README.md
```

## Application Flow

1. A user registers or logs in through the authentication endpoints.
2. The login endpoint returns a JWT token.
3. The client sends the JWT in the `Authorization: Bearer <token>` header for protected endpoints.
4. Users can browse products/categories and manage their cart and profile.
5. During checkout, the API creates an order from the cart items and clears the cart.

## API Endpoints

### Authentication

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST   | `/register` | Register a new user |
| POST   | `/login` | Log in and receive a JWT token |

### Products

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/products` | Get/search products (`cat`, `minPrice`, `maxPrice`, `subCategory`) |
| GET    | `/products/{id}` | Get a product by ID |
| POST   | `/products` | Add a product (admin) |
| PUT    | `/products/{id}` | Update a product (admin) |
| DELETE | `/products/{id}` | Delete a product (admin) |

### Categories

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/categories` | Get all categories |
| GET    | `/categories/{id}` | Get a category by ID |
| GET    | `/categories/{categoryId}/products` | Get products in a category |
| POST   | `/categories` | Add a category (admin) |
| PUT    | `/categories/{id}` | Update a category (admin) |
| DELETE | `/categories/{id}` | Delete a category (admin) |

### Cart / Profile / Orders

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET    | `/cart` | Get current user's cart |
| POST   | `/cart/products/{productId}` | Add product to cart |
| PUT    | `/cart/products/{productId}` | Update cart item quantity |
| DELETE | `/cart` | Clear cart |
| GET    | `/profile` | Get current user's profile |
| PUT    | `/profile` | Update current user's profile |
| POST   | `/orders/checkout` | Checkout and create an order |

## How to Run

### IntelliJ IDEA

1. Open the project in IntelliJ IDEA.
2. Make sure the project SDK is set to **Java 17**.
3. Configure MySQL and run the SQL script(s) in the `database/` folder.
4. Set the environment variables:
   - `DB_NAME` (optional, defaults to `videogamestore`)
   - `DB_USERNAME`
   - `DB_PASSWORD`
5. Run the `main` method in:

   ```text
   src/main/java/org/yearup/ECommerceApplication.java
   ```

### Maven / Command Line

Set your database environment variables, then run:

```bash
./mvnw spring-boot:run
```

Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The API runs at:

```text
http://localhost:8080
```

## Testing with Insomnia/Postman

1. Send a `POST` request to `http://localhost:8080/login` with a JSON body:

   ```json
   {
     "username": "admin",
     "password": "password"
   }
   ```

2. Copy the returned JWT token.
3. Add this header to protected requests:

   ```text
   Authorization: Bearer <your-token>
   ```

## Key Classes

- **`ECommerceApplication`** - Spring Boot application entry point.
- **`AuthenticationController`** - Handles login and registration endpoints.
- **`ProductsController` / `CategoriesController`** - Handles product and category API endpoints.
- **`ShoppingCartController` / `ProfileController` / `OrderController`** - Handles cart, profile, and checkout endpoints.
- **`UserService` / `ProfileService`** - Handles user and profile business logic.
- **`ProductService` / `CategoryService`** - Handles product and category business logic.
- **`ShoppingCartService` / `OrderService`** - Handles cart operations and checkout/order creation.
- **`WebSecurityConfig` / JWT classes** - Configures security and JWT authentication.
