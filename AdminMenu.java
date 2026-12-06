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
            System.out.println("| B. Back to main menu                   |");

            printGeneralMenuFooter();

            String choice = scanner.nextLine().trim();

            switch (choice.toUpperCase()) {
                case "1":
                    createEmployee();
                    break;
                case "2":
                    System.out.println("Edit employee");
                    break;
                case "3":
                    System.out.println("Print employee");
                    break;
                case "4":
                    deleteEmployee();
                    break;
                case "B":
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
}