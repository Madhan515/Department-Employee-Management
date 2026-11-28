
package JDBCconnections;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Statement;
import java.util.Scanner;

public class DepartmentEmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        String url = "jdbc:mysql://localhost:3306/company_Management";
        String username = "root";
        String password = "MT0322152007";

        try {
            Connection con = DriverManager.getConnection(url, username, password);

            System.out.println("Database Connected Successfully!");

            while (true) {

                System.out.println("\n--- Employee Department Report ---");
                System.out.println("1. Display Employees by Department");
                System.out.println("2. Count Employees in Each Department");
                System.out.println("3. Calculate Average Salary");
                System.out.println("4. Display All Employees");
                System.out.println("5. Exit");

                System.out.print("Enter your choice: ");
                int choice = sc.nextInt();

                switch (choice) {

                    case 1:
                        sc.nextLine();

                        System.out.print("Enter Department: ");
                        String dept = sc.nextLine();

                        String sql = "SELECT * FROM employees WHERE department = ?";

                        PreparedStatement ps = con.prepareStatement(sql);
                        ps.setString(1, dept);

                        ResultSet rs = ps.executeQuery();

                        boolean found = false;

                        System.out.println("\nEmployees in " + dept + " Department:");

                        while (rs.next()) {
                            found = true;

                            System.out.println(
                                rs.getInt("employee_id") + " " +
                                rs.getString("employee_name") + " " +
                                rs.getString("department") + " " +
                                rs.getDouble("salary")
                            );
                        }

                        if (!found) {
                            System.out.println("No employees found!");
                        }

                        rs.close();
                        ps.close();
                        break;

                    case 2:
                        Statement st = con.createStatement();

                        ResultSet rs2 = st.executeQuery(
                            "SELECT department, COUNT(*) AS total FROM employees GROUP BY department"
                        );

                        System.out.println("\nDepartment-wise Employee Count:");

                        while (rs2.next()) {
                            System.out.println(
                                rs2.getString("department") + " - " +
                                rs2.getInt("total")
                            );
                        }

                        rs2.close();
                        st.close();
                        break;

                    case 3:
                        Statement st2 = con.createStatement();

                        ResultSet rs3 = st2.executeQuery(
                            "SELECT AVG(salary) AS average_salary FROM employees"
                        );

                        if (rs3.next()) {
                            System.out.println(
                                "\nAverage Salary: " +
                                rs3.getDouble("average_salary")
                            );
                        }

                        rs3.close();
                        st2.close();
                        break;

                    case 4:
                        Statement st3 = con.createStatement();

                        ResultSet rs4 = st3.executeQuery(
                            "SELECT * FROM employees"
                        );

                        System.out.println("\nAll Employees:");

                        while (rs4.next()) {
                            System.out.println(
                                rs4.getInt("employee_id") + " " +
                                rs4.getString("employee_name") + " " +
                                rs4.getString("department") + " " +
                                rs4.getDouble("salary")
                            );
                        }

                        rs4.close();
                        st3.close();
                        break;

                    case 5:
                        con.close();
                        sc.close();

                        System.out.println("Program Closed!");
                        return;

                    default:
                        System.out.println("Invalid Choice!");
                }
            }

        } catch (Exception e) {
            System.out.println("Error!!! " + e.getMessage());
        }
    }
}
