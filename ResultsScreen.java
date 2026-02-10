package assessment_quiz;

import javax.swing.*;
import java.awt.*;
import java.sql.*;
import javax.swing.table.DefaultTableModel;

public class ResultsScreen extends JFrame {

    public ResultsScreen() {
        setTitle("Results Record");
        setSize(800,400);
        setLocationRelativeTo(null);
        setDefaultCloseOperation(DISPOSE_ON_CLOSE);

        String[] columns = {"ID", "Name", "Level", "Score1", "Score2", "Score3", "Score4", "Score5", "Overall"};
        DefaultTableModel model = new DefaultTableModel(columns, 0);
        JTable table = new JTable(model);
        JScrollPane scroll = new JScrollPane(table);
        add(scroll, BorderLayout.CENTER);

        try (Connection con = DBConnection.getConnection();
             Statement st = con.createStatement();
             ResultSet rs = st.executeQuery("SELECT * FROM competitors")) {

            while (rs.next()) {
                int[] scores = new int[5];
                int total = 0;
                for (int i = 0; i < 5; i++) {
                    scores[i] = rs.getInt(i+4);
                    total += scores[i];
                }
                double overall = total / 5.0;
                model.addRow(new Object[]{
                        rs.getInt(1),
                        rs.getString(2),
                        rs.getString(3),
                        scores[0], scores[1], scores[2], scores[3], scores[4],
                        overall
                });
            }

        } catch (Exception e) {
            e.printStackTrace();
            JOptionPane.showMessageDialog(this, "Error loading results!");
        }

        setVisible(true);
    }
}
