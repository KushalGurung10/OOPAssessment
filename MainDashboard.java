package assessment_quiz;

import javax.swing.*;
import javax.swing.border.EmptyBorder;
import java.awt.*;

public class MainDashboard extends JFrame {

    public MainDashboard() {

        setTitle("Football Quiz Dashboard");
        setSize(400, 350);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(EXIT_ON_CLOSE);

        JPanel panel = new JPanel();
        panel.setLayout(new BoxLayout(panel, BoxLayout.Y_AXIS));
        panel.setBorder(new EmptyBorder(20, 20, 20, 20));

        JLabel title = new JLabel("Football Quiz Competition");
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setAlignmentX(Component.CENTER_ALIGNMENT);

        JButton playBtn = new JButton("Play Quiz");
        JButton searchBtn = new JButton("Search Result by ID");
        JButton reportBtn = new JButton("Final Report");
        JButton exitBtn = new JButton("Exit");

        styleButton(playBtn);
        styleButton(searchBtn);
        styleButton(reportBtn);
        styleButton(exitBtn);

        playBtn.addActionListener(e -> new PlayerForm());
        searchBtn.addActionListener(e -> new SearchResultScreen());
        reportBtn.addActionListener(e -> new SummaryReportScreen());
        exitBtn.addActionListener(e -> System.exit(0));

        panel.add(title);
        panel.add(Box.createRigidArea(new Dimension(0, 20)));
        panel.add(playBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(searchBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(reportBtn);
        panel.add(Box.createRigidArea(new Dimension(0, 10)));
        panel.add(exitBtn);

        add(panel);
        setVisible(true);
    }

    private void styleButton(JButton btn) {
        btn.setAlignmentX(Component.CENTER_ALIGNMENT);
        btn.setMaximumSize(new Dimension(250, 40));
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setFocusPainted(false);
    }
}
