import java.util.Scanner;

public class EmployeeManagementSystem {
    // private & static only work on class members; every method shares one Scanner
    private static final Scanner scanner = new Scanner(System.in);
    static final String ADMIN_USERNAME = "admin";
    static final String EMPLOYEE_USERNAME = "employee";
    static final String ADMIN_PASSWORD = "123";
    static final String EMPLOYEE_PASSWORD = "456";

    public static void main(String[] args) {
        // Run all functions in here
        User currentUser = loginUser();
    }

    // Functions 
    private static void printLoginPrompt() {
        System.out.println("+----------------------------------------+");
        System.out.println("|        WELCOME TO YOUR EMPLOYEE        |");
        System.out.println("|           MANAGEMENT SYSTEM            |");
        System.out.println("+----------------------------------------+");
        System.out.println("|                 Login                  |");
        System.out.println("+----------------------------------------+");
    }

    private static User loginUser() {
        printLoginPrompt();

        while (true){
            System.out.print("Enter username: ");
            String username = scanner.nextLine().trim();

            if (username.equals(ADMIN_USERNAME) || username.equals(EMPLOYEE_USERNAME)) {

                while (true) {
                    System.out.print("Enter password: ");
                    String password = scanner.nextLine();

                    if (username.equals(ADMIN_USERNAME) && password.equals(ADMIN_PASSWORD)){
                        // update to admin subclass
                        return new User();

                    } else if (username.equals(EMPLOYEE_USERNAME) && password.equals(EMPLOYEE_PASSWORD)){
                        // update to employee subclass
                        return new User();

                    } else {
                        System.out.println("Invalid password. Try again.");
                    }
                }

            } else {
                System.out.println("Invalid username. Try again.");
            }
        }
    }
}
