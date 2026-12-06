public class ReportsMenu {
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
            mainMenu.printGeneralMenuFooter();

            String choice = MainMenu.scanner.nextLine().trim();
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
                String startDate = MainMenu.scanner.nextLine().trim();
                System.out.print("End date (YYYY-MM-DD): ");
                String endDate = MainMenu.scanner.nextLine().trim();
                ReportsData.printNewHires(startDate, endDate);
                break;
            default:
                System.out.println("Invalid choice. Please try again.");
        }
    }
}
