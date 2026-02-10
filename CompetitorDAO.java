package assessment_quiz;

import java.sql.*;

public class CompetitorDAO {

    // Save basic info (ID, name, country, age, level)
    public static void saveCompetitorBasic(Competitor c) {
        try (Connection con = DBConnection.getConnection()) {
            // Check if competitor already exists
            PreparedStatement check = con.prepareStatement(
                "SELECT * FROM competitors WHERE competitor_id=?"
            );
            check.setInt(1, c.getId());
            ResultSet rs = check.executeQuery();
            if (!rs.next()) {
                // Insert new competitor
                PreparedStatement ps = con.prepareStatement(
                    "INSERT INTO competitors " +
                    "(competitor_id, name, level, country, age, score1, score2, score3, score4, score5) " +
                    "VALUES (?,?,?,?,?,?,?,?,?,?)"
                );
                ps.setInt(1, c.getId());
                ps.setString(2, c.getName());
                ps.setString(3, c.getLevel());
                ps.setString(4, c.getCountry());
                ps.setInt(5, c.getAge());
                for (int i = 0; i < 5; i++) ps.setInt(i + 6, 0); // initial scores = 0
                ps.executeUpdate();
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    // Get competitor by ID
    public static Competitor getCompetitorById(int id) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "SELECT * FROM competitors WHERE competitor_id=?"
            );
            ps.setInt(1, id);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                Competitor c = new Competitor(
                        rs.getInt("competitor_id"),
                        rs.getString("name"),
                        rs.getString("level"),
                        rs.getString("country"),
                        rs.getInt("age")
                );
                // Load scores
                int[] scores = new int[5];
                for (int i = 0; i < 5; i++) {
                    scores[i] = rs.getInt("score" + (i + 1));
                }
                c.setScores(scores);
                return c;
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null; // not found
    }
}
