# 🗄️ Java JDBC – Employee Database App

## 📌 Project Description
This project is a **Java-based Employee Database Application** developed using **JDBC (Java Database Connectivity)** and **MySQL**.  

The application connects to a MySQL database and performs basic **CRUD operations** (Create, Read, Update, Delete) on employee records.

This project demonstrates real-time database connectivity using Java.

---

## 🎯 Objective
The objective of this project is to:

- Connect Java application to MySQL database  
- Perform CRUD operations using JDBC  
- Use PreparedStatement for secure queries  
- Handle SQL exceptions properly  
- Understand database connectivity in Java  

---

## 🛠 Technologies Used
- Java (JDK 17 or above)  
- MySQL  
- JDBC (MySQL Connector/J)  
- VS Code / IntelliJ  
- Git & GitHub  

---

## 📂 Project Structure
```
JDBC-Employee-App/
│
├── EmployeeApp.java
├── screenshot.png
└── README.md
```

---

## 🗃 Database Setup

### Step 1: Create Database
```sql
CREATE DATABASE company;
USE company;

CREATE TABLE employee (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50),
    salary DOUBLE
);
```

---

## ▶️ How to Run the Program

### Step 1: Compile
```bash
javac EmployeeApp.java
```

### Step 2: Run (Include JDBC Driver in classpath)
```bash
java -cp .:mysql-connector-j-9.6.0.jar EmployeeApp
```

---

## 💻 Features
- Add employee  
- View all employees  
- Update employee salary  
- Delete employee  
- Menu-driven console interface  
- Secure queries using PreparedStatement  

---

## 🧠 JDBC Concepts Used
- Connection  
- DriverManager  
- PreparedStatement  
- ResultSet  
- SQL Exception Handling  
- CRUD Operations  

---

## 🔐 Security
- Used `PreparedStatement` to prevent SQL Injection  
- Proper exception handling implemented  

---

## 🎓 Learning Outcome
- How to connect Java to MySQL  
- How CRUD operations work in databases  
- Difference between Statement and PreparedStatement  
- How to handle SQL exceptions  
- How to manage database connections properly  
