import java.util.Scanner;

public class MainMenu {
    protected static final Scanner scanner = new Scanner(System.in);
    Employee currentUser;

    public MainMenu(Employee currentUser){
        this.currentUser = currentUser;
    }

    public void printMainMenu() {
        System.out.println("******************************************");
        System.out.println("+----------------------------------------+");
        System.out.println("|                Main Menu               |");
        System.out.println("+----------------------------------------+");
        System.out.println("| 1. Search                              |");
        System.out.println("| 2. Print reports                       |");
    
    }

    public void printMainMenuFooter() {
        System.out.println("+----------------------------------------+");
        System.out.println("| Q to quit                              |");
        System.out.println("+----------------------------------------+");
        System.out.print("Enter your choice: ");
    }

    public void printGeneralMenuFooter() {
        System.out.println("| 0. Back to main menu                   |");
        System.out.println("+----------------------------------------+");
        System.out.print("Enter your choice: ");
    }

    public void runMainMenu() {
        while (true) {
            printMainMenu();
            printMainMenuFooter();

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("Q")){
                System.out.println("Logged out.");
                break;
            } else {
                handleMainMenuChoice(choice);
            }
        }
    }

    public void handleMainMenuChoice(String choice) {
        switch (choice) {
            case "1":
                SearchMenu searchMenu = createSearchMenu();
                searchMenu.runSearchMenu();
                break;
            case "2":
                if (currentUser.isFullTime()) {
                    ReportsMenu reportsMenu = createReportsMenu();
                    reportsMenu.runReportsMenu();
                } else {
                    System.out.println("Access denied. Must be a full-time employee.");
                }
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public SearchMenu createSearchMenu() {
        return new SearchMenu(this);
    }

    public ReportsMenu createReportsMenu() {
        return new ReportsMenu(this);
    }
}