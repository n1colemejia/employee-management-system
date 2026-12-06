import java.sql.*;

public class ManageEmployeeData {

    // Database connection information
    private static final String url = "jdbc:mysql://localhost:3306/employeeData";
    private static final String user = "root";
    private static final String password = System.getenv("DB_PASSWORD");

    // Check if the employee exists
    public static boolean employeeExists(int empid) throws SQLException {

        String sql = "SELECT empID FROM employees WHERE empID = ?";

        try (Connection myConn = DriverManager.getConnection(url, user, password);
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

        try (Connection myConn = DriverManager.getConnection(url, user, password);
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

        try (Connection myConn = DriverManager.getConnection(url, user, password);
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
}