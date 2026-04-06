# 🎓 Student Management System (Java + JDBC + PostgreSQL)

## 📌 Project Description

This is a console-based **Student Management System** developed using Java and JDBC.
The application allows users to perform basic **CRUD operations** (Create, Read, Update, Delete) on student records stored in a PostgreSQL database.

---

## 🚀 Features

* ➕ Add new student
* 📖 View all students
* ✏️ Update student details (Name, Age, Course)
* ❌ Delete student
* ✅ Input validation and error handling

---

## 🛠️ Technologies Used

* Java
* JDBC (Java Database Connectivity)
* PostgreSQL
* SQL

---

## 🧱 Project Structure

```
student-management/
│
├── Student.java              // Model class
├── StudentDAO.java           // Database operations (CRUD)
├── DatabaseConnection.java   // DB connection setup
└── Main.java                 // Main program (menu-driven)
```

---

## 🗄️ Database Setup

### Step 1: Create Database

```sql
CREATE DATABASE student_db;
```

### Step 2: Create Table

```sql
CREATE TABLE students (
    id SERIAL PRIMARY KEY,
    name VARCHAR(100),
    age INT,
    course VARCHAR(100)
);
```

---

## ⚙️ Configuration

Update database credentials in `DatabaseConnection.java`:

```java
//private static final String URL = "/localhost:5432/student_db";
//private static final String USER = "postgres";
//private static final String PASSWORD = "your_password";
```

---

## ▶️ How to Run

1. Clone the repository
2. Open project in IDE (IntelliJ / Eclipse)
3. Add PostgreSQL JDBC driver (`.jar`) to project
4. Setup database (as above)
5. Run `Main.java`

---

## 🧪 Sample Output

```
===== Student Management System =====
1. Add Student
2. View Students
3. Update Student
4. Delete Student
5. Exit
```

---

## 🧠 Concepts Covered

* Object-Oriented Programming (OOP)
* JDBC (Connection, PreparedStatement, ResultSet)
* CRUD Operations
* Exception Handling
* Menu-driven programming

---

## 🚀 Future Improvements

* 🔍 Search student by ID
* 📊 Pagination for large data
* 🌐 Convert to Spring Boot REST API
* 🖥️ Add frontend (React / Web UI)
* 🔐 User authentication system

---

## 👨‍💻 Author

**Prashant Sharma**

---

## ⭐ Acknowledgment

This project is built for learning backend development using Java and database integration.

---
