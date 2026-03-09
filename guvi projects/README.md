# Student Course Registration System

A comprehensive Spring Boot application for managing student course registrations with a modern web interface.

## 🚀 Features

- **Full-Stack Application**: Spring Boot backend with HTML/CSS/JavaScript frontend
- **Database Integration**: MySQL with JPA/Hibernate
- **REST API**: Complete CRUD operations for courses and students
- **Modern UI**: Responsive design with dark theme
- **Data Validation**: Server-side validation with proper error handling
- **Search & Filter**: Find students by name and filter by course
- **Sample Data**: Pre-populated with test data for immediate use

## 🛠️ Technology Stack

### Backend
- **Java 21** - Latest LTS version
- **Spring Boot 3.5.11** - Latest stable version with full support
- **Spring Data JPA** - Database operations
- **Spring Web** - REST API development
- **Spring Validation** - Input validation
- **MySQL** - Database
- **Lombok** - Code generation

### Frontend
- **HTML5** - Structure
- **CSS3** - Styling with modern design
- **JavaScript (ES6+)** - Dynamic functionality
- **Fetch API** - HTTP requests

## 📋 Prerequisites

- **Java 21** or higher
- **Maven 3.6+**
- **MySQL 8.0+**
- **Git**

## 🗄️ Database Setup

1. **Install MySQL** and start the service
2. **Create database**:
   ```sql
   CREATE DATABASE student_registration;
   ```
3. **Create user** (optional, or use root):
   ```sql
   CREATE USER 'student_app'@'localhost' IDENTIFIED BY 'StrongPassword123!';
   GRANT ALL PRIVILEGES ON student_registration.* TO 'student_app'@'localhost';
   FLUSH PRIVILEGES;
   ```

## 🚀 Quick Start

1. **Clone the repository**:
   ```bash
   git clone https://github.com/your-username/student-course-registration.git
   cd student-course-registration
   ```

2. **Configure database** in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.url=jdbc:mysql://localhost:3306/student_registration
   spring.datasource.username=your_username
   spring.datasource.password=your_password
   ```

3. **Run the application**:
   ```bash
   mvn spring-boot:run
   ```

4. **Access the application**:
   - **URL**: http://localhost:8081/
   - **API Base**: http://localhost:8081/api/

## 📊 API Endpoints

### Courses
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/courses` | Get all courses |
| GET | `/api/courses/{id}` | Get course by ID |
| POST | `/api/courses` | Create new course |
| PUT | `/api/courses/{id}` | Update course |
| DELETE | `/api/courses/{id}` | Delete course |

### Students
| Method | Endpoint | Description |
|--------|----------|-------------|
| GET | `/api/students` | Get all students |
| GET | `/api/students?name=john` | Search by name |
| GET | `/api/students?courseId=1` | Filter by course |
| GET | `/api/students/{id}` | Get student by ID |
| POST | `/api/students` | Create new student |
| PUT | `/api/students/{id}` | Update student |
| DELETE | `/api/students/{id}` | Delete student |

## 🎨 Sample Data

The application comes with pre-populated sample data:

### Courses (6 total)
- Java Programming (12 weeks, 30 seats)
- Web Development (10 weeks, 25 seats)
- Database Design (8 weeks, 20 seats)
- Spring Boot Advanced (6 weeks, 15 seats)

### Students (7 total)
- Rajesh Kumar, Priya Singh (Java Programming)
- Amit Patel, Neha Sharma (Web Development)
- Vikram Desai (Database Design)

## 🏗️ Project Structure

```
student-course-registration/
├── src/main/java/com/example/studentregistration/
│   ├── StudentCourseRegistrationApplication.java
│   ├── controller/
│   │   ├── CourseController.java
│   │   └── StudentController.java
│   ├── service/
│   │   ├── CourseService.java
│   │   └── StudentService.java
│   ├── repository/
│   │   ├── CourseRepository.java
│   │   └── StudentRepository.java
│   ├── entity/
│   │   ├── Course.java
│   │   └── Student.java
│   ├── dto/
│   │   ├── CourseRequest.java
│   │   └── StudentRequest.java
│   └── exception/
│       ├── BadRequestException.java
│       ├── GlobalExceptionHandler.java
│       └── ResourceNotFoundException.java
├── src/main/resources/
│   ├── application.properties
│   └── static/
│       ├── index.html
│       ├── styles.css
│       └── app.js
├── .gitignore
├── pom.xml
├── README.md
└── sample-data.sql
```

## 🔧 Configuration

### Application Properties
```properties
# Server
server.port=8081

# Database
spring.datasource.url=jdbc:mysql://localhost:3306/student_registration
spring.datasource.username=student_app
spring.datasource.password=StrongPassword123!

# JPA
spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true
```

## 🧪 Testing the API

### Using PowerShell
```powershell
# Get all courses
Invoke-WebRequest -Uri 'http://localhost:8081/api/courses' -UseBasicParsing

# Get all students
Invoke-WebRequest -Uri 'http://localhost:8081/api/students' -UseBasicParsing

# Create a course
$body = @{
    name = "Python Programming"
    durationWeeks = 8
    instructorName = "Dr. Smith"
    fee = 550.00
    availableSeats = 25
} | ConvertTo-Json

Invoke-WebRequest -Uri 'http://localhost:8081/api/courses' `
    -Method POST `
    -Body $body `
    -ContentType 'application/json' `
    -UseBasicParsing
```

## 🤝 Contributing

1. Fork the repository
2. Create a feature branch (`git checkout -b feature/amazing-feature`)
3. Commit your changes (`git commit -m 'Add amazing feature'`)
4. Push to the branch (`git push origin feature/amazing-feature`)
5. Open a Pull Request

## 📝 License

This project is licensed under the MIT License - see the [LICENSE](LICENSE) file for details.

## 📞 Support

If you have any questions or issues, please open an issue on GitHub or contact the maintainers.

---

**Built with ❤️ using Spring Boot 3.5.11**