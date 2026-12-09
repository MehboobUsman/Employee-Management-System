# Employee Management System

A RESTful Employee Management System built using **Java, Spring Boot, Spring Data JPA, and MySQL**. This application provides CRUD operations to manage employee records.

## Technologies Used

- Java
- Spring Boot
- Spring Data JPA
- Hibernate
- MySQL
- Maven
- REST APIs

## Features

- Add a new employee
- Retrieve all employees
- Retrieve an employee by ID
- Update employee details
- Delete an employee
- Store employee information in MySQL

## Project Structure

```text
src/main/java/com/project/employee_managment/
│
├── controller/
│   └── EmployeeController.java
│
├── model/
│   └── Employee.java
│
├── repository/
│   └── EmployeeRepository.java
│
├── service/
│   ├── EmployeeService.java
│   └── EmployeeServiceImpl.java
│
└── EmployeeManagmentApplication.java
```

## Database Configuration

This project uses MySQL.

1. Create a database:

```sql
CREATE DATABASE employee_management;
```

2. Configure the following environment variables:

| Variable | Description |
|---|---|
| `DB_URL` | MySQL database URL |
| `DB_USERNAME` | MySQL username |
| `DB_PASSWORD` | MySQL password |

Default database URL:

```text
jdbc:mysql://localhost:3306/employee_management
```

Do not commit your actual database credentials to GitHub.

## How to Run the Project

1. Clone the repository:

```bash
git clone https://github.com/MehboobUsman/Employee-Management-System.git
```

2. Navigate to the project directory:

```bash
cd Employee-Management-System
```

3. Set your database environment variables.

4. Start the Spring Boot application:

```bash
./mvnw spring-boot:run
```

On Windows PowerShell:

```powershell
.\mvnw.cmd spring-boot:run
```

The application runs at:

```text
http://localhost:8080
```

## REST API Endpoints

Base URL: `/api/employees`

| Method | Endpoint | Description |
|---|---|---|
| POST | `/api/employees` | Add an employee |
| GET | `/api/employees` | Get all employees |
| GET | `/api/employees/{id}` | Get employee by ID |
| PUT | `/api/employees/{id}` | Update employee |
| DELETE | `/api/employees/{id}` | Delete employee |

## Sample Employee JSON

Use this JSON when creating an employee:

```json
{
  "firstname": "John",
  "lastname": "Doe",
  "email": "john@example.com",
  "phone": "9876543210",
  "department": "IT",
  "designation": "Software Engineer",
  "salary": 45000,
  "joiningDate": "2026-01-15"
}
```

## Testing

The REST API endpoints can be tested using Postman.

## Author

**Shaik Mehboob Usman**

GitHub: [MehboobUsman](https://github.com/MehboobUsman)
