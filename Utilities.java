package assessment_quiz;

import java.sql.*;
import java.util.*;

import javax.swing.JOptionPane;

public class Utilities {

    /**
     * Get a random set of questions for a specific level.
     * Excludes questions whose IDs are in excludeIds.
     * @param level The level of the quiz (Beginner, Intermediate, Advanced)
     * @param count Number of questions to retrieve
     * @param excludeIds List of question IDs to exclude (already used)
     * @return List of Question objects
     */
    public static List<Question> getRandomQuestions(String level, int count, List<Integer> excludeIds) {
        List<Question> questions = new ArrayList<>();

        try (Connection con = DBConnection.getConnection()) {
            // Fetch all questions for the level
            PreparedStatement ps = con.prepareStatement("SELECT * FROM questions WHERE level=?");
            ps.setString(1, level);
            ResultSet rs = ps.executeQuery();

            List<Question> all = new ArrayList<>();
            while (rs.next()) {
                int id = rs.getInt("id");
                if (excludeIds.contains(id)) continue; // skip questions already used

                Question q = new Question(
                        id,
                        rs.getString("question"),
                        rs.getString("option_a"),
                        rs.getString("option_b"),
                        rs.getString("option_c"),
                        rs.getString("option_d"),
                        rs.getString("correct_answer").charAt(0)
                );
                all.add(q);
            }

            // Shuffle questions and pick top `count`
            Collections.shuffle(all);
            for (int i = 0; i < Math.min(count, all.size()); i++) {
                questions.add(all.get(i));
            }

        } catch (SQLException e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(null, "Database error while fetching questions!");
        }

        return questions;
    }
}
