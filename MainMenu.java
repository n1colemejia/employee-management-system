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
        System.out.println("| Q to Quit                              |");
        System.out.println("+----------------------------------------+");
        System.out.print("Enter your choice: ");
    }

    public void runMainMenu() {
        boolean running = true;
        while (running) {
            printMainMenu();
            printMainMenuFooter();

            String choice = scanner.nextLine().trim();

            if (choice.equalsIgnoreCase("Q")){
                System.out.println("Logged out.");
                break;
            } else {
                handleMenuChoice(choice);
            }

        }
    }

    public void handleMenuChoice(String choice) {
        switch (choice) {
            case "1":
                // printSearchMenu();
                System.out.println("Search menu here");
                break;
            case "2":
                // printReportsMenu();
                System.out.println("Report menu here");
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
            }
        }

    
}
