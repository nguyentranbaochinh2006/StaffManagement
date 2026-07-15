# Staff Management System

A Java Web Application developed using Servlet/JSP for managing staff information in an organization.

This project was developed for the **SWT301 - Software Testing** course at FPT University.

---

# Features

### Authentication

- Login
- Logout
- Account Lock after 5 failed login attempts
- Role-based Authorization (Admin/User)
- Session Management

### Staff Management

- View Staff List
- Search Staff
- Filter Staff
- Pagination
- Create Staff
- Update Staff
- Delete Staff

### Export

- Export Staff List to Excel

---

# Technologies

- Java 17
- Jakarta Servlet 6.0
- JSP
- JSTL
- SQL Server
- Maven
- Apache Tomcat 10
- JUnit 5
- Mockito
- JaCoCo
- SpotBugs
- BCrypt

---

# Project Structure

```
src
├── main
│   ├── java
│   │   └── fu.swt301.sms
│   │       ├── servlet
│   │       ├── service
│   │       ├── dao
│   │       ├── entity
│   │       ├── filter
│   │       └── utils
│   │
│   └── webapp
│
└── test
    └── java
        └── fu.swt301.sms
            ├── dao
            ├── service
            ├── servlet
            ├── filter
            └── integration
```

---

# Database

Database Name

```
TestDB
```

Database Server

```
SQL Server
```

Connection

```
Server : localhost:1433
Database : TestDB
Username : sa
Password : 123
```

---

# Build

Clone project

```bash
git clone <your-github-url>
```

Go to project

```bash
cd StaffManagement
```

Compile

```bash
mvn clean install
```

Run Test

```bash
mvn clean test
```

Generate JaCoCo Report

```bash
mvn verify
```

---

# Test Summary

### Unit Test

- StaffDAOTest
- RoleDAOTest
- StaffServiceTest
- AuthServiceTest
- RoleServiceTest

### Integration Test

- AuthFilterIT
- LoginServletIT
- LogoutServletIT
- StaffListServletIT
- StaffDAOIT
- AuthServiceIT

### Static Analysis

- SpotBugs
- JaCoCo

---

# Screenshots

- Login Page
- Staff List
- Create Staff
- Update Staff
- Export Excel
- JaCoCo Report
- SpotBugs Report

(Add screenshots here)

---

# Authors

Nguyễn Trần Bảo Chinh

HE200404

FPT University

---

# License

This project is developed for educational purposes only.
