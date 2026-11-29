import java.sql.*;

public class EmployeeDAO {

    public void insertEmployee(Employee e) {
        String sql = "INSERT INTO employees VALUES (?, ?, ?, ?, ?)";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, e.getEmployeeId());
            ps.setString(2, e.getEmployeeName());
            ps.setString(3, e.getDesignation());
            ps.setDouble(4, e.getSalary());
            ps.setString(5, e.getDepartment());

            ps.executeUpdate();
            System.out.println("Employee inserted successfully");

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void searchEmployee(int id) {
        String sql = "SELECT * FROM employees WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, id);

            try (ResultSet rs = ps.executeQuery()) {
                if (rs.next()) {
                    System.out.println("Employee ID: " +
                        rs.getInt("employeeId"));
                    System.out.println("Name: " +
                        rs.getString("employeeName"));
                    System.out.println("Designation: " +
                        rs.getString("designation"));
                    System.out.println("Salary: " +
                        rs.getDouble("salary"));
                    System.out.println("Department: " +
                        rs.getString("department"));
                } else {
                    System.out.println("Employee not found");
                }
            }

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }

    public void updateSalary(int id, double newSalary) {
        String sql = "UPDATE employees SET salary = ? " +
                     "WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setDouble(1, newSalary);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                "Salary updated successfully" :
                "Employee not found");

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
    public void updateSalary(int id, int percentage) {
        String sql = "UPDATE employees " +
                     "SET salary = salary + salary * ? / 100 " +
                     "WHERE employeeId = ?";

        try (Connection con = DBConnection.getConnection();
             PreparedStatement ps = con.prepareStatement(sql)) {

            ps.setInt(1, percentage);
            ps.setInt(2, id);

            int rows = ps.executeUpdate();
            System.out.println(rows > 0 ?
                "Salary increment applied" :
                "Employee not found");

        } catch (SQLException ex) {
            System.out.println(ex.getMessage());
        }
    }
}