# Interview Simulator API

A comprehensive Spring Boot REST API for an AI-powered Interview Simulator system. This application allows users to register, take interview tests, submit answers, and receive feedback with scoring based on keyword matching and answer quality.

## Features

- **User Authentication**: Registration and login functionality
- **Interview Questions**: Categorized and difficulty-based questions
- **Answer Evaluation**: Automatic scoring based on keywords and answer length
- **Performance Tracking**: User performance metrics and feedback
- **Clean Architecture**: Well-organized controller, service, repository, and entity layers
- **Exception Handling**: Comprehensive error handling with meaningful responses
- **Request Validation**: Input validation for all requests
- **Database**: MySQL with JPA/Hibernate ORM

## Project Structure

```
interview-simulator-api/
├── src/main/java/com/interview/
│   ├── controller/           # REST API endpoints
│   │   ├── UserController.java
│   │   ├── QuestionController.java
│   │   └── AnswerController.java
│   ├── service/              # Business logic
│   │   ├── UserService.java
│   │   ├── QuestionService.java
│   │   └── AnswerService.java
│   ├── repository/           # Data access layer
│   │   ├── UserRepository.java
│   │   ├── QuestionRepository.java
│   │   └── AnswerRepository.java
│   ├── entity/               # JPA entities
│   │   ├── User.java
│   │   ├── Question.java
│   │   └── Answer.java
│   ├── dto/                  # Data transfer objects
│   │   ├── UserRegistrationRequest.java
│   │   ├── UserLoginRequest.java
│   │   ├── UserResponse.java
│   │   ├── QuestionResponse.java
│   │   ├── AnswerSubmissionRequest.java
│   │   ├── AnswerResponse.java
│   │   └── PerformanceMetrics.java
│   ├── exception/            # Exception handling
│   │   ├── ResourceNotFoundException.java
│   │   ├── InvalidCredentialsException.java
│   │   ├── UserAlreadyExistsException.java
│   │   ├── ErrorResponse.java
│   │   └── GlobalExceptionHandler.java
│   └── InterviewSimulatorApplication.java
├── src/main/resources/
│   └── application.yml       # Configuration file
└── pom.xml                   # Maven dependencies
```

## Prerequisites

- Java 17 or higher
- Maven 3.6+
- MySQL 8.0+
- Spring Boot 3.2.0

## Installation and Setup

### 1. Clone/Create the Project

```bash
cd d:\Interview\interview-simulator-api
```

### 2. Create MySQL Database

```sql
CREATE DATABASE interview_simulator;
USE interview_simulator;
```

### 3. Configure Database Connection

Edit `src/main/resources/application.yml` and update the database credentials:

```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/interview_simulator?useSSL=false&serverTimezone=UTC
    username: root
    password: your_password_here
```

### 4. Build the Project

```bash
mvn clean install
```

### 5. Run the Application

```bash
mvn spring-boot:run
```

The API will be available at `http://localhost:8080`

## API Endpoints

### User Authentication Endpoints

