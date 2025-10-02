# Java JDBC Employee Database CRUD Application

This project is a command-line Java application that demonstrates how to connect to a **MySQL** (or PostgreSQL) database using **JDBC** and perform the basic **CRUD** (Create, Read, Update, Delete) operations on an `employees` table.

## Objective

The goal was to master Java database connectivity by implementing a functional application using the core JDBC classes: `Connection`, `PreparedStatement`, and `ResultSet`.

## Prerequisites

To run this application, you need the following:

1.  **Java Development Kit (JDK)** installed.
2.  A running **MySQL** (or PostgreSQL) database instance.
3.  The appropriate **JDBC Connector JAR file** (e.g., `mysql-connector-java-x.x.x.jar`) added to the project's classpath.

## Database Setup (SQL)

You must first create the database and the required table. Connect to your database and run the following SQL:

```sql
CREATE DATABASE IF NOT EXISTS employeedb;
USE employeedb;
CREATE TABLE employees (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100) NOT NULL,
    position VARCHAR(100),
    salary DECIMAL(10, 2)
);
