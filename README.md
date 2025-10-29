# Expense Tracker Application

A simple web-based expense tracking application built with Spring Boot and Thymeleaf.

## Features

- User Registration and Login
- Add, View, and Delete Expenses
- Expense Categories (Food, Transportation, Entertainment, etc.)
- Total Expense Calculation
- Responsive Web Interface

## Technologies Used

- **Backend**: Spring Boot, Spring Data JPA, Spring Security
- **Frontend**: Thymeleaf, Bootstrap 5
- **Database**: MySQL
- **Build Tool**: Maven

## Setup Instructions

### Prerequisites
- Java 21 or higher
- MySQL Server
- Maven

### Database Setup
1. Install and start MySQL server
2. Create a database named `expense_tracker_db`:
   ```sql
   CREATE DATABASE expense_tracker_db;
   ```

### Application Setup
1. Clone or download the project
2. Update database credentials in `src/main/resources/application.properties`:
   ```properties
   spring.datasource.username=your_mysql_username
   spring.datasource.password=your_mysql_password
   ```
3. Run the application:
   ```bash
   mvn spring-boot:run
   ```
4. Open your browser and go to: `http://localhost:8080`

## Usage

1. **Register**: Create a new account with username, email, and password
2. **Login**: Use your credentials to access the dashboard
3. **Add Expenses**: Fill in the expense form with description, amount, category, and date
4. **View Expenses**: See all your expenses in a table format with total amount
5. **Delete Expenses**: Remove expenses you no longer need

## Project Structure

```
src/main/java/com/example/demo/
├── entity/          # JPA Entities (User, Expense)
├── repository/      # Data Access Layer
├── service/         # Business Logic Layer
├── controller/      # Web Controllers
├── config/          # Security Configuration
└── DemoApplication.java

src/main/resources/
├── templates/       # Thymeleaf HTML Templates
└── application.properties
```

## Default Categories

- Food
- Transportation
- Entertainment
- Shopping
- Bills
- Other

You can easily modify categories in the dashboard template.