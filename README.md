# Employee Management System

## 📌 Overview
A console-based Employee Management System developed using Java, JDBC, and MySQL. The project allows users to manage employee records efficiently through CRUD operations and provides additional salary analytics features.

## 🚀 Features

- ➕ Add Employee
- 📋 View All Employees
- 🔍 Search Employee by ID
- ✏️ Update Employee Salary
- 🗑️ Delete Employee
- 👥 Count Total Employees
- 💰 Display Highest Salary Employee
- 📊 Sort Employees by Salary
- 📑 Menu-Driven Interface

## 🛠️ Technologies Used
- Java
- JDBC
- MySQL
- Object-Oriented Programming (OOP)

## 📂 Project Structure
```
EmployeeManagementSystem
│
├── DBConnection.java
├── Employee.java
├── EmployeeDAO.java
├── Main.java
└── README.md
```

## 🗄️ Database
### Database Name
```
employee_db
```
### Table Name
```
employees
```

### Table Structure
| Column Name | Data Type |
|-------------|-----------|
| emp_id | INT (Primary Key) |
| emp_name | VARCHAR(50) |
| department | VARCHAR(50) |
| salary | DOUBLE |

## ⚙️ Functionalities

### Create
Add new employee records to the database.
### Read
Display all employee records.
### Search
Find employees using Employee ID.
### Update
Modify employee salary information.
### Delete
Remove employee records from the database.
### Analytics
- Count total employees.
- Find highest salary employee.
- Sort employees based on salary.

## 📷 Sample Menu
```
===== Employee Management System =====
1. Add Employee
2. View Employees
3. Search Employee
4. Update Salary
5. Delete Employee
6. Exit
7. Total Employees
8. Highest Salary Employee
9. Sort Employees By Salary
```

## 🎯 Learning Outcomes

- JDBC Connectivity
- MySQL Database Operations
- CRUD Operations
- Java OOP Concepts
- PreparedStatement and ResultSet
- Menu-Driven Applications

## 👨‍💻 Author
**Afrin Anjum**
B.Tech Student

## ⭐ Future Enhancements

- GUI using Java Swing
- Web Version using HTML, CSS, JavaScript, Servlets, and MySQL
- Employee Attendance Module
- Department Management
- Salary Report Generation

### 📸 Screenshots

Main Menu
[Main menu](screenshots/main_menu.png)

Add Employee
[Add Employee](screenshots/Add_Employee.png)

View Employees
[view Employees](screenshots/view_employees.png)

Search Employee
[Search Employee](screenshots/search_employee.png)

Update Salary
[Update Salary](screenshots/update_employee.png)

Delete Employee
[Delete Employee](screenshots/delete_employee.png)

Total Employees
[Total Employees](screenshots/total_employees.png)

Highest Salary Employee
[Highest Salary Employee](screenshots/highest_salary_employee.png)

Sort Employees By Salary
[Sort Employees By Salary](screenshots/SortEmployeesBySalary.png)