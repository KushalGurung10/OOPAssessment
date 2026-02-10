package assessment_quiz;

import javax.swing.*;
import javax.swing.event.DocumentEvent;
import javax.swing.event.DocumentListener;
import java.awt.*;

public class PlayerForm extends JFrame {

    JTextField idField, nameField, countryField, ageField;
    JComboBox<String> levelBox;
    JLabel idStatusLabel; // Label for live ID feedback

    public PlayerForm() {
        setTitle("Enter Competitor Details");
        setSize(400, 400);
        setLocationRelativeTo(null);
        setLayout(new GridLayout(7, 2, 5, 5));

        idField = new JTextField();
        idStatusLabel = new JLabel(""); // Live feedback
        idStatusLabel.setForeground(Color.RED);

        nameField = new JTextField();
        countryField = new JTextField();
        ageField = new JTextField();
        levelBox = new JComboBox<>(new String[]{"Beginner", "Intermediate", "Advanced"});

        JButton startBtn = new JButton("Start Quiz");
        JButton backBtn = new JButton("Back");

        add(new JLabel("Competitor ID:")); 
        add(idField);
        add(new JLabel("")); // empty cell
        add(idStatusLabel);

        add(new JLabel("Full Name:")); add(nameField);
        add(new JLabel("Country:")); add(countryField);
        add(new JLabel("Age:")); add(ageField);
        add(new JLabel("Level:")); add(levelBox);
        add(startBtn); add(backBtn);

        // --- Live ID validation while typing ---
        idField.getDocument().addDocumentListener(new DocumentListener() {
            private void checkId() {
                String text = idField.getText().trim();
                if (text.isEmpty()) {
                    idStatusLabel.setText("");
                    return;
                }
                try {
                    int id = Integer.parseInt(text);
                    if (CompetitorDAO.getCompetitorById(id) != null) {
                        idStatusLabel.setText("ID already reserved! Choose another.");
                        idStatusLabel.setForeground(Color.RED);
                    } else {
                        idStatusLabel.setText("ID available ✅");
                        idStatusLabel.setForeground(new Color(0, 128, 0));
                    }
                } catch (NumberFormatException ex) {
                    idStatusLabel.setText("Enter numeric ID only!");
                    idStatusLabel.setForeground(Color.RED);
                }
            }

            @Override
            public void insertUpdate(DocumentEvent e) { checkId(); }
            @Override
            public void removeUpdate(DocumentEvent e) { checkId(); }
            @Override
            public void changedUpdate(DocumentEvent e) { checkId(); }
        });

        startBtn.addActionListener(e -> {
            try {
                int id = Integer.parseInt(idField.getText());

                // Final check before saving
                if (CompetitorDAO.getCompetitorById(id) != null) {
                    JOptionPane.showMessageDialog(this, "ID already reserved! Enter a new one.");
                    return;
                }

                String name = nameField.getText().trim();
                String country = countryField.getText().trim();
                int age = Integer.parseInt(ageField.getText());

                if (name.isEmpty() || country.isEmpty()) {
                    JOptionPane.showMessageDialog(this, "Name and Country cannot be empty!");
                    return;
                }

                Competitor c = new Competitor(id, name, levelBox.getSelectedItem().toString(), country, age);
                CompetitorDAO.saveCompetitorBasic(c);

                new QuizEngine(id, name, levelBox.getSelectedItem().toString());
                dispose();
            } catch (NumberFormatException ex) {
                JOptionPane.showMessageDialog(this, "Please enter valid numeric values for ID and Age!");
            }
        });

        backBtn.addActionListener(e -> { dispose(); new MainDashboard(); });

        setVisible(true);
    }
}