#### Register User
- **POST** `/api/v1/users/register`
- **Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123",
  "email": "john@example.com",
  "firstName": "John",
  "lastName": "Doe"
}
```
- **Response:** `201 Created`

#### Login User
- **POST** `/api/v1/users/login`
- **Request Body:**
```json
{
  "username": "john_doe",
  "password": "password123"
}
```
- **Response:** `200 OK`

#### Get User by ID
- **GET** `/api/v1/users/{userId}`
- **Response:** `200 OK`

#### Get User by Username
- **GET** `/api/v1/users/username/{username}`
- **Response:** `200 OK`

#### Get All Users
- **GET** `/api/v1/users`
- **Response:** `200 OK`

#### Update User Profile
- **PUT** `/api/v1/users/{userId}`
- **Request Body:**
```json
{
  "firstName": "Updated",
  "lastName": "Name",
  "password": "newpassword123"
}
```
- **Response:** `200 OK`

#### Deactivate User
- **DELETE** `/api/v1/users/{userId}`
- **Response:** `200 OK`

### Question Endpoints

#### Get All Questions
- **GET** `/api/v1/questions`
- **Response:** List of all questions

#### Get Active Questions
- **GET** `/api/v1/questions/active`
- **Response:** List of active questions

#### Get Question by ID
- **GET** `/api/v1/questions/{questionId}`
- **Response:** Single question details

#### Get Questions by Category
- **GET** `/api/v1/questions/category/{category}`
- **Example:** `/api/v1/questions/category/Java`

#### Get Questions by Difficulty
- **GET** `/api/v1/questions/difficulty/{difficulty}`
- **Example:** `/api/v1/questions/difficulty/Medium`

#### Get Questions by Category and Difficulty
- **GET** `/api/v1/questions/filter?category={category}&difficulty={difficulty}`
- **Example:** `/api/v1/questions/filter?category=Java&difficulty=Medium`

#### Get All Categories
- **GET** `/api/v1/questions/categories/list`
- **Response:** List of all categories

#### Get All Difficulty Levels
- **GET** `/api/v1/questions/difficulties/list`
- **Response:** List of all difficulty levels

### Answer Submission Endpoints

#### Submit Answer
- **POST** `/api/v1/answers/submit`
- **Request Body:**
```json
{
  "userId": 1,
  "questionId": 1,
  "answerText": "Your detailed answer here..."
}
```
- **Response:** `201 Created`
- **Response Body Example:**
```json
{
  "success": true,
  "message": "Answer submitted successfully",
  "answer": {
    "id": 1,
    "userId": 1,
    "questionId": 1,
    "answerText": "Your detailed answer here...",
    "score": 85,
    "feedback": "Good",
    "detailedFeedback": "Good answer! You have covered the main points...",
    "wordCount": 120,
    "keywordMatches": 5,
    "submittedAt": 1680000000000
  }
}
```

#### Get Answers by User
- **GET** `/api/v1/answers/user/{userId}`
- **Response:** List of all answers submitted by user

#### Get Answer by ID
- **GET** `/api/v1/answers/{answerId}`
- **Response:** Single answer details

#### Get Performance Metrics
- **GET** `/api/v1/answers/performance/{userId}`
- **Response:** Performance statistics for user
- **Response Example:**
```json
{
  "success": true,
  "metrics": {
    "userId": 1,
    "totalAnswers": 10,
    "averageScore": 78,
    "excellentCount": 3,
    "goodCount": 5,
    "needsImprovementCount": 2
  }
}
```

## Scoring Algorithm

The scoring system evaluates answers based on:

1. **Keyword Matching (60%)**
   - Matches answer text against expected keywords
   - Each matched keyword contributes to the score

2. **Answer Length (40%)**
   - Excellent: ≥100 words → 40 points
   - Good: 50-99 words → 30 points
   - Fair: 20-49 words → 20 points
   - Minimal: 10-19 words → 10 points
   - Poor: <10 words → 0 points

3. **Feedback Generation**
   - **Excellent** (80-100): Strong understanding demonstrated
   - **Good** (60-79): Main points covered
   - **Needs Improvement** (<60): Requires improvement

## Entity Relationships

### User Entity
```
User
├── id (Primary Key)
├── username (Unique)
├── password (Hashed)
├── email (Unique)
├── firstName
├── lastName
├── active
├── createdAt
└── updatedAt
```

### Question Entity
```
Question
├── id (Primary Key)
├── questionText
├── category
├── difficulty
├── expectedAnswer
├── keywords (comma-separated)
├── maxScore
├── active
└── createdAt
```

### Answer Entity
```
Answer
├── id (Primary Key)
├── user (Foreign Key → User)
├── question (Foreign Key → Question)
├── answerText
├── score
├── feedback
├── detailedFeedback
├── wordCount
├── keywordMatches
├── submittedAt
└── createdAt
```

## Database Initialization (Sample Data)

### Insert Sample Questions

```sql
INSERT INTO questions (question_text, category, difficulty, expected_answer, keywords, max_score, active, created_at) VALUES
('What are the benefits of using Spring Boot?', 'Spring Boot', 'Easy', 'Spring Boot simplifies development with auto-configuration, embedded servers, and starter dependencies.', 'simplifies,auto-configuration,embedded,starter', 100, true, UNIX_TIMESTAMP(NOW()) * 1000),
('Explain Spring Boot Microservices architecture.', 'Spring Boot', 'Medium', 'Microservices break applications into independent services...', 'independent,services,communication,scalability', 100, true, UNIX_TIMESTAMP(NOW()) * 1000);
```

## Exception Handling

All exceptions are caught and returned with appropriate HTTP status codes:

- **400 Bad Request**: Validation errors, invalid input
- **401 Unauthorized**: Invalid credentials
- **404 Not Found**: Resource not found
- **409 Conflict**: Resource already exists (username/email)
- **500 Internal Server Error**: Unexpected server errors

## Validation Rules

- **Username**: Required, must be unique, max 50 characters
- **Password**: Required, min 6 characters
- **Email**: Required, must be unique, valid email format
- **Answer Text**: Required, min 10 words
- **Question ID**: Must exist in database

## Security Considerations

⚠️ **Important**: This implementation uses simplified password hashing for demonstration. For production:

1. Use Spring Security's `BCryptPasswordEncoder`
2. Implement JWT token-based authentication
3. Add role-based access control (RBAC)
4. Use HTTPS for all communications
5. Implement rate limiting
6. Add CORS restrictions

### Example: Production-Grade Password Hashing

```java
@Bean
public PasswordEncoder passwordEncoder() {
    return new BCryptPasswordEncoder();
}
```

## Example Usage with cURL

### Register a User
```bash
curl -X POST http://localhost:8080/api/v1/users/register \
  -H "Content-Type: application/json" \
  -d '{
    "username": "john_doe",
    "password": "password123",
    "email": "john@example.com",
    "firstName": "John",
    "lastName": "Doe"
  }'
