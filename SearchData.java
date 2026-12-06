import java.sql.*;

public class SearchData {
    public static void getData(String sqlCommand, String searchValue) {
        System.out.printf("\n<<< Searching for %s >>>\n\n", searchValue);

        try (Connection myConn = Database.getConnection()) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            statement.setString(1, searchValue);
            ResultSet resultSet = statement.executeQuery();

            boolean found = false;
            while (resultSet.next()) {
                if (!found) {
                    System.out.printf("%-20s %-6s %-20s %-20s%n", "NAME", "ID", "EMAIL", "HIRE DATE");
                    System.out.println("-".repeat(69));
                }
                
                found = true;
                
                int empid = resultSet.getInt("empID");
                String firstName = resultSet.getString("Fname");
                String lastName = resultSet.getString("Lname");
                String email = resultSet.getString("email");
                String hireDate = resultSet.getString("HireDate");
                
                String fullName = firstName + " " + lastName;
                
                System.out.printf("%-20s %-6d %-20s %-20s%n", fullName, empid, email, hireDate);
            }

            if (!found) {
                System.out.println("\nNo results found.");
            }           

        } catch (Exception e) {
            System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }
}
