import java.util.Scanner;

public class SearchMenu {
    private static final Scanner scanner = new Scanner(System.in);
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
        System.out.println("| 4. Back to main menu                   |");
    }

    public void runSearchMenu() {
        while (true) {
            printSearchMenu();
            mainMenu.printGeneralMenuFooter();

            String choice = scanner.nextLine().trim();
            if (choice.equals("4")) break;
            handleSearchMenuChoice(choice);
        }
    }

    // potential refactor: ask for input then,
    // call one function for searchBy...() that runs the loop & askSearchAgain()
    public void handleSearchMenuChoice(String choice) {
        boolean searchAgain;
        switch (choice) {
            case "1":
                while (true) {
                    System.out.print("Enter first and last name: ");
                    String name = scanner.nextLine().trim();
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
                    String dob = scanner.nextLine().trim();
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
                    String empid = scanner.nextLine().trim();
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
            String answer = scanner.nextLine().trim();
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
