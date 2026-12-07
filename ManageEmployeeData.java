import java.sql.*;

public class ManageEmployeeData {
    // Check if the employee exists
    public static boolean employeeExists(int empid) throws SQLException {

        String sql = "SELECT empID FROM employees WHERE empID = ?";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(sql)) {

            statement.setInt(1, empid);

            try (ResultSet resultSet = statement.executeQuery()) {
                return resultSet.next();
            }
        }
    }

    // Delete employee using their ID
    public static boolean deleteEmployee(int empid) throws SQLException {

        String sql = "DELETE FROM employees WHERE empID = ?";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(sql)) {

            statement.setInt(1, empid);

            return statement.executeUpdate() > 0;
        }
    }

    // Add a new employee to the database
    public static int createEmployee(String firstName, String lastName,
            String email, String hireDate, double salary, String ssn)
            throws SQLException {

        String sql = "INSERT INTO employees (Fname, Lname, email, HireDate, Salary, SSN) "
                   + "VALUES (?, ?, ?, ?, ?, ?)";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(
                     sql, Statement.RETURN_GENERATED_KEYS)) {

            statement.setString(1, firstName);
            statement.setString(2, lastName);
            statement.setString(3, email);
            statement.setDate(4, Date.valueOf(hireDate));
            statement.setDouble(5, salary);
            statement.setString(6, ssn);

            statement.executeUpdate();

            // Get the automatically generated employee ID
            try (ResultSet resultSet = statement.getGeneratedKeys()) {
                if (resultSet.next()) {
                    return resultSet.getInt(1);
                }
            }

            return -1;
        }
    }

    // Display current employee information
    public static boolean printEmployee(int empid) throws SQLException {

        String sql = "SELECT * FROM employees WHERE empID = ?";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(sql)) {

            statement.setInt(1, empid);

            try (ResultSet resultSet = statement.executeQuery()) {

                if (!resultSet.next()) {
                    return false;
                }

                System.out.println("------------------------------------------");
                System.out.println("           EMPLOYEE INFORMATION");
                System.out.println("------------------------------------------");
                System.out.println("Employee ID: " + resultSet.getInt("empID"));
                System.out.println("First name: " + resultSet.getString("Fname"));
                System.out.println("Last name: " + resultSet.getString("Lname"));
                System.out.println("Email: " + resultSet.getString("email"));
                System.out.println("Hire date: " + resultSet.getDate("HireDate"));
                System.out.printf("Salary: $%.2f%n", resultSet.getBigDecimal("Salary"));

                String ssn = resultSet.getString("SSN");

                if (ssn != null && ssn.length() >= 4) {
                    System.out.println("SSN: ***-**-" + ssn.substring(ssn.length() - 4));
                } else {
                    System.out.println("SSN: Not available");
                }

                System.out.println("------------------------------------------");

                return true;
            }
        }
    }

    // Update selected employee information
    public static boolean editEmployee(int empid, String field,
            String newValue) throws SQLException {

        String column;

        // Check which field is being changed
        switch (field) {
            case "1":
                column = "Fname";
                break;
            case "2":
                column = "Lname";
                break;
            case "3":
                column = "email";
                break;
            case "4":
                column = "HireDate";
                break;
            case "5":
                column = "Salary";
                break;
            case "6":
                column = "SSN";
                break;
            default:
                return false;
        }

        String sql = "UPDATE employees SET " + column + " = ? WHERE empID = ?";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(sql)) {

            if (column.equals("Salary")) {
                statement.setBigDecimal(1, new java.math.BigDecimal(newValue));
            } else if (column.equals("HireDate")) {
                statement.setDate(1, Date.valueOf(newValue));
            } else {
                statement.setString(1, newValue);
            }

            statement.setInt(2, empid);

            return statement.executeUpdate() > 0;
        }
    }
    
    public static int updateSalariesBelowAmount(
            java.math.BigDecimal percentage,
            java.math.BigDecimal salaryLimit) throws SQLException {

        String sql = "Update employees " +
                     "SET Salary = ROUND(Salary * (1 + ?), 2) " +
                     "WHERE Salary < ?";

        try (Connection myConn = Database.getConnection();
             PreparedStatement statement = myConn.prepareStatement(sql)) {

            java.math.BigDecimal multiplier = percentage.movePointLeft(2);

            statement.setBigDecimal(1, multiplier);
            statement.setBigDecimal(2, salaryLimit);

            return statement.executeUpdate();
        }
    }
}
    

