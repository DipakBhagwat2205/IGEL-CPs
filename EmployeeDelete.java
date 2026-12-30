import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;

public class EmployeeDelete {

    public static void main(String[] args) {

        String url = "jdbc:mysql://localhost:3306/JavaPractical";
        String user = "root";
        String password = "root";

        try {
            Connection con = DriverManager.getConnection(url, user, password);

            String sql = "DELETE FROM Employee WHERE id = ?";

            PreparedStatement pst = con.prepareStatement(sql);
            pst.setInt(1, 101);

            int result = pst.executeUpdate();

            if (result > 0) {
                System.out.println("Employee Deleted Successfully!");
            } else {
                System.out.println("Employee Not Found!");
            }

            con.close();

        } catch (Exception e) {
            System.out.println(e);
        }
    }
}
