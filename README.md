# ToDoList Elite

![Java](https://img.shields.io/badge/Java-21-orange?logo=openjdk)
![Spring Boot](https://img.shields.io/badge/Spring%20Boot-3.3.5-brightgreen?logo=springboot)
![Spring Security](https://img.shields.io/badge/Spring%20Security-6.3-brightgreen?logo=springsecurity)
![MySQL](https://img.shields.io/badge/MySQL-8.x-blue?logo=mysql)
![Thymeleaf](https://img.shields.io/badge/Thymeleaf-3.1-green?logo=thymeleaf)
![Maven](https://img.shields.io/badge/Maven-3.x-red?logo=apachemaven)
![License](https://img.shields.io/badge/License-MIT-yellow)

A full-stack task management web application built with Spring Boot, Spring Security, JPA/Hibernate, and Thymeleaf. Users can register, log in, create tasks, mark them as completed, and manage their personal to-do list through a responsive and modern UI with dark mode support.

> **Note:** This project is derived from the lab of the [**Amazon Junior Full Stack Developer**](https://www.coursera.org/professional-certificates/amazon-junior-software-developer) course on Coursera. It has been significantly extended with additional features, refactoring, security improvements, and UI enhancements beyond the original lab scope.

🌐 **Live Demo:** [todolist-production-d8bf.up.railway.app](https://todolist-production-d8bf.up.railway.app/)

---

## Screenshots

### 🖥️ Desktop

| Dashboard | Dark Mode |
|---|---|
| ![Dashboard](docs/screenshots/Dashboard.png) | ![Dark Mode](docs/screenshots/Dark-mode.png) |

| Tasks | Profile |
|---|---|
| ![Tasks](docs/screenshots/Tasks.png) | ![Profile](docs/screenshots/Profile.png) |

| Login | Register |
|---|---|
| ![Login](docs/screenshots/Login.png) | ![Register](docs/screenshots/Register.png) |

### 📱 Mobile

| Dashboard | Tasks | Profile | Dark Mode |
|---|---|---|---|
| ![Mobile Dashboard](docs/screenshots/mobile-dashboard.png) | ![Mobile Tasks](docs/screenshots/mobile-tasks.png) | ![Mobile Profile](docs/screenshots/mobile-profile.png) | ![Mobile Dark Mode](docs/screenshots/mobile-dark-mode.png) |

---

## Table of Contents

- [Features](#features)
- [Tech Stack](#tech-stack)
- [Project Structure](#project-structure)
- [Getting Started](#getting-started)
- [Configuration](#configuration)
- [API Endpoints](#api-endpoints)
- [Security](#security)
- [Testing](#testing)
- [Known Limitations](#known-limitations)

---

## Features

- **User Authentication** — Registration and login with BCrypt password hashing
- **Task Management** — Create, read, update, delete (CRUD) tasks
- **Task Filtering** — View tasks by status: pending today, total pending, completed
- **Dark Mode** — Toggle with persistent preference via `localStorage`
- **Responsive Design** — Optimized for desktop, tablet, and mobile
- **Global Exception Handling** — Structured error responses with appropriate HTTP status codes
- **Input Validation** — Server-side validation with `@Valid` and `@Validated`
- **Custom Exception** — `ResourceNotFoundException` for clean 404 handling

---

## Tech Stack

| Layer | Technology |
|---|---|
| Language | Java 21 |
| Framework | Spring Boot 3.3.5 |
| Security | Spring Security 6.3 |
| Persistence | Spring Data JPA + Hibernate 6.5 |
| Database | MySQL 8.x |
| Template Engine | Thymeleaf 3.1 |
| Validation | Jakarta Validation + Hibernate Validator |
| Build Tool | Maven 3.x |
| Testing | JUnit 5 + Mockito |
| Frontend | HTML5, CSS3, Vanilla JS, Boxicons |

---

## Project Structure

```
src/
├── main/
│   ├── java/com/todolist/elite/
│   │   ├── config/              # Spring Security configuration
│   │   ├── controller/          # MVC and REST controllers
│   │   │   └── auth/            # Registration controller
│   │   ├── exception/           # Global exception handler + custom exceptions
│   │   ├── model/               # JPA entities (Task, User)
│   │   │   └── security/        # Spring Security UserDetails adapter
│   │   ├── repository/          # Spring Data JPA repositories
│   │   ├── service/             # Business logic layer
│   │   │   └── security/        # JpaUserDetailsService
│   │   └── Application.java
│   └── resources/
│       ├── static/
│       │   ├── css/styles.css
│       │   ├── js/              # sidebar.js, index.js, register.js
│       │   └── images/
│       ├── templates/           # Thymeleaf views
│       │   └── fragments/       # sidebar, dashboard fragments
│       └── application.properties
└── test/
    └── java/com/todolist/elite/
        ├── controller/          # TaskControllerTest
        ├── error/               # GlobalExceptionHandlerTest
        ├── model/               # TaskValidationTest
        ├── service/             # TaskServiceTest
        └── ApplicationTests.java
```

---

## Getting Started

### Prerequisites

- Java 21+
- Maven 3.8+
- MySQL 8.x running locally

### Installation

1. **Clone the repository**
   ```bash
   git clone https://github.com/<your-username>/todolist-elite.git
   cd todolist-elite
   ```

2. **Configure the database** — see [Configuration](#configuration)

3. **Build and run**
   ```bash
   mvn clean install
   mvn spring-boot:run
   ```

4. **Open the application**
   ```
   http://localhost:8080
   ```

---

## Configuration

Edit `src/main/resources/application.properties`:

```properties
spring.datasource.url=jdbc:mysql://localhost:3306/<your_db>?useSSL=false&allowPublicKeyRetrieval=true&createDatabaseIfNotExist=true
spring.datasource.username=<your_username>
spring.datasource.password=<your_password>
spring.jpa.hibernate.ddl-auto=update
```

> The database schema is auto-generated by Hibernate on first run.

---

## API Endpoints

### Tasks — `/api/tasks`

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/tasks/all` | Get all tasks |
| `GET` | `/api/tasks/{id}` | Get task by ID |
| `GET` | `/api/tasks/title/{title}` | Get task by title |
| `GET` | `/api/tasks/pending` | Get all pending tasks |
| `GET` | `/api/tasks/completed` | Get all completed tasks |
| `GET` | `/api/tasks/today` | Get tasks due today |
| `POST` | `/api/tasks/add` | Create a new task |
| `GET` | `/api/tasks/update/{id}` | Load edit form for a task |
| `POST` | `/api/tasks/update` | Update an existing task |
| `POST` | `/api/tasks/complete/{id}` | Mark a task as completed |
| `DELETE` | `/api/tasks/delete/{id}` | Delete a task |

### Users — `/api/users`

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/api/users/all` | Get all users |
| `GET` | `/api/users/{id}` | Get user by ID |
| `GET` | `/api/users/username/{username}` | Get user by username |
| `GET` | `/api/users/email/{email}` | Get user by email |
| `PUT` | `/api/users/update` | Update a user |
| `DELETE` | `/api/users/delete` | Delete a user |

### Pages

| Method | Endpoint | Description |
|---|---|---|
| `GET` | `/` | Dashboard (home) |
| `GET` | `/tasks` | Tasks list |
| `GET` | `/tasks/add` | Add task form |
| `GET` | `/profile` | User profile |
| `GET` | `/login` | Login page |
| `GET` | `/register` | Registration page |

---

## Security

- Passwords are hashed using **BCrypt** (strength: 4)
- Authentication is handled via **Spring Security form login**
- Session is invalidated and cookies cleared on logout
- CSRF protection is **disabled** (not recommended for production)
- Static resources (`/css/**`, `/js/**`, `/images/**`) and `/login`, `/register` are publicly accessible
- All other endpoints require authentication

---

## Testing

Run all tests with:

```bash
mvn test
```

Test coverage includes:

| Test Class | Coverage |
|---|---|
| `TaskServiceTest` | `addTask`, `updateTask`, `deleteTask` |
| `TaskValidationTest` | Valid task, empty title validation |
| `GlobalExceptionHandlerTest` | All 6 exception handlers |
| `TaskControllerTest` | `GET /api/tasks/all` |
| `ApplicationTests` | Spring context loads |

---

## Known Limitations

- CSRF protection is disabled — enable it before deploying to production
- `/api/tasks/**` endpoints are publicly accessible — restrict in production
- BCrypt strength is set to `4` for development speed — increase to `12`+ for production
- No pagination on task lists
- No email verification on registration

---

## License

This project is licensed under the MIT License.
