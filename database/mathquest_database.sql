-- ═══════════════════════════════════════════════════════════════════════════
-- MathQuest CAI System - MySQL Database Schema
-- Grade 3 Mathematics Computer-Aided Instruction
-- ═══════════════════════════════════════════════════════════════════════════

-- Drop database if exists (BE CAREFUL WITH THIS IN PRODUCTION!)
DROP DATABASE IF EXISTS mathquest_cai;

-- Create database
CREATE DATABASE mathquest_cai 
CHARACTER SET utf8mb4 
COLLATE utf8mb4_unicode_ci;

-- Use the database
USE mathquest_cai;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 1: Student
-- Stores student account information and progress
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Student (
    Student_Id VARCHAR(10) PRIMARY KEY,
    Student_FirstName VARCHAR(50) NOT NULL,
    Student_LastName VARCHAR(50) NOT NULL,
    GradeLevel INT NOT NULL CHECK (GradeLevel >= 1 AND GradeLevel <= 12),
    Student_Email VARCHAR(100) UNIQUE NOT NULL,
    Username VARCHAR(30) UNIQUE NOT NULL,
    Password VARCHAR(255) NOT NULL, -- In production, store hashed passwords!
    Total_Points INT DEFAULT 0,
    Date_Registered DATETIME DEFAULT CURRENT_TIMESTAMP,
    Last_Login DATETIME DEFAULT NULL,
    INDEX idx_username (Username),
    INDEX idx_email (Student_Email)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 2: Lesson
-- Stores lesson information and unlock requirements
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Lesson (
    Lesson_Id INT PRIMARY KEY AUTO_INCREMENT,
    Lesson_Name VARCHAR(100) NOT NULL,
    Description TEXT,
    MinLevelRequirement INT DEFAULT 0,
    Lesson_Order INT NOT NULL,
    Total_Questions INT DEFAULT 0,
    Max_Points INT DEFAULT 0,
    Emoji VARCHAR(10) DEFAULT '📚',
    Color VARCHAR(20) DEFAULT '#E3F2FD',
    Created_Date DATETIME DEFAULT CURRENT_TIMESTAMP,
    INDEX idx_order (Lesson_Order)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 3: Question
-- Stores individual questions for each lesson
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Question (
    Question_Id INT PRIMARY KEY AUTO_INCREMENT,
    Lesson_Id INT NOT NULL,
    Question_Text TEXT NOT NULL,
    Points INT DEFAULT 10,
    Difficulty_Level ENUM('Easy', 'Medium', 'Hard') DEFAULT 'Easy',
    Question_Order INT NOT NULL,
    Created_Date DATETIME DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (Lesson_Id) REFERENCES Lesson(Lesson_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    INDEX idx_lesson (Lesson_Id),
    INDEX idx_order (Question_Order)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 4: Choice
-- Stores answer choices for each question
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Choice (
    Choice_Id INT PRIMARY KEY AUTO_INCREMENT,
    Question_Id INT NOT NULL,
    Choice_Text VARCHAR(255) NOT NULL,
    Choice_Order INT NOT NULL, -- A=0, B=1, C=2, D=3
    Is_Correct BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (Question_Id) REFERENCES Question(Question_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    INDEX idx_question (Question_Id)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 5: Attempt
-- Stores each quiz attempt by a student
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Attempt (
    Attempt_Id INT PRIMARY KEY AUTO_INCREMENT,
    Student_Id VARCHAR(10) NOT NULL,
    Lesson_Id INT NOT NULL,
    Score INT DEFAULT 0,
    Total_Questions INT DEFAULT 0,
    Correct_Answers INT DEFAULT 0,
    Date_Attempted DATETIME DEFAULT CURRENT_TIMESTAMP,
    Time_Taken INT DEFAULT 0, -- In seconds
    Percentage DECIMAL(5,2) DEFAULT 0.00,
    Status ENUM('Completed', 'Incomplete') DEFAULT 'Completed',
    FOREIGN KEY (Student_Id) REFERENCES Student(Student_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    FOREIGN KEY (Lesson_Id) REFERENCES Lesson(Lesson_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    INDEX idx_student (Student_Id),
    INDEX idx_lesson (Lesson_Id),
    INDEX idx_date (Date_Attempted)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- TABLE 6: Result
-- Stores individual question results within each attempt
-- ═══════════════════════════════════════════════════════════════════════════
CREATE TABLE Result (
    Result_Id INT PRIMARY KEY AUTO_INCREMENT,
    Attempt_Id INT NOT NULL,
    Question_Id INT NOT NULL,
    Choice_Id INT DEFAULT NULL, -- NULL if unanswered (timeout)
    Points_Earned INT DEFAULT 0,
    Time_Spent INT DEFAULT 0, -- Seconds spent on this question
    Is_Correct BOOLEAN DEFAULT FALSE,
    FOREIGN KEY (Attempt_Id) REFERENCES Attempt(Attempt_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    FOREIGN KEY (Question_Id) REFERENCES Question(Question_Id) 
        ON DELETE CASCADE 
        ON UPDATE CASCADE,
    FOREIGN KEY (Choice_Id) REFERENCES Choice(Choice_Id) 
        ON DELETE SET NULL 
        ON UPDATE CASCADE,
    INDEX idx_attempt (Attempt_Id),
    INDEX idx_question (Question_Id)
) ENGINE=InnoDB;

-- ═══════════════════════════════════════════════════════════════════════════
-- INSERT SAMPLE DATA
-- ═══════════════════════════════════════════════════════════════════════════

-- ─── STUDENTS ───────────────────────────────────────────────────────────────
INSERT INTO Student (Student_Id, Student_FirstName, Student_LastName, GradeLevel, Student_Email, Username, Password, Total_Points) VALUES
('S001', 'Maria', 'Santos', 3, 'maria.santos@school.com', 'maria', 'pass123', 480),
('S002', 'Juan', 'Dela Cruz', 3, 'juan.delacruz@school.com', 'juan', 'pass123', 420),
('S003', 'Ana', 'Reyes', 3, 'ana.reyes@school.com', 'ana', 'pass123', 390),
('S004', 'Carlos', 'Mendoza', 3, 'carlos.mendoza@school.com', 'carlos', 'pass123', 310),
('S005', 'Sofia', 'Lopez', 3, 'sofia.lopez@school.com', 'sofia', 'pass123', 270),
('DEMO', 'Demo', 'Student', 3, 'demo@school.com', 'student', 'pass123', 170);

-- ─── LESSONS ────────────────────────────────────────────────────────────────
INSERT INTO Lesson (Lesson_Name, Description, MinLevelRequirement, Lesson_Order, Total_Questions, Max_Points, Emoji, Color) VALUES
('Counting & Numbers', 'Count from 1 to 100 and understand place value!', 0, 1, 5, 50, '🔢', '#E3F2FD'),
('Addition Fun', 'Add two- and three-digit numbers!', 30, 2, 5, 70, '➕', '#FFF8E1'),
('Subtraction Adventure', 'Subtract numbers and find the difference!', 80, 3, 5, 70, '➖', '#F3E5F5'),
('Multiplication Magic', 'Discover the magic of multiplication!', 160, 4, 5, 80, '✖️', '#E8F5E9'),
('Division Discovery', 'Share equally using division!', 250, 5, 5, 80, '➗', '#FBE9E7'),
('Fractions Fun', 'Understand halves, thirds, and quarters!', 350, 6, 5, 85, '🍕', '#E0F7FA');

-- ─── LESSON 1: COUNTING & NUMBERS ───────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(1, 'What number comes after 29?', 10, 'Easy', 1),
(1, 'How many tens are in the number 50?', 10, 'Easy', 2),
(1, 'Which number is greatest?', 10, 'Medium', 3),
(1, 'What is 40 + 7?', 10, 'Easy', 4),
(1, 'Count by 5s: 5, 10, 15, ___', 10, 'Easy', 5);

-- Choices for Lesson 1
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(1, '28', 0, FALSE), (1, '30', 1, TRUE), (1, '31', 2, FALSE), (1, '20', 3, FALSE),
(2, '4', 0, FALSE), (2, '5', 1, TRUE), (2, '6', 2, FALSE), (2, '3', 3, FALSE),
(3, '47', 0, FALSE), (3, '39', 1, FALSE), (3, '82', 2, TRUE), (3, '61', 3, FALSE),
(4, '407', 0, FALSE), (4, '74', 1, FALSE), (4, '47', 2, TRUE), (4, '57', 3, FALSE),
(5, '18', 0, FALSE), (5, '19', 1, FALSE), (5, '20', 2, TRUE), (5, '25', 3, FALSE);

-- ─── LESSON 2: ADDITION FUN ─────────────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(2, 'What is 13 + 25?', 10, 'Easy', 1),
(2, 'What is 47 + 36?', 15, 'Medium', 2),
(2, 'Sam has 24 apples. He gets 18 more. How many now?', 15, 'Medium', 3),
(2, 'What is 100 + 200 + 50?', 15, 'Medium', 4),
(2, 'What is 56 + 44?', 15, 'Easy', 5);

-- Choices for Lesson 2
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(6, '37', 0, FALSE), (6, '38', 1, TRUE), (6, '35', 2, FALSE), (6, '39', 3, FALSE),
(7, '73', 0, FALSE), (7, '83', 1, TRUE), (7, '75', 2, FALSE), (7, '84', 3, FALSE),
(8, '32', 0, FALSE), (8, '42', 1, TRUE), (8, '43', 2, FALSE), (8, '41', 3, FALSE),
(9, '300', 0, FALSE), (9, '350', 1, TRUE), (9, '450', 2, FALSE), (9, '250', 3, FALSE),
(10, '90', 0, FALSE), (10, '100', 1, TRUE), (10, '110', 2, FALSE), (10, '95', 3, FALSE);

-- ─── LESSON 3: SUBTRACTION ADVENTURE ────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(3, 'What is 15 − 7?', 10, 'Easy', 1),
(3, 'What is 50 − 23?', 15, 'Medium', 2),
(3, 'A basket had 30 oranges. 14 were eaten. How many left?', 15, 'Medium', 3),
(3, 'What is 100 − 45?', 15, 'Medium', 4),
(3, 'Which subtraction equals 9?', 15, 'Medium', 5);

-- Choices for Lesson 3
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(11, '6', 0, FALSE), (11, '7', 1, FALSE), (11, '8', 2, TRUE), (11, '9', 3, FALSE),
(12, '27', 0, TRUE), (12, '28', 1, FALSE), (12, '37', 2, FALSE), (12, '23', 3, FALSE),
(13, '14', 0, FALSE), (13, '15', 1, FALSE), (13, '16', 2, TRUE), (13, '17', 3, FALSE),
(14, '55', 0, TRUE), (14, '65', 1, FALSE), (14, '45', 2, FALSE), (14, '50', 3, FALSE),
(15, '17−7', 0, FALSE), (15, '15−6', 1, FALSE), (15, '12−3', 2, FALSE), (15, '18−9', 3, TRUE);

-- ─── LESSON 4: MULTIPLICATION MAGIC ─────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(4, 'What is 3 × 4?', 15, 'Easy', 1),
(4, 'What is 5 × 6?', 15, 'Easy', 2),
(4, 'There are 4 bags with 7 apples each. How many apples total?', 15, 'Medium', 3),
(4, 'What is 8 × 3?', 15, 'Easy', 4),
(4, 'What is 9 × 9?', 20, 'Hard', 5);

-- Choices for Lesson 4
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(16, '7', 0, FALSE), (16, '10', 1, FALSE), (16, '12', 2, TRUE), (16, '14', 3, FALSE),
(17, '25', 0, FALSE), (17, '30', 1, TRUE), (17, '35', 2, FALSE), (17, '11', 3, FALSE),
(18, '11', 0, FALSE), (18, '24', 1, FALSE), (18, '28', 2, TRUE), (18, '32', 3, FALSE),
(19, '21', 0, FALSE), (19, '22', 1, FALSE), (19, '24', 2, TRUE), (19, '26', 3, FALSE),
(20, '72', 0, FALSE), (20, '81', 1, TRUE), (20, '90', 2, FALSE), (20, '79', 3, FALSE);

-- ─── LESSON 5: DIVISION DISCOVERY ──────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(5, 'What is 12 ÷ 3?', 15, 'Easy', 1),
(5, 'What is 20 ÷ 4?', 15, 'Easy', 2),
(5, 'Share 18 cookies among 3 friends. Each gets:', 15, 'Medium', 3),
(5, 'What is 30 ÷ 6?', 15, 'Easy', 4),
(5, 'What is 45 ÷ 9?', 20, 'Medium', 5);

-- Choices for Lesson 5
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(21, '3', 0, FALSE), (21, '4', 1, TRUE), (21, '5', 2, FALSE), (21, '6', 3, FALSE),
(22, '4', 0, FALSE), (22, '5', 1, TRUE), (22, '6', 2, FALSE), (22, '7', 3, FALSE),
(23, '5', 0, FALSE), (23, '6', 1, TRUE), (23, '7', 2, FALSE), (23, '8', 3, FALSE),
(24, '4', 0, FALSE), (24, '5', 1, TRUE), (24, '6', 2, FALSE), (24, '7', 3, FALSE),
(25, '4', 0, FALSE), (25, '5', 1, TRUE), (25, '6', 2, FALSE), (25, '7', 3, FALSE);

-- ─── LESSON 6: FRACTIONS FUN ────────────────────────────────────────────────
INSERT INTO Question (Lesson_Id, Question_Text, Points, Difficulty_Level, Question_Order) VALUES
(6, 'What fraction is shaded when a pizza is split into 4 equal parts and 1 is shaded?', 15, 'Easy', 1),
(6, 'Which fraction is bigger: 1/2 or 1/4?', 15, 'Easy', 2),
(6, 'How many fourths equal one whole?', 15, 'Easy', 3),
(6, 'What is 1/2 + 1/2?', 20, 'Medium', 4),
(6, 'A chocolate bar has 6 pieces. Maria eats 2. What fraction did she eat?', 20, 'Hard', 5);

-- Choices for Lesson 6
INSERT INTO Choice (Question_Id, Choice_Text, Choice_Order, Is_Correct) VALUES
(26, '1/4', 0, TRUE), (26, '1/2', 1, FALSE), (26, '3/4', 2, FALSE), (26, '1/3', 3, FALSE),
(27, '1/4', 0, FALSE), (27, '1/2', 1, TRUE), (27, 'Equal', 2, FALSE), (27, 'Depends', 3, FALSE),
(28, '2', 0, FALSE), (28, '3', 1, FALSE), (28, '4', 2, TRUE), (28, '5', 3, FALSE),
(29, '1/4', 0, FALSE), (29, '2/4', 1, FALSE), (29, '1', 2, TRUE), (29, '2', 3, FALSE),
(30, '2/4', 0, FALSE), (30, '1/3', 1, TRUE), (30, '2/3', 2, FALSE), (30, '1/6', 3, FALSE);

-- ─── SAMPLE ATTEMPTS & RESULTS ──────────────────────────────────────────────
-- Demo student completed Lesson 1
INSERT INTO Attempt (Student_Id, Lesson_Id, Score, Total_Questions, Correct_Answers, Time_Taken, Percentage, Status) VALUES
('DEMO', 1, 50, 5, 5, 87, 100.00, 'Completed');

-- Result details for that attempt
INSERT INTO Result (Attempt_Id, Question_Id, Choice_Id, Points_Earned, Time_Spent, Is_Correct) VALUES
(1, 1, 2, 10, 15, TRUE),
(1, 2, 6, 10, 18, TRUE),
(1, 3, 11, 10, 21, TRUE),
(1, 4, 15, 10, 14, TRUE),
(1, 5, 19, 10, 19, TRUE);

-- Demo student completed Lesson 2
INSERT INTO Attempt (Student_Id, Lesson_Id, Score, Total_Questions, Correct_Answers, Time_Taken, Percentage, Status) VALUES
('DEMO', 2, 70, 5, 5, 105, 100.00, 'Completed');

INSERT INTO Result (Attempt_Id, Question_Id, Choice_Id, Points_Earned, Time_Spent, Is_Correct) VALUES
(2, 6, 22, 10, 19, TRUE),
(2, 7, 26, 15, 23, TRUE),
(2, 8, 30, 15, 25, TRUE),
(2, 9, 34, 15, 20, TRUE),
(2, 10, 38, 15, 18, TRUE);

-- ═══════════════════════════════════════════════════════════════════════════
-- USEFUL QUERIES FOR TESTING
-- ═══════════════════════════════════════════════════════════════════════════

-- View all students
-- SELECT * FROM Student;

-- View all lessons with their requirements
-- SELECT Lesson_Id, Lesson_Name, MinLevelRequirement, Total_Questions, Max_Points FROM Lesson ORDER BY Lesson_Order;

-- View questions for a specific lesson
-- SELECT q.Question_Id, q.Question_Text, q.Points FROM Question q WHERE q.Lesson_Id = 1 ORDER BY q.Question_Order;

-- View choices for a specific question
-- SELECT Choice_Id, Choice_Text, Is_Correct FROM Choice WHERE Question_Id = 1 ORDER BY Choice_Order;

-- Get student's total points
-- SELECT Student_FirstName, Student_LastName, Total_Points FROM Student WHERE Student_Id = 'DEMO';

-- Get student's completed lessons
-- SELECT DISTINCT l.Lesson_Name, a.Score, a.Percentage, a.Date_Attempted 
-- FROM Attempt a 
-- JOIN Lesson l ON a.Lesson_Id = l.Lesson_Id 
-- WHERE a.Student_Id = 'DEMO' 
-- ORDER BY a.Date_Attempted DESC;

-- Get leaderboard (top students by points)
-- SELECT Student_FirstName, Student_LastName, Total_Points 
-- FROM Student 
-- ORDER BY Total_Points DESC 
-- LIMIT 10;

-- Get detailed results for a specific attempt
-- SELECT r.Result_Id, q.Question_Text, c.Choice_Text, r.Points_Earned, r.Is_Correct
-- FROM Result r
-- JOIN Question q ON r.Question_Id = q.Question_Id
-- LEFT JOIN Choice c ON r.Choice_Id = c.Choice_Id
-- WHERE r.Attempt_Id = 1;

-- ═══════════════════════════════════════════════════════════════════════════
-- END OF SCHEMA
-- ═══════════════════════════════════════════════════════════════════════════
