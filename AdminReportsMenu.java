import java.util.Scanner;

public class AdminReportsMenu extends ReportsMenu {
        private static final Scanner scanner = new Scanner(System.in);

    public AdminReportsMenu(MainMenu mainMenu) {
        super(mainMenu);
    }

    @Override public void printReportsMenu() {
        super.printReportsMenu();
        System.out.println("| 3. Total month pay by job title        |");
        System.out.println("| 4. Total month pay by division         |");
        System.out.println("| 5. All employees by job title          |");
    }

    @Override public void handleReportsMenuChoice(String choice) {
        switch (choice) {
            case "3":
            {
                System.out.print("Enter year (YYYY): ");
                int year = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter month (MM): ");
                int month = Integer.parseInt(scanner.nextLine().trim());
                ReportsData.printTotalPayByJobTitle(year, month);
                break;
            }
            case "4":
            {
                System.out.print("Enter year (YYYY): ");
                int year = Integer.parseInt(scanner.nextLine().trim());
                System.out.print("Enter month (MM): ");
                int month = Integer.parseInt(scanner.nextLine().trim());
                ReportsData.printTotalPayByDivision(year, month);
                break;
            }
            case "5":
                ReportsData.printEmployeesByJobTitle();
                break;
            default:
                super.handleReportsMenuChoice(choice);

        }
    }
}
