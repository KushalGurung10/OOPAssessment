package assessment_quiz;

import javax.swing.*;
import javax.swing.table.DefaultTableModel;
import java.awt.*;

public class SummaryReportScreen extends JFrame {

    public SummaryReportScreen() {

        setTitle("Final Competition Report");
        setSize(900, 500);
        setLocationRelativeTo(null);

        Manager manager = new Manager();

        // ---------- TABLE ----------
        String[] cols = {"ID", "Name", "Level", "Scores", "Overall"};
        DefaultTableModel model = new DefaultTableModel(cols, 0);
        JTable table = new JTable(model);

        for (Competitor c : manager.getCompetitorTable()) {
            String scores = "";
            for (int s : c.getScores()) scores += s + " ";
            model.addRow(new Object[]{
                    c.getId(),
                    c.getName(),
                    c.getLevel(),
                    scores,
                    c.getOverallScore()
            });
        }

        // ---------- TOP PERFORMER ----------
     // ---------- TOP PERFORMER ----------
        Competitor top = manager.getTopPerformer();
        JTextArea topArea = new JTextArea();
        topArea.setEditable(false);

        if (top != null) {
            topArea.setText("Top Performer:\n\n" + top.getFullDetails());
        } else {
            topArea.setText("Top Performer:\n\nNo competitors available.");
        }


        // ---------- STATS ----------
        JTextArea statsArea = new JTextArea();
        statsArea.setEditable(false);
        statsArea.setText(manager.getStatisticsReport());

        JSplitPane bottom = new JSplitPane(
                JSplitPane.HORIZONTAL_SPLIT,
                new JScrollPane(topArea),
                new JScrollPane(statsArea)
        );

        // ---------- Back Button ----------
        JButton backBtn = new JButton("Back");
        backBtn.addActionListener(e -> {
            dispose();
            new MainDashboard();
        });

        JPanel bottomPanel = new JPanel(new BorderLayout());
        bottomPanel.add(bottom, BorderLayout.CENTER);
        bottomPanel.add(backBtn, BorderLayout.SOUTH);

        setLayout(new BorderLayout());
        add(new JScrollPane(table), BorderLayout.CENTER);
        add(bottomPanel, BorderLayout.SOUTH);

        setVisible(true);
    }
}
