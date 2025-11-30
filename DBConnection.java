import java.sql.*;

public class DBConnection {
    public static Connection getConnection() {
        try {
            Class.forName("com.mysql.cj.jdbc.Driver"); // IMPORTANT

            String url = "jdbc:mysql://localhost:3306/todo_app?useSSL=false&serverTimezone=UTC";
            String user = "root";
            String pass = "Abi@2004";

            return DriverManager.getConnection(url, user, pass);

        } catch (Exception e) {
            e.printStackTrace();
            return null;
        }
    }
}
