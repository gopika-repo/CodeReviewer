-- Create database
CREATE DATABASE IF NOT EXISTS code_reviewer_db;
USE code_reviewer_db;

-- Table for code submissions
CREATE TABLE IF NOT EXISTS code_submissions (
    submission_id INT PRIMARY KEY AUTO_INCREMENT,
    code_text TEXT NOT NULL,
    language VARCHAR(50) NOT NULL,
    submitted_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    has_errors BOOLEAN DEFAULT FALSE,
    error_message TEXT
);

-- Table for code reviews
CREATE TABLE IF NOT EXISTS code_reviews (
    review_id INT PRIMARY KEY AUTO_INCREMENT,
    submission_id INT,
    review_text TEXT NOT NULL,
    suggestions TEXT,
    complexity_score INT,
    security_issues TEXT,
    reviewed_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    FOREIGN KEY (submission_id) REFERENCES code_submissions(submission_id) ON DELETE CASCADE
);

-- Sample data
INSERT INTO code_submissions (code_text, language, has_errors) VALUES
('public class Test { public static void main(String[] args) { System.out.println("Hello"); } }', 'java', false),
('function add(a,b) { return a + b }', 'javascript', false);
