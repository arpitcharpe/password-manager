# Password Manager (Java + JDBC + MySQL)

A console-based Password Manager built using **Java**, **JDBC**, and **MySQL**. This project allows users to generate secure passwords, store them in a MySQL database, search, update, and delete saved passwords.

---

## Features

- Generate secure random passwords
- Save generated passwords
- Save existing passwords manually
- View all saved passwords
- Search passwords by Website or Username
- Update passwords
- Delete passwords
- Show total number of saved passwords
- View passwords created today

---

## Technologies Used

- Java
- JDBC
- MySQL

---

## Requirements

- Java JDK 21
- MySQL Server 8.x
- MySQL Connector (JDBC Driver)

---

## Database Setup

Run the following SQL script to create the required database and table:

```sql
schema.sql
```

---

## JDBC Driver

This project uses **MySQL Connector/J** for database connectivity.

Download it from the official MySQL website:
https://dev.mysql.com/downloads/connector/j/

After downloading, add the JAR file to your project's libraries.

---

## Configuration

Open `DBConnector.java` and update your MySQL credentials.

```java
String url = "jdbc:mysql://localhost:3306/password_manager";
String user = "username";
String password = "password";
```

---

## How to Run

1. Clone this repository.
2. Run `schema.sql` in MySQL.
3. Download and add **MySQL Connector/J** to your project.
4. Update the database credentials in `DBConnector.java`.
5. Run `Main.java`.

---

## Author

**Arpit Charpe**
