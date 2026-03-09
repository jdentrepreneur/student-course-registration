-- Insert sample courses
INSERT INTO courses (name, duration_weeks, instructor_name, fee, available_seats) VALUES
('Java Programming', 12, 'John Doe', 500.00, 30),
('Web Development', 10, 'Jane Smith', 450.00, 25),
('Database Design', 8, 'Bob Wilson', 400.00, 20),
('Spring Boot Advanced', 6, 'Alice Johnson', 600.00, 15);

-- Insert sample students
INSERT INTO students (name, email, phone, course_id, enrollment_date, active) VALUES
('Rajesh Kumar', 'rajesh@example.com', '9876543210', 1, CURDATE(), true),
('Priya Singh', 'priya@example.com', '9876543211', 1, CURDATE(), true),
('Amit Patel', 'amit@example.com', '9876543212', 2, CURDATE(), true),
('Neha Sharma', 'neha@example.com', '9876543213', 2, CURDATE(), true),
('Vikram Desai', 'vikram@example.com', '9876543214', 3, CURDATE(), true);
