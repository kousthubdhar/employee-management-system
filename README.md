# Employee Management System

A Java Swing desktop application for managing employee records.

## Features
- Admin login
- Add, view, search, update and delete employees
- Department, designation, salary and joining-date fields
- SQLite database (no separate database server required)
- Input validation and prepared SQL statements

## Requirements
- JDK 17 or newer
- Maven 3.8+

## Run
```bash
mvn clean package
mvn exec:java
```

Default demo login:
- Username: `admin`
- Password: `admin123`

Change the default password before using this beyond a local demo.

## Project structure
- `src/main/java/com/ems/Main.java` - application entry point
- `src/main/java/com/ems/db/Database.java` - SQLite setup
- `src/main/java/com/ems/model/Employee.java` - employee model
- `src/main/java/com/ems/dao/EmployeeDao.java` - database operations
- `src/main/java/com/ems/ui/` - Swing screens
