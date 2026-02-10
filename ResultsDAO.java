package assessment_quiz;

import java.sql.*;

public class ResultsDAO {

    // Save the scores after quiz
    public static void saveResult(int id, String name, String level, int[] scores) {
        try (Connection con = DBConnection.getConnection()) {
            PreparedStatement ps = con.prepareStatement(
                "UPDATE competitors SET score1=?, score2=?, score3=?, score4=?, score5=? WHERE competitor_id=?"
            );
            for (int i = 0; i < 5; i++) ps.setInt(i + 1, scores[i]);
            ps.setInt(6, id);
            ps.executeUpdate();
        } catch (SQLException e) {
            e.printStackTrace();
        }
    }
}
