import java.util.Scanner;

public class ReportsMenu {
    private static final Scanner scanner = new Scanner(System.in);
    MainMenu mainMenu;

    public ReportsMenu(MainMenu mainMenu) {
        this.mainMenu = mainMenu;
    }

    public void printReportsMenu() {
        System.out.println("");
        System.out.println("+----------------------------------------+");
        System.out.println("|                Reports                 |");
        System.out.println("+----------------------------------------+");
        System.out.println("| 1. Pay statement history               |");
        System.out.println("| 2. New hires in date range             |");
        
    }

    public void runReportsMenu() {
         while (true) {
            printReportsMenu();
            System.out.println("| 0. Back to main menu                   |");
            mainMenu.printGeneralMenuFooter();

            String choice = scanner.nextLine().trim();
            if (choice.equals("0")) break;
            handleReportsMenuChoice(choice);
        }
    }

    public void handleReportsMenuChoice(String choice) {
        switch(choice) {
            case "1":
                int empid = mainMenu.currentUser.getEmpId();
                ReportsData.printPayHistory(empid);
                break;
            case "2":
                System.out.print("Start date (YYYY-MM-DD): ");
                String startDate = scanner.nextLine().trim();
                System.out.print("End date (YYYY-DD-MM): ");
                String endDate = scanner.nextLine().trim();
                ReportsData.printNewHires(startDate, endDate);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}
