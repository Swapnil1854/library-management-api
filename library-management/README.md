# 📚 Library Management System API

A RESTful API built with **Spring Boot + MySQL + JWT Security** implementing full library operations including user authentication, book management, and borrow/return functionality.

---

## 🏗️ Architecture

```
com.library.library_management/
├── controller/          ← Web Layer (HTTP endpoints)
│   ├── AuthController.java
│   ├── BookController.java
│   └── BorrowController.java
├── service/             ← Business Logic Layer
│   ├── AuthService.java
│   ├── BookService.java
│   └── BorrowService.java
├── repository/          ← Data Access Layer
│   ├── UserRepository.java
│   ├── BookRepository.java
│   └── BorrowRecordRepository.java
├── model/               ← Entities (map to DB tables)
│   ├── User.java
│   ├── Book.java
│   ├── BorrowRecord.java
│   ├── Role.java
│   └── BorrowStatus.java
├── dto/                 ← Data Transfer Objects
│   ├── request/
│   │   ├── RegisterRequest.java
│   │   ├── LoginRequest.java
│   │   └── BookRequest.java
│   └── response/
│       ├── AuthResponse.java
│       ├── BookResponse.java
│       └── BorrowResponse.java
├── security/            ← JWT Security
│   ├── JwtService.java
│   ├── JwtAuthFilter.java
│   └── UserDetailsServiceImpl.java
├── exception/           ← Error Handling
└── config/
    └── SecurityConfig.java
```

**Request Flow:**
```
Client → JwtAuthFilter → Controller → Service → Repository → MySQL
                                                           ↓
Client ←─────────────── Controller ← Service ← Repository
```

---

## 🗄️ Database Design

```
users                    books                borrow_records
─────────────────        ─────────────────    ──────────────────────
id (PK)                  id (PK)              id (PK)
name                     title                user_id (FK → users)
email (unique)           author               book_id (FK → books)
password (hashed)        isbn (unique)        borrow_date
role (USER/ADMIN)        quantity             return_date
created_at               available_copies     status (BORROWED/RETURNED)
                         created_at
```

### Relationships
- One **User** has many **BorrowRecords** (`@OneToMany`)
- One **Book** has many **BorrowRecords** (`@OneToMany`)
- Each **BorrowRecord** belongs to one User and one Book (`@ManyToOne`)

---

## 🚀 Setup & Run

### Prerequisites
- Java 17+
- Maven 3.6+
- MySQL 8.0+

### Step 1: Create the database
```sql
CREATE DATABASE library_db;
```

### Step 2: Configure database credentials
Edit `src/main/resources/application.properties`:
```properties
spring.datasource.url=jdbc:mysql://localhost:3306/library_db
spring.datasource.username=root
spring.datasource.password=YOUR_PASSWORD
jwt.secret=404E635266556A586E3272357538782F413F4428472B4B6250645367566B5970
jwt.expiration=86400000
```

### Step 3: Run the application
```bash
mvn spring-boot:run
```

App starts at: `http://localhost:8080`

Spring Boot will automatically create all tables on first run.

---

## 📋 API Endpoints

### 🔓 Auth (Public — no token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/auth/register` | Register a new user |
| POST | `/api/auth/login` | Login and get JWT token |

### 📖 Books (Protected — token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/books?page=0&size=5&sortBy=title` | Get all books (paginated) |
| GET | `/api/books/{id}` | Get book by ID |
| POST | `/api/books` | Add a new book |
| PUT | `/api/books/{id}` | Update a book |
| DELETE | `/api/books/{id}` | Delete a book |

### 📦 Borrow (Protected — token required)

| Method | Endpoint | Description |
|--------|----------|-------------|
| POST | `/api/borrow/{bookId}` | Borrow a book |
| PUT | `/api/borrow/return/{bookId}` | Return a book |
| GET | `/api/borrow/my-books` | Get my borrowed books |

---

## 🔐 Authentication

This API uses **JWT (JSON Web Token)** authentication.

### How to authenticate:

**Step 1 — Register or Login:**
```json
POST /api/auth/register
{
  "name": "Ramesh Jadhav",
  "email": "Ramesh@gmail.com",
  "password": "secret123"
}
```

**Step 2 — Copy the token from the response:**
```json
{
    "token": "eyJhbGciOiJIUzI1NiJ9...",
    "name": "Ramesh Jadhav",
    "email": "Ramesh@gmail.com",
    "role": "USER"
}
```

**Step 3 — Add token to every protected request:**
```
Header: Authorization: Bearer eyJhbGciOiJIUzI1NiJ9...
```

Tokens expire after **24 hours**.

---

## 📬 Postman Examples

### Register
```json
POST /api/auth/register
Body:
{
    "name": "Ramesh Jadhav",
    "email": "Ramesh@gmail.com",
    "password": "secret123"
}
```

### Add a Book
```json
POST /api/books
Headers: Authorization: Bearer <token>
Body:
{
"title": "Wings of Fire",
"author": "A.P.J. Abdul Kalam",
"isbn": "9788173711466",
"quantity": 3
}
```

### Borrow a Book
```
POST /api/borrow/1
Headers: Authorization: Bearer <token>
(No body needed)
```

### Return a Book
```
PUT /api/borrow/return/1
Headers: Authorization: Bearer <token>
(No body needed)
```

### Get All Books (Paginated)
```
GET /api/books?page=0&size=5&sortBy=title
Headers: Authorization: Bearer <token>
```

---

## 🛠️ Tech Stack

| Layer | Technology |
|-------|-----------|
| Framework | Spring Boot 3.2 |
| Language | Java 17 |
| Database | MySQL 8 |
| ORM | Spring Data JPA / Hibernate |
| Security | Spring Security + JWT |
| Validation | Jakarta Validation |
| Build Tool | Maven |
| Utilities | Lombok |

---

## 💡 Key Concepts Used

- **MVC Architecture** — clean separation of Controller, Service, Repository
- **JWT Authentication** — stateless token-based security
- **DTO Pattern** — separate request/response objects from DB entities
- **Pagination & Sorting** — efficient data retrieval with `Pageable`
- **JPA Relationships** — `@OneToMany`, `@ManyToOne`, `@JoinColumn`
- **BCrypt Password Hashing** — passwords never stored in plain text
- **Global Exception Handling** — consistent error responses