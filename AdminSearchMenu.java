public class AdminSearchMenu extends SearchMenu {
    public AdminSearchMenu(MainMenu mainMenu) {
        super(mainMenu);
    }

    @Override public void printSearchMenu() {
        super.printSearchMenu();
        System.out.println("| 4. Edit employee data                  |");
    }

    @Override public void handleSearchMenuChoice(String choice) {
        switch (choice) {
            case "4":
                runEditEmployeeMenu();
                break;
            default:
                super.handleSearchMenuChoice(choice);
        }
    }

    public void printEditEmployeeMenu() {
        System.out.println("");
        System.out.println("+----------------------------------------+");
        System.out.println("|       Search for employee to edit      |");
        System.out.println("+----------------------------------------+");
        System.out.println("| 1. Search by name                      |");
        System.out.println("| 2. Search by DOB                       |");
        System.out.println("| 3. Search by employee id               |");
        System.out.println("+----------------------------------------+");
        System.out.print("Enter your choice: ");
    }

    public void runEditEmployeeMenu() {
        printEditEmployeeMenu();

        String choice = MainMenu.scanner.nextLine().trim();
        handleSearchForEmployeeMenuChoice(choice);
    }

    public void handleSearchForEmployeeMenuChoice(String choice) {
        boolean editAgain;
        switch (choice) {
            case "1":
                while (true) {
                    System.out.print("Enter first and last name: ");
                    String name = MainMenu.scanner.nextLine().trim();
                    String sqlCommand = 
                                    "SELECT empID, Fname, Lname, email, HireDate "+
                                    "FROM employees "+
                                    "WHERE CONCAT(Fname, ' ', Lname) = ?"; 
                    SearchData.getData(sqlCommand, name);
                    ((AdminMenu) mainMenu).editEmployee();
                    editAgain = askEditAgain();
                    if (!editAgain) break;
                }
                break;
            case "2":
                while (true) {
                    System.out.print("Enter DOB (MM/DD/YY): ");
                    String dob = MainMenu.scanner.nextLine().trim();
                    String sqlCommand = 
                                    "SELECT employees.empID, Fname, Lname, email, HireDate "+
                                    "FROM employees "+
                                    "JOIN demographics ON employees.empID = demographics.empID "+
                                    "WHERE demographics.DOB = ?";
                    SearchData.getData(sqlCommand, dob);
                    ((AdminMenu) mainMenu).editEmployee();
                    editAgain = askEditAgain();
                    if (!editAgain) break;
                }
                break;
            case "3":
                while (true) {
                    System.out.print("Enter employee id: ");
                    String empid = MainMenu.scanner.nextLine().trim();
                    String sqlCommand = 
                                    "SELECT empID, Fname, Lname, email, HireDate "+
                                    "FROM employees "+
                                    "WHERE empID = ?"; 
                    SearchData.getData(sqlCommand, empid);
                    ((AdminMenu) mainMenu).editEmployee();
                    editAgain = askEditAgain();
                    if (!editAgain) break;
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public boolean askEditAgain() {
        while (true) {
            System.out.print("\nEdit another employee? (Y/N) ");
            String answer = MainMenu.scanner.nextLine().trim();
            System.out.println();

            if (answer.equalsIgnoreCase("Y")) {
                return true;
            } else if (answer.equalsIgnoreCase("N")) {
                return false;
            } 

            System.out.println("Invalid answer. Please try again.");
        }
    }

}
