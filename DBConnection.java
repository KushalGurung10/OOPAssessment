package assessment_quiz;

import java.sql.*;

import javax.swing.JOptionPane;

public class DBConnection {
    private static final String URL = "jdbc:mysql://localhost:3306/CompetitionDB";
    private static final String USER = "root";
    private static final String PASS = "";

    public static Connection getConnection() throws SQLException {
        try {
            return DriverManager.getConnection(URL, USER, PASS);
        } catch (SQLException e) {
            JOptionPane.showMessageDialog(null,
                    "Database connection failed!\nPlease check MySQL server.",
                    "Database Error",
                    JOptionPane.ERROR_MESSAGE);
            throw e;
        }
    }
}