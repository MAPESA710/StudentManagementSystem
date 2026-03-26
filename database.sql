CREATE DATABASE sms_db;
USE sms_db;

CREATE TABLE students (
    student_id INT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(100) NOT NULL,
    age INT,
    enrollment_number VARCHAR(20) UNIQUE NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE courses (
    course_id INT PRIMARY KEY AUTO_INCREMENT,
    course_code VARCHAR(20) UNIQUE NOT NULL,
    course_name VARCHAR(100) NOT NULL,
    credits INT
);

CREATE TABLE enrollments (
    enrollment_id INT PRIMARY KEY AUTO_INCREMENT,
    student_id INT NOT NULL,
    course_id INT NOT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE CASCADE,
    FOREIGN KEY (course_id) REFERENCES courses(course_id) ON DELETE CASCADE,
    UNIQUE KEY unique_enrollment (student_id, course_id)
);

CREATE TABLE grades (
    grade_id INT PRIMARY KEY AUTO_INCREMENT,
    enrollment_id INT NOT NULL,
    grade VARCHAR(5),
    FOREIGN KEY (enrollment_id) REFERENCES enrollments(enrollment_id) ON DELETE CASCADE
);

CREATE TABLE users (
    user_id INT PRIMARY KEY AUTO_INCREMENT,
    username VARCHAR(50) UNIQUE NOT NULL,
    password VARCHAR(255) NOT NULL,
    role ENUM('admin','student') NOT NULL,
    student_id INT NULL,
    FOREIGN KEY (student_id) REFERENCES students(student_id) ON DELETE SET NULL
);

INSERT INTO users (username, password, role) VALUES ('admin', 'admin123', 'admin');

DESCRIBE courses;
DESCRIBE enrollments;
DESCRIBE grades;

INSERT INTO students (name, age, enrollment_number) VALUES 
('John Doe', 20, 'S001'),
('Jane Smith', 22, 'S002'),
('Bob Johnson', 21, 'S003');

INSERT INTO courses (course_code, course_name, credits) VALUES 
('CS101', 'Introduction to Programming', 3),
('MATH201', 'Calculus I', 4),
('PHYS101', 'Physics Fundamentals', 3);

SELECT*FROM students;
SELECT*FROM courses;

DESCRIBE grades;

INSERT INTO users (username, password, role, student_id) 
VALUES ('john', 'pass123', 'student', 1);
