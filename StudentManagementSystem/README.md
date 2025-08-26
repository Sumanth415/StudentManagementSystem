# Student Management System (Core Java + JDBC + MySQL)

A simple console-based CRUD app to manage student records using **Core Java**, **JDBC**, and **MySQL**.

## Features
- Add a student
- View all students
- Update a student
- Delete a student

## Tech Stack
- Java 8+
- MySQL 5.7/8.0+
- JDBC (MySQL Connector/J)

## Database Setup
Run the SQL script:
```sql
-- student_db.sql
CREATE DATABASE IF NOT EXISTS student_db;
USE student_db;

DROP TABLE IF EXISTS students;

CREATE TABLE students (
    id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(50) NOT NULL,
    age INT NOT NULL CHECK (age > 0),
    grade VARCHAR(10) NOT NULL
);

-- Optional seed data
INSERT INTO students (name, age, grade) VALUES
('Aarav', 18, 'A'),
('Diya', 19, 'B');
```
Or simply execute: `mysql -u root -p < student_db.sql`

## Configure DB Credentials
Edit `DBConnection.java` to match your MySQL URL, user, and password:
```java
private static final String URL = "jdbc:mysql://localhost:3306/student_db?useSSL=false&serverTimezone=UTC";
private static final String USER = "root";
private static final String PASSWORD = "your_password";
```

> Tip: You can also export env vars and use them (already supported in code):
`DB_URL`, `DB_USER`, `DB_PASSWORD`

## Download MySQL Connector/J
Download the MySQL JDBC driver (Connector/J) from Oracle and place the JAR in the `lib/` folder (create it if it doesn't exist).
For example: `lib/mysql-connector-j-8.4.0.jar`

## Build & Run (Windows)
```bat
:: Build
mkdir bin
javac -cp lib\mysql-connector-j-8.4.0.jar -d bin src\com\sms\*.java

:: Run
java -cp "bin;lib\mysql-connector-j-8.4.0.jar" com.sms.StudentManagementSystem
```

## Build & Run (macOS/Linux)
```bash
# Build
mkdir -p bin
javac -cp lib/mysql-connector-j-8.4.0.jar -d bin src/com/sms/*.java

# Run
java -cp "bin:lib/mysql-connector-j-8.4.0.jar" com.sms.StudentManagementSystem
```

## Project Structure
```
StudentManagementSystem/
├─ src/
│  └─ com/sms/
│     ├─ DBConnection.java
│     ├─ Student.java
│     ├─ StudentDAO.java
│     └─ StudentManagementSystem.java
├─ student_db.sql
├─ README.md
├─ .gitignore
└─ lib/                 # put mysql-connector-j-*.jar here
```

## Notes
- Uses try-with-resources for JDBC safety.
- Uses `PreparedStatement` to prevent SQL injection.
- Scanner input handling is robust (`nextLine()` based) to avoid newline issues.
- Minimal validation for empty names and non-positive ages.
```