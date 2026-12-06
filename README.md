# Employee Management System
Project for CS 3350: Software Development at GSU. A console system with admin / employee logins and specific user functionality. 

## Requirements
- JDK 17 or newer
- MySQL installed and running

## Driver setup
- JAR is in `/lib` which VS Code picks up automatically
- IDEs other than VS Code: need to add JAR manually
- TODO set class path for Terminal users:

## Sample database setup
This project was developed for use of my local MySQL database, employeeData. The SQL file added is a sample copy for others to run the project themselves:
- Sample data is in sample-database/sampleEmployeeData.sql (TODO: DOB empID fix)
- TODO: Steps to load file:
- Note: The file creates the tables and fills them with sample data

## Credentials
- Change MySQL values in `SearchData.java` and `ReportsData.java`
- Needed:
  - Host and port: `localhost:3306`
  - Database name: `EmployeeData3`
  - Your MySQL username and password

## How to run
- Run `EmployeeManagementSystem.java` where `main()` exists
- Use hardcoded demo logins
- Login as an admin:
  - username = admin
  - password = 123
- Login as a general employee:
  - username = employee
  - password = 456
