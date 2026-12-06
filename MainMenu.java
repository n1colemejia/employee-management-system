import java.util.Scanner;

public class MainMenu {
    private static final Scanner scanner = new Scanner(System.in);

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
                // runReportsMenu();
                System.out.println("Report menu here");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }

    public SearchMenu createSearchMenu() {
        return new SearchMenu(this);
    }

    // public void printReportsMenu() {}

    // public void runReportsMenu() {
    //     printReportsMenu();
    //     printGeneralMenuFooter();
    // }
}
