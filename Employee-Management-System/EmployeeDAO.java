import java.sql.*;

public class EmployeeDAO {

    public void addEmployee(Employee emp) {
        String sql = "INSERT INTO employees (emp_id, emp_name, department, salary) VALUES(?, ?, ?, ?)";
        try {
            Connection con = DBConnection.getConnection();
            PreparedStatement ps = con.prepareStatement(sql);

            ps.setInt(1, emp.getEmpId());
            ps.setString(2, emp.getEmpName());
            ps.setString(3, emp.getDepartment());
            ps.setDouble(4, emp.getSalary());

            int rows = ps.executeUpdate();
            if(rows > 0) {
                System.out.println("Employee Added Successfully");
            } 
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }

    public void viewEmployees() {
        String sql = "SELECT * FROM employees";
        try {
            Connection con = DBConnection.getConnection();
            Statement st = con.createStatement();
            ResultSet rs = st.executeQuery(sql);
            System.out.println("\nEmployee Records:");
            System.out.println("---------------------------");
            while(rs.next()) {
                System.out.println(
                    rs.getInt("emp_id") + " | " +
                    rs.getString("emp_name") + " | " +
                    rs.getString("department") + " | " +
                    rs.getDouble("salary")
                );
            }
            con.close();
        } catch(Exception e) {
            e.printStackTrace();
        }
    }
    public void searchEmployee(int id) {
    String sql =
    "SELECT * FROM employees WHERE emp_id = ?";
    try {
        Connection con =
        DBConnection.getConnection();

        PreparedStatement ps =
        con.prepareStatement(sql);
        ps.setInt(1, id);
        ResultSet rs =
        ps.executeQuery();
        if(rs.next()) {
            System.out.println(
                rs.getInt("emp_id") + " | " +
                rs.getString("emp_name") + " | " +
                rs.getString("department") + " | " +
                rs.getDouble("salary")
            );
        } else {
            System.out.println(
                "Employee Not Found"
            );
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
  }
  public void updateSalary(int empId, double newSalary) {
    String sql =
    "UPDATE employees SET salary=? WHERE emp_id=?";
    try {
        Connection con =
        DBConnection.getConnection();
        PreparedStatement ps =
        con.prepareStatement(sql);
        ps.setDouble(1, newSalary);
        ps.setInt(2, empId);
        int rows =
        ps.executeUpdate();
        if(rows > 0) {
            System.out.println(
            "Employee Updated Successfully");
        } else {
            System.out.println(
            "Employee Not Found");
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
}
public void deleteEmployee(int empId) {
    String sql =
    "DELETE FROM employees WHERE emp_id=?";
    try {
        Connection con =
        DBConnection.getConnection();
        PreparedStatement ps =
        con.prepareStatement(sql);
        ps.setInt(1, empId);
        int rows =
        ps.executeUpdate();
        if(rows > 0) {
            System.out.println(
            "Employee Deleted Successfully");
        } else {
            System.out.println(
            "Employee Not Found");
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
  }
  public void countEmployees() {
    String sql =
    "SELECT COUNT(*) FROM employees";
    try {
        Connection con =
        DBConnection.getConnection();
        Statement st =
        con.createStatement();
        ResultSet rs =
        st.executeQuery(sql);
        if(rs.next()) {
            System.out.println(
            "Total Employees: "
            + rs.getInt(1));
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
 }
 public void highestSalaryEmployee() {
    String sql =
    "SELECT * FROM employees ORDER BY salary DESC LIMIT 1";
    try {
        Connection con =
        DBConnection.getConnection();
        Statement st =
        con.createStatement();
        ResultSet rs =
        st.executeQuery(sql);
        if(rs.next()) {
            System.out.println(
                "\nHighest Salary Employee"
            );
            System.out.println(
                rs.getInt("emp_id") + " | " +
                rs.getString("emp_name") + " | " +
                rs.getString("department") + " | " +
                rs.getDouble("salary")
            );
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
  }
  public void sortEmployeesBySalary() {
    String sql =
    "SELECT * FROM employees ORDER BY salary DESC";
    try {
        Connection con =
        DBConnection.getConnection();
        Statement st =
        con.createStatement();
        ResultSet rs =
        st.executeQuery(sql);
        System.out.println(
        "\nEmployees Sorted By Salary"
        );
        while(rs.next()) {
            System.out.println(
                rs.getInt("emp_id") + " | " +
                rs.getString("emp_name") + " | " +
                rs.getString("department") + " | " +
                rs.getDouble("salary")
            );
        }
        con.close();
    } catch(Exception e) {
        e.printStackTrace();
    }
  }
}