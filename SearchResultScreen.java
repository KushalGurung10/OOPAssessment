package assessment_quiz;

import javax.swing.*;
import java.awt.*;

public class SearchResultScreen extends JFrame {

    public SearchResultScreen() {
        setTitle("Search Competitor Results");
        setSize(500, 350);
        setLocationRelativeTo(null);
        setLayout(new BorderLayout());

        // Input panel
        JPanel inputPanel = new JPanel(new FlowLayout());
        JLabel label = new JLabel("Enter Competitor ID: ");
        JTextField idField = new JTextField(10);
        JButton searchBtn = new JButton("Search");

        inputPanel.add(label);
        inputPanel.add(idField);
        inputPanel.add(searchBtn);

        // Result area
        JTextArea resultArea = new JTextArea();
        resultArea.setEditable(false);

        // Buttons panel for Full/Short details
        JPanel btnPanel = new JPanel(new FlowLayout());
        JButton fullBtn = new JButton("Get Full Details");
        JButton shortBtn = new JButton("Get Short Details");
        JButton backBtn = new JButton("Back");

        btnPanel.add(fullBtn);
        btnPanel.add(shortBtn);
        btnPanel.add(backBtn);

        add(inputPanel, BorderLayout.NORTH);
        add(new JScrollPane(resultArea), BorderLayout.CENTER);
        add(btnPanel, BorderLayout.SOUTH);

        Competitor[] currentCompetitor = new Competitor[1]; // store currently searched competitor

        // Search button
        searchBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());
                Competitor c = CompetitorDAO.getCompetitorById(id);
                if (c == null) {
                    resultArea.setText("No competitor found with ID " + id);
                    currentCompetitor[0] = null;
                } else {
                    currentCompetitor[0] = c;
                    resultArea.setText("Competitor found! Click 'Get Full Details' or 'Get Short Details'.");
                }
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter a valid numeric ID!");
            }
        });

        // Full details button
        fullBtn.addActionListener(e -> {
            if (currentCompetitor[0] != null) {
                resultArea.setText("Full Details for CompetitorID " + currentCompetitor[0].getId() + ":\n\n" +
                        currentCompetitor[0].getFullDetails());
            } else {
                JOptionPane.showMessageDialog(this, "Please search a valid competitor first!");
            }
        });

        // Short details button
        shortBtn.addActionListener(e -> {
            if (currentCompetitor[0] != null) {
                resultArea.setText("Short Details for CompetitorID " + currentCompetitor[0].getId() + ":\n\n" +
                        currentCompetitor[0].getShortDetails());
            } else {
                JOptionPane.showMessageDialog(this, "Please search a valid competitor first!");
            }
        });

        // Back button
        backBtn.addActionListener(e -> {
            dispose();
            new MainDashboard();
        });

        setVisible(true);
    }
}
