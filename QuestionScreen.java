package assessment_quiz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;
import java.util.List;
import java.util.ArrayList;

public class QuestionScreen extends JFrame {

    private List<Question> questions;
    private QuizEngine engine;
    private List<ButtonGroup> groups;

    public QuestionScreen(QuizEngine engine, int roundIndex, List<Integer> usedIds) {
        this.engine = engine;
        this.groups = new ArrayList<>();

        setTitle("Round " + (roundIndex + 1));
        setSize(800, 600);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);

        // Main panel with vertical BoxLayout
        JPanel mainPanel = new JPanel();
        mainPanel.setLayout(new BoxLayout(mainPanel, BoxLayout.Y_AXIS));
        mainPanel.setBorder(new EmptyBorder(10, 10, 10, 10));

        // Display competitor info at top
        JLabel userInfo = new JLabel(
                "Competitor ID: " + engine.competitorId +
                "    Name: " + engine.name +
                "    Round: " + (engine.round + 1) + " / 5"
        );
        userInfo.setFont(new Font("Arial", Font.BOLD, 16));
        userInfo.setBorder(new EmptyBorder(5, 5, 10, 5));
        mainPanel.add(userInfo);

        // Fetch 5 random questions
        questions = Utilities.getRandomQuestions(engine.level, 5, usedIds);

        if (questions.isEmpty()) {
            JOptionPane.showMessageDialog(this, "No more questions available for this level!");
            dispose();
            engine.round++;
            engine.nextRound();
            return;
        }

        // Create question panels
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            engine.usedQuestionIds.add(q.id); // track used questions

            JPanel qPanel = new JPanel(new GridLayout(5, 1, 5, 5));
            qPanel.setBorder(BorderFactory.createTitledBorder(
                    BorderFactory.createLineBorder(Color.BLUE, 2),
                    "Question " + (i + 1),
                    0, 0, new Font("Arial", Font.BOLD, 14)
            ));
            qPanel.setBackground(new Color(245, 245, 245));

            JLabel qLabel = new JLabel("<html>" + q.question + "</html>");
            qLabel.setFont(new Font("Arial", Font.PLAIN, 14));
            qLabel.setBorder(new EmptyBorder(5, 5, 5, 5));

            JRadioButton a = new JRadioButton("A. " + q.a);
            JRadioButton b = new JRadioButton("B. " + q.b);
            JRadioButton c = new JRadioButton("C. " + q.c);
            JRadioButton d = new JRadioButton("D. " + q.d);

            // Group the buttons
            ButtonGroup bg = new ButtonGroup();
            bg.add(a); bg.add(b); bg.add(c); bg.add(d);
            groups.add(bg);

            qPanel.add(qLabel);
            qPanel.add(a);
            qPanel.add(b);
            qPanel.add(c);
            qPanel.add(d);

            mainPanel.add(qPanel);
            mainPanel.add(Box.createRigidArea(new Dimension(0, 10)));
        }

        // Scroll pane with smooth scrolling
        JScrollPane scroll = new JScrollPane(mainPanel);
        scroll.setVerticalScrollBarPolicy(JScrollPane.VERTICAL_SCROLLBAR_ALWAYS);
        JScrollBar vBar = scroll.getVerticalScrollBar();
        vBar.setUnitIncrement(20);   // mouse wheel scroll step
        vBar.setBlockIncrement(80);  // clicking scrollbar track
        add(scroll, BorderLayout.CENTER);

        // Submit button
        JButton submit = new JButton("Submit Round");
        submit.setFont(new Font("Arial", Font.BOLD, 16));
        submit.setBackground(new Color(100, 149, 237));
        submit.setForeground(Color.WHITE);
        submit.setFocusPainted(false);
        submit.addActionListener(e -> submitRound());
        add(submit, BorderLayout.SOUTH);

        setVisible(true);
    }

    private void submitRound() {
        int roundScore = 0;

        // Calculate score
        for (int i = 0; i < questions.size(); i++) {
            Question q = questions.get(i);
            ButtonGroup bg = groups.get(i);
            for (AbstractButton btn : java.util.Collections.list(bg.getElements())) {
                if (btn.isSelected()) {
                    char selected = btn.getText().toLowerCase().charAt(0);
                    if (selected == q.correct) roundScore++;
                }
            }
        }

        // Store score for THIS round
        int currentRound = engine.round;
        if (currentRound < engine.scores.length) {
            engine.scores[currentRound] = roundScore;
        }

        engine.round++;  // increment AFTER storing score
        dispose();       // close this round

        // Start next round
        engine.nextRound();
    }
}