```

### Get Questions by Category
```bash
curl -X GET http://localhost:8080/api/v1/questions/category/Java
```

### Submit an Answer
```bash
curl -X POST http://localhost:8080/api/v1/answers/submit \
  -H "Content-Type: application/json" \
  -d '{
    "userId": 1,
    "questionId": 1,
    "answerText": "Spring Boot is a framework that simplifies Java application development..."
  }'
```

### Get Performance Metrics
```bash
curl -X GET http://localhost:8080/api/v1/answers/performance/1
```

## Technologies Used

- **Framework**: Spring Boot 3.2.0
- **Language**: Java 17
- **Database**: MySQL 8.0
- **ORM**: JPA/Hibernate
- **Build Tool**: Maven
- **Lombok**: For reducing boilerplate code
- **Validation**: Jakarta Validation API

## Performance Optimization

1. **Lazy Loading**: Questions are loaded on demand
2. **Database Indexing**: Indexes on frequently queried columns (username, email, category, difficulty)
3. **Query Optimization**: Custom queries for performance metrics
4. **Connection Pooling**: HikariCP for database connection management
5. **Caching**: Can be added with Spring Cache abstraction

## Future Enhancements

1. JWT Token-based authentication
2. WebSocket integration for real-time feedback
3. Machine Learning for advanced answer evaluation
4. Admin panel for question management
5. User statistics dashboard
6. Answer history and progress tracking
7. Interview session management
8. Email notifications
9. Pagination for large result sets
10. API rate limiting

## Testing

Create a test class to test the API endpoints:

```bash
mvn test
```

## Deployment

### Docker Deployment
Create a Dockerfile:
```dockerfile
FROM maven:3.8-openjdk-17 as builder
WORKDIR /build
COPY . .
RUN mvn clean install -DskipTests

FROM openjdk:17-slim
WORKDIR /app
COPY --from=builder /build/target/*.jar app.jar
EXPOSE 8080
ENTRYPOINT ["java","-jar","app.jar"]
```

Build and run:
```bash
docker build -t interview-simulator:latest .
docker run -p 8080:8080 interview-simulator:latest
```

## License

This project is licensed under the MIT License.

## Support

For issues or questions, please create an issue in the repository.

## Contributing

Contributions are welcome! Please follow the existing code style and add tests for new features.
