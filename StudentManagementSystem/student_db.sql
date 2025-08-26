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