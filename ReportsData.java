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

                System.out.printf("%-12s $%-12.2f%n", payDate, earnings);
            }

            if (!found) {
                System.out.println("\nNo results found.");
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
                System.out.println("\nNo results found.");
            }

        } catch (Exception e) {
                System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }

    public static void printTotalPayByJobTitle(int year, int month) {
        String sqlCommand = "SELECT job_titles.job_title, SUM(payroll.earnings) AS total_pay "+
                            "FROM payroll "+
                            "JOIN employee_job_titles ON payroll.empID = employee_job_titles.empID "+
                            "JOIN job_titles ON employee_job_titles.job_title_id = job_titles.job_title_id "+
                            "WHERE YEAR(payroll.pay_date) = ? AND MONTH(payroll.pay_date) = ? "+
                            "GROUP BY job_titles.job_title "+
                            "ORDER BY total_pay DESC";

        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            statement.setInt(1, year);
            statement.setInt(2, month);
            ResultSet resultSet = statement.executeQuery();

            boolean found = false;
            while (resultSet.next()) {
                if (!found) {
                    System.out.printf("%-30s %-12s%n", "JOB TITLE", "TOTAL PAY");
                    System.out.println("-".repeat(44));
                }

                found = true;

                String jobTitle = resultSet.getString("job_title");
                double totalPay = resultSet.getDouble("total_pay"); 

                System.out.printf("%-30s $%-12.2f%n", jobTitle, totalPay);
            }

            if (!found) {
                System.out.println("\nNo results found.");
            }

        } catch (Exception e) {
                    System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }

    public static void printTotalPayByDivision(int year, int month) {
        String sqlCommand = "SELECT division.Name, SUM(payroll.earnings) AS total_pay "+
                            "FROM payroll "+
                            "JOIN employee_division ON payroll.empID = employee_division.empID  "+
                            "JOIN division ON employee_division.div_ID = division.ID "+
                            "WHERE YEAR(payroll.pay_date) = ? AND MONTH(payroll.pay_date) = ? "+
                            "GROUP BY division.Name "+
                            "ORDER BY total_pay DESC";

        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            statement.setInt(1, year);
            statement.setInt(2, month);
            ResultSet resultSet = statement.executeQuery();

            boolean found = false;
            while (resultSet.next()) {
                if (!found) {
                    System.out.printf("%-30s %-12s%n", "DIVISION", "TOTAL PAY");
                    System.out.println("-".repeat(44));
                }

                found = true;

                String divisionName = resultSet.getString("Name");
                double totalPay = resultSet.getDouble("total_pay"); 

                System.out.printf("%-30s $%-12.2f%n", divisionName, totalPay);
            }

            if (!found) {
                System.out.println("\nNo results found.");
            }

        } catch (Exception e) {
                    System.out.println("ERROR " + e.getLocalizedMessage());
        } 
    }

    public static void printEmployeesByJobTitle() {
        String sqlCommand = "SELECT job_titles.job_title, employees.empID, employees.Fname, employees.Lname "+ 
                            "FROM employees "+
                            "JOIN employee_job_titles ON employees.empID = employee_job_titles.empID "+ 
                            "JOIN job_titles ON employee_job_titles.job_title_id = job_titles.job_title_id "+
                            "ORDER BY job_titles.job_title, employees.Lname ";

        try (Connection myConn = DriverManager.getConnection(url, user, password)) {
            PreparedStatement statement = myConn.prepareStatement(sqlCommand);
            ResultSet resultSet = statement.executeQuery();

            boolean found = false;
            String currentJobTitle = "";
            while (resultSet.next()) {
                
                found = true;

                String jobTitle = resultSet.getString("job_title");
                int empid = resultSet.getInt("empID");
                String firstName = resultSet.getString("Fname");
                String lastName = resultSet.getString("Lname");

                String fullName = firstName + " " + lastName;

                if (!currentJobTitle.equals(jobTitle)) {
                    currentJobTitle = jobTitle;

                    System.out.println();
                    System.out.println(currentJobTitle);
                    System.out.printf("%-6s %-30s%n", "ID", "EMPLOYEE");
                    System.out.println("-".repeat(37));
                }

                System.out.printf("%-6d %-30s%n", empid, fullName);
            }

            if (!found) {
                System.out.println("\nNo results found.");
            }

        } catch (Exception e) {
                    System.out.println("ERROR " + e.getLocalizedMessage());
        }
    }
}
