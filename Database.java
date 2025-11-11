import java.sql.*;

public class Database {
    private static final String DB_URL = "jdbc:sqlite:hospital.db";
    private static Connection conn = null;

    public static Connection connect() {
        if (conn == null) {
            try {
                conn = DriverManager.getConnection(DB_URL);
                System.out.println("Connected to SQLite database successfully.");
            } catch (SQLException e) {
                System.out.println("Database connection failed: " + e.getMessage());
            }
        }
        return conn;
    }

    public static void initialize() {
        try (Connection conn = connect(); Statement stmt = conn.createStatement()) {
            String doctorTable = "CREATE TABLE IF NOT EXISTS doctors (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, specialization TEXT, phone TEXT)";
            stmt.execute(doctorTable);

            String patientTable = "CREATE TABLE IF NOT EXISTS patients (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "name TEXT, age INTEGER, gender TEXT, disease TEXT)";
            stmt.execute(patientTable);

            String appointmentTable = "CREATE TABLE IF NOT EXISTS appointments (" +
                    "id INTEGER PRIMARY KEY AUTOINCREMENT, " +
                    "patient_id INTEGER, doctor_id INTEGER, date TEXT, " +
                    "FOREIGN KEY(patient_id) REFERENCES patients(id), " +
                    "FOREIGN KEY(doctor_id) REFERENCES doctors(id))";
            stmt.execute(appointmentTable);

            String userTable = "CREATE TABLE IF NOT EXISTS users (" +
                    "username TEXT PRIMARY KEY, password TEXT)";
            stmt.execute(userTable);

            stmt.execute("INSERT OR IGNORE INTO users VALUES ('admin', 'admin')");
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}