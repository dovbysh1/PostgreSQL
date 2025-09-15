import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;
import java.sql.ResultSet;

public class DatabaseConnector {
    private static final String URL = "jdbc:postgresql://localhost:5432/";
    private static final String DATABASE_NAME = "company";
    private static final String USERNAME = "postgres";
    private static final String PASSWORD = "corfagen123qaz";

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(URL + DATABASE_NAME, USERNAME, PASSWORD);
    }

    public static Connection getConnectionWithoutDB() throws SQLException {
        return DriverManager.getConnection(URL, USERNAME, PASSWORD);
    }

    public static void createDatabase() {
        try (Connection conn = getConnectionWithoutDB();
             Statement stmt = conn.createStatement()) {

            String sql = "CREATE DATABASE " + DATABASE_NAME;
            stmt.executeUpdate(sql);
            System.out.println("Базу даних '" + DATABASE_NAME + "' створено успішно!");

        } catch (SQLException e) {
            if (e.getSQLState().equals("42P04")) {
                System.out.println("База даних '" + DATABASE_NAME + "' вже існує");
            } else {
                System.out.println("Помилка при створенні бази даних: " + e.getMessage());
            }
        }
    }

    public static void createTable() {
        String sql = "CREATE TABLE IF NOT EXISTS employees (" +
                "id SERIAL PRIMARY KEY, " +
                "name VARCHAR(100) NOT NULL, " +
                "age INTEGER NOT NULL, " +
                "position VARCHAR(100) NOT NULL, " +
                "salary FLOAT NOT NULL" +
                ")";

        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.executeUpdate(sql);
            System.out.println("Таблицю 'employees' створено/перевірено успішно!");

        } catch (SQLException e) {
            System.out.println("Помилка при створенні таблиці: " + e.getMessage());
        }
    }

    public static void closeResources(Connection conn, Statement stmt, ResultSet rs) {
        try {
            if (rs != null) rs.close();
            if (stmt != null) stmt.close();
            if (conn != null) conn.close();
        } catch (SQLException e) {
            System.out.println("Помилка при закритті ресурсів: " + e.getMessage());
        }
    }

    public static void closeResources(Connection conn, Statement stmt) {
        closeResources(conn, stmt, null);
    }
}
