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
- Load sample-database/sampleEmployeeData.sql in DBeaver
- Run script on a connection
- Add your personal database credentials (see next section)

## Credentials
- The database connection reads three variables: 
  - DATABASE_URL
  - DATABASE_USERNAME
  - DATABASE_PASSWORD
- Copy the .env.example contents and save your own password

## How to run
- Run `EmployeeManagementSystem.java` where `main()` exists
- Use hardcoded demo logins
- Login as an admin:
  - username = admin
  - password = 123
- Login as a general employee:
  - username = employee
  - password = 456