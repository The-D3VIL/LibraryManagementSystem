import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.util.Properties;
import java.io.FileInputStream;
import java.io.IOException;

public class Database {

    public static Connection getConnection() {

        Properties properties = new Properties();

        try {

            FileInputStream file = new FileInputStream("../config.properties");

            properties.load(file);
            file.close();

            String url = properties.getProperty("db.url");
            String user = properties.getProperty("db.user");
            String password = properties.getProperty("db.password");

            Connection connection =
                    DriverManager.getConnection(url, user, password);

            System.out.println("Database connected successfully!");

            return connection;

        } catch (IOException | SQLException e) {

            System.out.println("Database connection failed!");
            e.printStackTrace();

            return null;
        }
    }
}