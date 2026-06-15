
// RESULT SCREEN — GUI Screen 3
// This screen is shown after the user submits the test. It displays the
// WPM, accuracy, correct/wrong word counts, and the list of mistyped words.

import javax.swing.*;
        import java.awt.*;

import javax.swing.*;
import java.awt.*;

// GUI Screen 3 — Displays WPM, accuracy, correct/wrong words, and mistyped words after test
public class ResultScreen extends JFrame {

    public ResultScreen(TestResult result, ErrorTracker errorTracker, HistoryManager historyManager) {
        setTitle("Your Result");
        setSize(500, 480);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(20, 20, 40));
        panel.setLayout(new GridBagLayout());
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(8, 10, 8, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // Screen title
        JLabel title = new JLabel("Your Result", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 22));
        title.setForeground(new Color(255, 200, 0));
        gbc.gridy = 0;
        panel.add(title, gbc);

        // Display each result field using getters — OOP encapsulation
        gbc.gridy = 1;
        panel.add(makeResultLabel("Speed (WPM):", String.valueOf(result.getWpm())), gbc);

        gbc.gridy = 2;
        panel.add(makeResultLabel("Accuracy:", String.format("%.1f", result.getAccuracy()) + "%"), gbc);

        gbc.gridy = 3;
        panel.add(makeResultLabel("Correct Words:", String.valueOf(result.getCorrectWords())), gbc);

        gbc.gridy = 4;
        panel.add(makeResultLabel("Wrong Words:", String.valueOf(result.getWrongWords())), gbc);

        // Mistyped words section — data comes from ErrorTracker (HashMap)
        JLabel errorTitle = new JLabel("Mistake Words:");
        errorTitle.setFont(new Font("Arial", Font.BOLD, 14));
        errorTitle.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 5;
        panel.add(errorTitle, gbc);

        JTextArea errorArea = new JTextArea(errorTracker.getErrorSummary());
        errorArea.setEditable(false);
        errorArea.setFont(new Font("Arial", Font.PLAIN, 13));
        errorArea.setBackground(new Color(40, 40, 70));
        errorArea.setForeground(new Color(255, 120, 120));
        errorArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        gbc.gridy = 6;
        panel.add(errorArea, gbc);

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 15, 0));
        btnPanel.setBackground(new Color(20, 20, 40));

        JButton tryAgainBtn = makeButton("Try Again", new Color(0, 153, 76));
        JButton homeBtn = makeButton("Home", new Color(0, 102, 204));

        // Try Again — start a new test while keeping history intact
        tryAgainBtn.addActionListener(e -> {
            dispose();
            new TestScreen(historyManager).setVisible(true);
        });

        // Home — pass historyManager so results are not lost when returning to menu
        homeBtn.addActionListener(e -> {
            dispose();
            new Main(historyManager).setVisible(true);
        });

        btnPanel.add(tryAgainBtn);
        btnPanel.add(homeBtn);

        gbc.gridy = 7;
        panel.add(btnPanel, gbc);

        add(panel);
    }

    // Creates a labeled row showing "label : value" for each result field
    private JPanel makeResultLabel(String label, String value) {
        JPanel row = new JPanel(new BorderLayout());
        row.setBackground(new Color(35, 35, 60));
        row.setBorder(BorderFactory.createEmptyBorder(6, 12, 6, 12));

        JLabel lbl = new JLabel(label);
        lbl.setFont(new Font("Arial", Font.PLAIN, 14));
        lbl.setForeground(Color.LIGHT_GRAY);

        JLabel val = new JLabel(value);
        val.setFont(new Font("Arial", Font.BOLD, 15));
        val.setForeground(Color.WHITE);

        row.add(lbl, BorderLayout.WEST);
        row.add(val, BorderLayout.EAST);
        return row;
    }

    // Helper method — creates a styled button
    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 14));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(140, 40));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }
}