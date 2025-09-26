# E-commerce Backend API

A comprehensive Spring Boot REST API for the Qafox.com e-commerce platform.

## 🚀 Features

### 🔐 Authentication & Authorization
- User registration and login
- JWT token-based authentication
- Password encryption with BCrypt
- User profile management

### 🛍️ Product Management
- Product catalog with categories
- Featured products
- Product search and filtering
- Price range filtering
- Stock management

### 🛒 Shopping Cart
- Add/remove items from cart
- Update quantities
- Cart total calculation
- Persistent cart storage

### 📦 Order Management
- Order creation and tracking
- Order history
- Order status management

### 🏷️ Category Management
- Hierarchical categories
- Parent-child relationships
- Category-based product filtering

## 🛠️ Technology Stack

- **Java 17**
- **Spring Boot 3.2.0**
- **Spring Security**
- **Spring Data JPA**
- **H2 Database** (Development)
- **MySQL** (Production ready)
- **JWT Authentication**
- **Maven**

## 📁 Project Structure

```
backend/
├── src/main/java/com/qafox/ecommerce/
│   ├── entity/           # JPA Entities
│   ├── repository/       # Data Access Layer
│   ├── service/          # Business Logic
│   ├── controller/       # REST Controllers
│   ├── dto/             # Data Transfer Objects
│   ├── config/          # Configuration
│   └── util/            # Utility Classes
├── src/main/resources/
│   └── application.yml  # Configuration
└── pom.xml             # Maven Dependencies
```

## 🚀 Getting Started

### Prerequisites
- Java 17 or higher
- Maven 3.6 or higher

### Installation

1. **Navigate to backend directory:**
   ```bash
   cd backend
   ```

2. **Install dependencies:**
   ```bash
   mvn clean install
   ```

3. **Run the application:**
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application:**
   - API Base URL: `http://localhost:8080/api`
   - H2 Console: `http://localhost:8080/api/h2-console`
   - Actuator: `http://localhost:8080/api/actuator`

## 📚 API Endpoints

### Authentication
- `POST /api/auth/register` - User registration
- `POST /api/auth/login` - User login
- `GET /api/auth/validate` - Token validation

### Products
- `GET /api/products` - Get all products
- `GET /api/products/featured` - Get featured products
- `GET /api/products/{id}` - Get product by ID
- `GET /api/products/category/{categoryId}` - Get products by category
- `GET /api/products/search?q={term}` - Search products
- `GET /api/products/price-range?minPrice={min}&maxPrice={max}` - Filter by price
- `GET /api/products/in-stock` - Get in-stock products
- `GET /api/products/discounted` - Get discounted products

### Shopping Cart
- `GET /api/cart/{userId}` - Get user's cart
- `POST /api/cart/{userId}/add?productId={id}&quantity={qty}` - Add to cart
- `PUT /api/cart/{userId}/update?productId={id}&quantity={qty}` - Update cart item
- `DELETE /api/cart/{userId}/remove?productId={id}` - Remove from cart
- `DELETE /api/cart/{userId}/clear` - Clear cart
- `GET /api/cart/{userId}/count` - Get cart item count
- `GET /api/cart/{userId}/total` - Get cart total

## 🔧 Configuration

### Database Configuration
The application uses H2 in-memory database for development. To use MySQL:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/ecommerce
    username: your_username
    password: your_password
    driver-class-name: com.mysql.cj.jdbc.Driver
```

### JWT Configuration
```yaml
jwt:
  secret: your-secret-key-here
  expiration: 86400000 # 24 hours
```

### CORS Configuration
```yaml
cors:
  allowed-origins:
    - http://localhost:8000
    - http://127.0.0.1:8000
```

## 🧪 Testing

### Demo Data
The application automatically creates demo data on startup:

**Demo Users:**
- Email: `demo@qafox.com`, Password: `demo123`
- Email: `admin@qafox.com`, Password: `admin123`

**Sample Products:**
- MacBook ($602.00)
- iPhone ($123.20)
- Apple Cinema 30" ($110.00)
- Canon EOS 5D ($98.00)

### API Testing
Use tools like Postman or curl to test the API:

```bash
# Register a new user
curl -X POST http://localhost:8080/api/auth/register \
  -H "Content-Type: application/json" \
  -d '{
    "firstName": "John",
    "lastName": "Doe",
    "email": "john@example.com",
    "password": "password123",
    "telephone": "123-456-7890"
  }'

# Login
curl -X POST http://localhost:8080/api/auth/login \
  -H "Content-Type: application/json" \
  -d '{
    "email": "demo@qafox.com",
    "password": "demo123"
  }'

# Get featured products
curl -X GET http://localhost:8080/api/products/featured

# Add to cart
curl -X POST "http://localhost:8080/api/cart/1/add?productId=1&quantity=2"
```

## 🔒 Security Features

- **JWT Authentication**: Secure token-based authentication
- **Password Encryption**: BCrypt password hashing
- **CORS Configuration**: Cross-origin resource sharing setup
- **Input Validation**: Request validation with Bean Validation
- **SQL Injection Protection**: JPA/Hibernate parameterized queries

## 📊 Database Schema

### Entities
- **User**: User accounts and profiles
- **Product**: Product catalog
- **Category**: Product categories
- **CartItem**: Shopping cart items
- **Order**: Customer orders
- **OrderItem**: Order line items

### Relationships
- User → CartItem (One-to-Many)
- User → Order (One-to-Many)
- Product → CartItem (One-to-Many)
- Product → OrderItem (One-to-Many)
- Category → Product (One-to-Many)
- Category → Category (Self-referencing for hierarchy)
- Order → OrderItem (One-to-Many)

## 🚀 Deployment

### Production Configuration
1. Update `application.yml` for production database
2. Set secure JWT secret
3. Configure CORS for production domains
4. Set up SSL/TLS certificates
5. Configure logging levels

### Docker Support
```dockerfile
FROM openjdk:17-jdk-slim
COPY target/ecommerce-backend-0.0.1-SNAPSHOT.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "/app.jar"]
```

## 📈 Monitoring

- **Actuator Endpoints**: Health checks and metrics
- **H2 Console**: Database management interface
- **Logging**: Comprehensive application logging
- **Error Handling**: Global exception handling

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch
3. Make your changes
4. Add tests
5. Submit a pull request

## 📄 License

This project is licensed under the MIT License.

## 🆘 Support

For support and questions:
- Create an issue in the repository
- Check the API documentation
- Review the configuration files

---

**Powered by Spring Boot** | **Qafox.com E-commerce API**
