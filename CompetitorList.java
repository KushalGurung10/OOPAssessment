package assessment_quiz;

import java.sql.*;
import java.util.*;

/**
 * The CompetitorList class is responsible for managing and storing
 * Competitor objects retrieved from the database.
 *
 * <p>This class loads competitor records from the database upon instantiation
 * and provides methods to retrieve competitors, determine the top performer,
 * and generate score frequency statistics.</p>
 *
 * <p>It acts as a data management layer between the database and
 * the user interface components.</p>
 *
 * @author Kushal Gurung
 * @version 1.0
 */
public class CompetitorList {

    /**
     * A list containing all competitors retrieved from the database.
     */
    private List<Competitor> competitors = new ArrayList<>();

    /**
     * Constructs a CompetitorList object and automatically
     * loads competitor data from the database.
     */
    public CompetitorList() {
        loadFromDatabase();
    }

    /**
     * Loads competitor data from the database and populates
     * the competitors list.
     *
     * <p>This method retrieves all rows from the competitors table,
     * constructs Competitor objects, assigns their scores,
     * and stores them in memory.</p>
     */
    private void loadFromDatabase() {

        String sql = "SELECT * FROM competitors";

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery(sql)) {

            while (rs.next()) {

                Competitor c = new Competitor(
                        rs.getInt("competitor_id"),
                        rs.getString("name"),
                        rs.getString("level"),
                        rs.getString("country"),
                        rs.getInt("age")
                );

                int[] scores = new int[5];
                for (int i = 0; i < 5; i++) {
                    scores[i] = rs.getInt("score" + (i + 1));
                }

                c.setScores(scores);
                competitors.add(c);
            }

        } catch (SQLException e) {
            e.printStackTrace();
        }
    }

    /**
     * Returns all competitors loaded from the database.
     *
     * @return a list of Competitor objects
     */
    public List<Competitor> getAllCompetitors() {
        return competitors;
    }

    /**
     * Determines the competitor with the highest overall score.
     *
     * @return the top performing Competitor, or null if list is empty
     */
    public Competitor getTopPerformer() {
        return competitors.stream()
                .max(Comparator.comparingDouble(Competitor::getOverallScore))
                .orElse(null);
    }

    /**
     * Calculates the frequency of each score across all competitors.
     *
     * <p>This method iterates through all competitors and their
     * individual scores to generate a frequency distribution.</p>
     *
     * @return a map where the key is the score and the value is its frequency
     */
    public Map<Integer, Integer> scoreFrequency() {

        Map<Integer, Integer> freq = new TreeMap<>();

        for (Competitor c : competitors) {
            for (int s : c.getScores()) {
                freq.put(s, freq.getOrDefault(s, 0) + 1);
            }
        }
        return freq;
    }
}
