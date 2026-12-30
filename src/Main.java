
import java.sql.Connection;
import java.sql.SQLException;

public class Main {

    public static void main(String[] args) {

        Connection connection = Database.getConnection();

        if (connection != null) {

            System.out.println("JDBC connection test passed!");

            try {
                connection.close();
                System.out.println("Connection closed successfully!");

            } catch (SQLException e) {
                e.printStackTrace();
            }

        } else {

            System.out.println("JDBC connection test failed!");
        }
    }
}
