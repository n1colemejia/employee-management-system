public class AdminMenu extends MainMenu {
    @Override public void printMainMenu() {
        super.printMainMenu();
        System.out.println("| 3. Edit employee data                  |");
    }

    @Override public void handleMenuChoice(String choice){
         switch (choice) {
            case "3":
                // printEditEmployeeDataMenu();
                System.out.println("Edit employee data menu here");
                break;
            default:
                super.handleMenuChoice(choice);;
            }
    }
}