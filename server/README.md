# Server - User Management System (Backend)

Spring Boot-based REST API backend for the User Management System.

## 🛠️ Tech Stack

- **Spring Boot 3.5.8** - Java framework
- **Spring Web** - RESTful web services
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Database ORM
- **MySQL** - Database (recommended)
- **Maven** - Build & dependency management

## 📋 Prerequisites

- Java 17 or higher
- Maven 3.8+
- MySQL 8.0+ (or any SQL database)

## 🚀 Getting Started

### 1. Database Setup

Create a MySQL database:

```sql
CREATE DATABASE user_management_db;
```

### 2. Configure Database

Edit `src/main/resources/application.properties`:

```properties
# Database Configuration
spring.datasource.url=jdbc:mysql://localhost:3306/user_management_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.datasource.driver-class-name=com.mysql.cj.jdbc.Driver

# JPA Configuration
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.dialect=org.hibernate.dialect.MySQLDialect

# Server Configuration
server.port=8080
```

### 3. Run the Application

#### Using Maven Wrapper (Recommended)
```bash
# Linux/Mac
./mvnw spring-boot:run

# Windows
mvnw.cmd spring-boot:run
```

#### Using Maven
```bash
mvn spring-boot:run
```

Server will start on `http://localhost:8080`

## 📁 Project Structure

```
server/
├── src/
│   ├── main/
│   │   ├── java/com/usermanagement/server/
│   │   │   ├── ServerApplication.java    # Main application
│   │   │   ├── controller/               # REST controllers
│   │   │   ├── model/                    # Entity models
│   │   │   ├── repository/               # JPA repositories
│   │   │   ├── service/                  # Business logic
│   │   │   ├── config/                   # Configurations
│   │   │   └── security/                 # Security configs
│   │   └── resources/
│   │       ├── application.properties    # App configuration
│   │       ├── static/                   # Static resources
│   │       └── templates/                # Templates (if any)
│   └── test/                             # Unit & integration tests
├── pom.xml                               # Maven dependencies
└── mvnw                                  # Maven wrapper
```

## 🔐 Security Configuration

Spring Security is included. Configure authentication in:
- `src/main/java/com/usermanagement/server/security/`

Default security can be customized for:
- JWT authentication
- OAuth2
- LDAP
- Basic auth

## 📝 Available Maven Commands

```bash
# Run application
./mvnw spring-boot:run

# Build JAR file
./mvnw clean package

# Run tests
./mvnw test

# Clean build directory
./mvnw clean

# Skip tests during build
./mvnw clean package -DskipTests
```

## 🌐 API Endpoints

Base URL: `http://localhost:8080/api`

### Example Endpoints (to be implemented)

```
GET    /api/users           # Get all users
GET    /api/users/{id}      # Get user by ID
POST   /api/users           # Create new user
PUT    /api/users/{id}      # Update user
DELETE /api/users/{id}      # Delete user
POST   /api/auth/login      # User login
POST   /api/auth/register   # User registration
```

## 🗄️ Database Schema

Example User entity:

```java
@Entity
@Table(name = "users")
public class User {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    
    private String username;
    private String email;
    private String password;
    private String role;
    
    // Getters, setters, constructors
}
```

## 🧪 Testing

Run tests:
```bash
./mvnw test
```

Create tests in:
- `src/test/java/com/usermanagement/server/`

## 📦 Building for Production

Create executable JAR:

```bash
./mvnw clean package
```

Run the JAR:
```bash
java -jar target/server-0.0.1-SNAPSHOT.jar
```

## 🐳 Docker (Optional)

Create `Dockerfile`:

```dockerfile
FROM openjdk:17-jdk-slim
WORKDIR /app
COPY target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java", "-jar", "app.jar"]
```

Build and run:
```bash
docker build -t user-management-server .
docker run -p 8080:8080 user-management-server
```

## 📚 Reference Documentation

For more information, see:
- [Official Apache Maven documentation](https://maven.apache.org/guides/index.html)
- [Spring Boot Reference](https://docs.spring.io/spring-boot/3.5.8/reference/)
- [Spring Web Guide](https://spring.io/guides/gs/rest-service/)
- [Spring Security Guide](https://spring.io/guides/gs/securing-web/)
- [Spring Data JPA Guide](https://spring.io/guides/gs/accessing-data-jpa/)
- [MySQL with Spring Boot](https://spring.io/guides/gs/accessing-data-mysql/)

## 🔙 Back to Main

See [main README](../README.md) for full project documentation.
