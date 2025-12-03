package DBConfig;

import java.io.InputStream;
import java.sql.Connection;
import java.sql.DriverManager;
import java.util.Properties;

public class DBInitialize {

    private static Connection conn;

    // Private constructor so no one can call new DBInitialize()
    private DBInitialize() {}
    
    // Public method to get single connection instance
    public static synchronized Connection getConnection() {
        if (conn == null) {
            initializeConnection();
        }
        return conn;
    }

    // Load DB only once
    private static void initializeConnection() {
        try {
            Properties p = new Properties();

            InputStream input = DBInitialize.class
                    .getClassLoader()
                    .getResourceAsStream("db.properties");

            if (input == null) {
                throw new RuntimeException("db.properties file not found!");
            }

            p.load(input);

            String driver = p.getProperty("driver");
            String url = p.getProperty("url");
            String username = p.getProperty("username");
            String password = p.getProperty("password");

            Class.forName(driver);
            conn = DriverManager.getConnection(url, username, password);

            System.out.println("Database connected (Singleton)");

        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
