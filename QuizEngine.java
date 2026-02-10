package assessment_quiz;

import javax.swing.*;
import java.util.ArrayList;
import java.util.List;

public class QuizEngine {

    int competitorId;
    String name;
    String level;
    int round = 0;                  // Current round 0..4
    int[] scores = new int[5];      // scores[0] = round1, scores[1] = round2 ...
    List<Integer> usedQuestionIds;  // Track used questions across rounds

    public QuizEngine(int id, String name, String level) {
        this.competitorId = id;
        this.name = name;
        this.level = level;
        this.usedQuestionIds = new ArrayList<>();
        nextRound();  // Start the first round
    }

    // Move to next round
    public void nextRound() {
        if (round >= scores.length) {
            // Save results to DB
            ResultsDAO.saveResult(competitorId, name, level, scores);

            // Show total score
            int totalScore = 0;
            for (int s : scores) totalScore += s;

            JOptionPane.showMessageDialog(null,
                    "Quiz Completed!\nYour Scores: " +
                            scores[0] + ", " + scores[1] + ", " + scores[2] + ", " +
                            scores[3] + ", " + scores[4] +
                            "\nTotal: " + totalScore + " / " + (scores.length * 5),
                    "Quiz Finished",
                    JOptionPane.INFORMATION_MESSAGE
            );

            new MainDashboard(); // Back to main
            return;
        }

        // Launch next round
        new QuestionScreen(this, round, usedQuestionIds);
    }
}
