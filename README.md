# User Management System

A full-stack user management application built with **React + Vite** frontend and **Spring Boot** backend.

## 🏗️ Project Structure

```
user-management-system/
├── client/          # React + Vite frontend
└── server/          # Spring Boot backend
```

## 🚀 Tech Stack

### Frontend (Client)
- **React 19** - UI library
- **Vite** - Build tool & dev server
- **Tailwind CSS** - Utility-first CSS framework
- **ESLint** - Code linting

### Backend (Server)
- **Spring Boot 3.5.8** - Java framework
- **Spring Security** - Authentication & authorization
- **Spring Data JPA** - Database ORM
- **MySQL** - Database (recommended)
- **Maven** - Build tool

## 📋 Prerequisites

- **Node.js** (v18 or higher)
- **npm** or **yarn**
- **Java 17** or higher
- **Maven 3.8+**
- **MySQL** (or any SQL database)

## 🛠️ Setup Instructions

### 1. Clone the Repository
```bash
git clone <your-repo-url>
cd user-management-system
```

### 2. Frontend Setup
```bash
cd client
npm install
npm run dev
```
Frontend will run on `http://localhost:5173`

For detailed client setup, see [client/README.md](client/README.md)

### 3. Backend Setup
```bash
cd server
# Configure database in src/main/resources/application.properties
./mvnw spring-boot:run
```
Backend will run on `http://localhost:8080`

For detailed server setup, see [server/README.md](server/README.md)

## 🗄️ Database Configuration

Update `server/src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/user_management_db
spring.datasource.username=your_username
spring.datasource.password=your_password
spring.jpa.hibernate.ddl-auto=update
```

## 📝 Available Scripts

### Client
- `npm run dev` - Start development server
- `npm run build` - Build for production
- `npm run preview` - Preview production build
- `npm run lint` - Run ESLint

### Server
- `./mvnw spring-boot:run` - Start Spring Boot application
- `./mvnw clean package` - Build JAR file
- `./mvnw test` - Run tests

## 🤝 Contributing

1. Fork the repository
2. Create your feature branch (`git checkout -b feature/AmazingFeature`)
3. Commit your changes (`git commit -m 'Add some AmazingFeature'`)
4. Push to the branch (`git push origin feature/AmazingFeature`)
5. Open a Pull Request

## 📄 License

This project is licensed under the MIT License.

## 👨‍💻 Author

**Santu Developer**

---

For more detailed information, check the README files in each directory:
- [Client Documentation](client/README.md)
- [Server Documentation](server/README.md)
