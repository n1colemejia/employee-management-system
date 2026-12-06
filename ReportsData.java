import java.sql.*;

public class ReportsData {
    private static final String url = "jdbc:mysql://localhost:3306/EmployeeData3";
    private static final String user = "root";
    private static final String password = "";

    public static void printPayHistory(int empid) {
        String sqlCommand = "SELECT pay_date, earnings "+
                            "FROM payroll "+
                            "WHERE empID = ? "+
                            "ORDER BY pay_date DESC";
        
        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            statement.setInt(1, empid);
            ResultSet resultSet = statement.executeQuery();
            
            boolean found = false;
            while (resultSet.next()) {
                if (!found) {
                    System.out.printf("\n%-12s %-12s%n", "DATE", "EARNINGS");
                    System.out.println("-".repeat(25));
                }

                found = true;

                String payDate = resultSet.getString("pay_date");
                double earnings = resultSet.getDouble("earnings"); 

                System.out.printf("%-12s %,12.2f%n", payDate, earnings);
            }

            if (!found) {
                System.out.println("No results found.");
            }

        } catch (Exception e) {
                System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }

    public static void printNewHires(String startDate, String endDate) {
        String sqlCommand = "SELECT empID, Fname, Lname, email, HireDate "+
                            "FROM employees "+
                            "WHERE HireDate "+
                            "BETWEEN ? AND ? "+
                            "ORDER BY HireDate ";

        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            statement.setString(1, startDate);
            statement.setString(2, endDate);
            ResultSet resultSet = statement.executeQuery();

            boolean found = false;
            while (resultSet.next()) {
                if (!found) {
                    System.out.printf("\n%-6s %-30s %-30s %-12s%n", "ID", "NAME", "EMAIL", "HIRE DATE");
                    System.out.println("-".repeat(81));
                }

                found = true;

                int empid = resultSet.getInt("empID");
                String firstName = resultSet.getString("Fname");
                String lastName = resultSet.getString("Lname");
                String email = resultSet.getString("email");
                String hireDate = resultSet.getString("HireDate");

                String fullName = firstName + " " + lastName;

                System.out.printf("%-6d %-30s %-30s %-12s%n", empid, fullName, email, hireDate);
            }

            if (!found) {
                System.out.println("No results found.");
            }

        } catch (Exception e) {
                System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }
}
