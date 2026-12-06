public class AdminMenu extends MainMenu {
    public AdminMenu(Employee currentUser) {
        super(currentUser);
    }

    @Override public void printMainMenu() {
        super.printMainMenu();
        System.out.println("| 3. Edit employee data                  |");
    }

    @Override public void handleMainMenuChoice(String choice){
         switch (choice) {
            case "3":
                // printEditEmployeeDataMenu();
                System.out.println("Edit employee data menu here");
                break;
            default:
                super.handleMainMenuChoice(choice);;
            }
    }

    @Override public AdminSearchMenu createSearchMenu() {
        return new AdminSearchMenu(this);
    }

    // next:
    // override printSearchMenu();
    // overide printReportsMenu();
    // printEditEmployeeDataMenu();
    
}