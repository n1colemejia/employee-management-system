public class AdminMenu extends MainMenu {

    public AdminMenu(Employee currentUser) {
        super(currentUser);
    }

    @Override public void printMainMenu() {
        super.printMainMenu();
        System.out.println("| 3. Edit employee data                  |");
    }

    @Override public void handleMainMenuChoice(String choice) {
        switch (choice) {
            case "3":
                runEditEmployeeDataMenu();
                break;
            default:
                super.handleMainMenuChoice(choice);
        }
    }

    @Override public AdminSearchMenu createSearchMenu() {
        return new AdminSearchMenu(this);
    }

    @Override public AdminReportsMenu createReportsMenu() {
        return new AdminReportsMenu(this);
    }

    // Display employee management options
    public void runEditEmployeeDataMenu() {
        while (true) {
            System.out.println("+----------------------------------------+");
            System.out.println("|          Employee Management           |");
            System.out.println("+----------------------------------------+");
            System.out.println("| 1. Create employee                     |");
            System.out.println("| 2. Edit employee                       |");
            System.out.println("| 3. Print employee                      |");
            System.out.println("| 4. Delete employee                     |");
            System.out.println("| 5. Update salaries                     | ");

            printGeneralMenuFooter();

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1":
                    createEmployee();
                    break;
                case "2":
                    editEmployee();
                    break;
                case "3":
                    printEmployee();
                    break;
                case "4":
                    deleteEmployee();
                    break;
                case "5":
                    updateEmployeeSalaries();
                    break;
                case "0":
                    return;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
    }

    // Add a new employee
    public void createEmployee() {
        try {
            System.out.print("Enter first name: ");
            String firstName = scanner.nextLine().trim();

            System.out.print("Enter last name: ");
            String lastName = scanner.nextLine().trim();

            System.out.print("Enter email: ");
            String email = scanner.nextLine().trim();

            System.out.print("Enter hire date (YYYY-MM-DD): ");
            String hireDate = scanner.nextLine().trim();

            System.out.print("Enter salary: ");
            double salary = Double.parseDouble(scanner.nextLine().trim());

            System.out.print("Enter SSN: ");
            String ssn = scanner.nextLine().trim();

            // Check employee information
            if (firstName.isEmpty() || lastName.isEmpty()
                    || !email.contains("@")
                    || !Double.isFinite(salary) || salary < 0) {
                System.out.println("Invalid employee information.");
                return;
            }

            if (ssn.isEmpty()) {
                ssn = null;
            }

            int empid = ManageEmployeeData.createEmployee(
                    firstName, lastName, email, hireDate, salary, ssn);

            if (empid != -1) {
                System.out.println("Employee created successfully.");
                System.out.println("Employee ID: " + empid);
            } else {
                System.out.println("Employee ID could not be retrieved.");
            }

        } catch (IllegalArgumentException e) {
            System.out.println("Invalid salary or date format.");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Edit an existing employee
    public void editEmployee() {
        try {
            System.out.print("Enter employee ID: ");
            int empid = Integer.parseInt(scanner.nextLine().trim());

            // Show current employee information
            if (!ManageEmployeeData.printEmployee(empid)) {
                System.out.println("Employee not found.");
                return;
            }

            while (true) {
                System.out.println("+----------------------------------------+");
                System.out.println("|          Edit Employee Data            |");
                System.out.println("+----------------------------------------+");
                System.out.println("| 1. First name                          |");
                System.out.println("| 2. Last name                           |");
                System.out.println("| 3. Email                               |");
                System.out.println("| 4. Hire date                           |");
                System.out.println("| 5. Salary                              |");
                System.out.println("| 6. SSN                                 |");

                printGeneralMenuFooter();

                String field = scanner.nextLine().trim();

                if (field.equals("0")) {
                    return;
                }

                if (!field.matches("[1-6]")) {
                    System.out.println("Invalid choice.");
                    continue;
                }

                if (field.equals("4")) {
                    System.out.print("Enter new hire date (YYYY-MM-DD): ");
                } else {
                    System.out.print("Enter new value: ");
                }

                String newValue = scanner.nextLine().trim();

                // Check the new information
                if (newValue.isEmpty()) {
                    System.out.println("Value cannot be empty.");
                    continue;
                }

                if (field.equals("3") && !newValue.contains("@")) {
                    System.out.println("Invalid email address.");
                    continue;
                }

                if (field.equals("5")) {
                    try {
                        java.math.BigDecimal salary =
                                new java.math.BigDecimal(newValue);

                        if (salary.signum() < 0
                                || salary.compareTo(
                                new java.math.BigDecimal("99999999.99")) > 0
                                || salary.stripTrailingZeros().scale() > 2) {
                            System.out.println("Invalid salary amount.");
                            continue;
                        }
                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary amount.");
                        continue;
                    }
                }

                if (field.equals("4")) {
                    try {
                        java.time.LocalDate.parse(newValue);
                    } catch (java.time.format.DateTimeParseException e) {
                        System.out.println("Invalid date format.");
                        continue;
                    }
                }

                if (field.equals("6")
                        && !newValue.matches("\\d{3}-\\d{2}-\\d{4}")) {
                    System.out.println("Invalid SSN format. Use XXX-XX-XXXX.");
                    continue;
                }

                // Confirm before saving changes
                System.out.print("Save these changes? (Y/N): ");
                String confirm = scanner.nextLine().trim();

                if (!confirm.equalsIgnoreCase("Y")) {
                    System.out.println("Changes canceled.");
                    continue;
                }

                if (ManageEmployeeData.editEmployee(empid, field, newValue)) {
                    System.out.println("Employee updated successfully.");
                    ManageEmployeeData.printEmployee(empid);
                } else {
                    System.out.println("No employee record was updated.");
                }
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid employee ID.");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Print individual employee information
    public void printEmployee() {
        try {
            System.out.print("Enter employee ID: ");
            int empid = Integer.parseInt(scanner.nextLine().trim());

            if (!ManageEmployeeData.printEmployee(empid)) {
                System.out.println("Employee not found.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid employee ID.");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }

    // Ask the admin which employee to delete
    public void deleteEmployee() {
        try {
            System.out.print("Enter employee ID: ");
            int empid = Integer.parseInt(scanner.nextLine().trim());

            // Check if the employee exists
            if (!ManageEmployeeData.employeeExists(empid)) {
                System.out.println("Employee not found.");
                return;
            }

            // Confirm before deleting
            System.out.print("Are you sure you want to delete this employee? (Y/N): ");
            String confirm = scanner.nextLine().trim();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Deletion canceled.");
                return;
            }

            if (ManageEmployeeData.deleteEmployee(empid)) {
                System.out.println("Employee deleted successfully.");
            } else {
                System.out.println("Unable to delete employee.");
            }

        } catch (NumberFormatException e) {
            System.out.println("Please enter a valid employee ID.");
        } catch (Exception e) {
            System.out.println("ERROR: " + e.getMessage());
        }
    }
    // Update salaries for employees below a specified amount
    public void updateEmployeeSalaries() {
        try {
            System.out.println("\n--- Update Employee Salaries ---");


            System.out.print("Enter raise percentage: ");
            java.math.BigDecimal percentage =
                    new java.math.BigDecimal(scanner.nextLine().trim());

            System.out.print("Enter salary threshold: ");
            java.math.BigDecimal salaryLimit =
                    new java.math.BigDecimal(scanner.nextLine().trim());

            if (percentage.signum() <= 0 || salaryLimit.signum() < 0) {
                System.out.println("Invalid percentage or salary amount.");
                return;
            }

            System.out.printf(
                    "Give employees earning less than $%.2f a %.2f%% raise? (Y/N): ",
                    salaryLimit, percentage
            );

            String confirm = scanner.nextLine().trim();

            if (!confirm.equalsIgnoreCase("Y")) {
                System.out.println("Salary updates canceled.");
                return;
            }

            int updated = ManageEmployeeData.updateSalariesBelowAmount(
                    percentage, salaryLimit
            );

            System.out.println("\nSalary update completed.");
            System.out.println("Employees updated: " + updated);

        } catch (NumberFormatException e) {
        System.out.println("Please enter valid numerical values.");
        } catch (Exception e) {
        System.out.println("ERROR: " + e.getMessage());
        }
    }
}