package database;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.SQLException;
import java.sql.Statement;

public class DatabaseConnection {
    // SQLite will auto-create 'gym.db' in your project root on first run!
    private static final String DB_URL = "jdbc:sqlite:gym.db";

    static {
        try {
            Class.forName("org.sqlite.JDBC");
            initializeDatabase();
        } catch (ClassNotFoundException e) {
            e.printStackTrace();
            System.err.println("SQLite JDBC Driver not found!");
        }
    }

    public static Connection getConnection() throws SQLException {
        return DriverManager.getConnection(DB_URL);
    }

    private static void initializeDatabase() {
        try (Connection conn = getConnection();
             Statement stmt = conn.createStatement()) {

            stmt.execute("PRAGMA foreign_keys = ON;");

            // 1. Admins Table
            stmt.execute("CREATE TABLE IF NOT EXISTS admins (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "username TEXT NOT NULL UNIQUE, " +
                    "password TEXT NOT NULL)");

            stmt.execute("INSERT OR IGNORE INTO admins (username, password) VALUES ('admin', 'admin123')");

            // 2. Plans Table
            stmt.execute("CREATE TABLE IF NOT EXISTS plans (" +
                    "plan_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL UNIQUE, " +
                    "duration_months INTEGER NOT NULL, " +
                    "price REAL NOT NULL, " +
                    "description TEXT)");

            // 3. Members Table
            stmt.execute("CREATE TABLE IF NOT EXISTS members (" +
                    "member_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT NOT NULL, " +
                    "phone TEXT, " +
                    "email TEXT, " +
                    "age INTEGER, " +
                    "gender TEXT, " +
                    "address TEXT, " +
                    "join_date TEXT NOT NULL)");

            // 4. Memberships Table (Issue + Payment record)
            stmt.execute("CREATE TABLE IF NOT EXISTS memberships (" +
                    "membership_id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "member_id INTEGER NOT NULL, " +
                    "plan_id INTEGER NOT NULL, " +
                    "start_date TEXT NOT NULL, " +
                    "end_date TEXT NOT NULL, " +
                    "amount_paid REAL NOT NULL, " +
                    "payment_date TEXT NOT NULL, " +
                    "status TEXT NOT NULL DEFAULT 'Active', " +
                    "FOREIGN KEY (member_id) REFERENCES members(member_id) ON DELETE CASCADE, " +
                    "FOREIGN KEY (plan_id) REFERENCES plans(plan_id))");

            // 5. Sample Plans
            stmt.execute("INSERT OR IGNORE INTO plans (name, duration_months, price, description) VALUES " +
                    "('Basic Monthly', 1, 999.00, '1 month gym access, basic equipment'), " +
                    "('Standard Quarterly', 3, 2499.00, '3 months gym access, all equipment'), " +
                    "('Premium Half-Year', 6, 4499.00, '6 months all access + personal trainer'), " +
                    "('Elite Annual', 12, 7999.00, '12 months all access + trainer + diet plan')");

            // 6. Sample Members
            stmt.execute("INSERT OR IGNORE INTO members (member_id, name, phone, email, age, gender, address, join_date) VALUES " +
                    "(1, 'Rahul Sharma', '9876543210', 'rahul@email.com', 25, 'Male', 'Ahmedabad', '2026-01-15'), " +
                    "(2, 'Priya Patel', '9876543211', 'priya@email.com', 22, 'Female', 'Gandhinagar', '2026-02-01'), " +
                    "(3, 'Arjun Mehta', '9876543212', 'arjun@email.com', 28, 'Male', 'Surat', '2026-03-10')");

        } catch (SQLException e) {
            e.printStackTrace();
            System.err.println("Failed to auto-initialize the database.");
        }
    }
}
