public class SearchMenu {
    MainMenu mainMenu;

    public SearchMenu(MainMenu mainMenu) {
        this.mainMenu = mainMenu;
    }

    public void printSearchMenu() {
        System.out.println("");
        System.out.println("+----------------------------------------+");
        System.out.println("|                 Search                 |");
        System.out.println("+----------------------------------------+");
        System.out.println("| 1. Search by name                      |");
        System.out.println("| 2. Search by DOB                       |");
        System.out.println("| 3. Search by employee id               |");
    }

    public void runSearchMenu() {
        while (true) {
            printSearchMenu();
            mainMenu.printGeneralMenuFooter();

            String choice = MainMenu.scanner.nextLine().trim();
            if (choice.equals("0")) break;
            handleSearchMenuChoice(choice);
        }
    }

    public void handleSearchMenuChoice(String choice) {
        boolean searchAgain;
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
                    searchAgain = askSearchAgain();
                    if (!searchAgain) break;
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
                    searchAgain = askSearchAgain();
                    if (!searchAgain) break;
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
                    searchAgain = askSearchAgain();
                    if (!searchAgain) break;
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public boolean askSearchAgain() {
        while (true) {
            System.out.print("\nSearch again? (Y/N) ");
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
