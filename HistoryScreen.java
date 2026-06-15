

// HISTORY SCREEN — GUI Screen 4
// This screen displays all past test results stored in the HistoryManager
// (LinkedList) and highlights the best (highest WPM) result.

import javax.swing.*;
        import java.awt.*;

public class HistoryScreen extends JFrame {

    public HistoryScreen(HistoryManager historyManager) {
        setTitle("Test History");
        setSize(520, 420);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel(new BorderLayout(10, 10));
        panel.setBackground(new Color(20, 20, 40));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 25, 20, 25));

        // Title
        JLabel title = new JLabel("Test History", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 20));
        title.setForeground(new Color(100, 200, 255));
        panel.add(title, BorderLayout.NORTH);

        // Text area that lists every past test result
        JTextArea historyArea = new JTextArea();
        historyArea.setEditable(false);
        historyArea.setFont(new Font("Monospaced", Font.PLAIN, 13));
        historyArea.setBackground(new Color(35, 35, 60));
        historyArea.setForeground(Color.WHITE);
        historyArea.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));

        if (historyManager.isEmpty()) {
            // No tests taken yet
            historyArea.setText("No history yet.\nComplete a test first!");
        } else {
            // Loop through the LinkedList and display each result
            StringBuilder sb = new StringBuilder();
            int i = 1;
            for (TestResult r : historyManager.getHistory()) {
                sb.append("Test ").append(i++).append(":  ").append(r.toString()).append("\n\n");
            }

            // Show the best (highest WPM) result at the bottom
            TestResult best = historyManager.getBestResult();
            if (best != null) {
                sb.append("-----------------------------------\n");
                sb.append("Best:  ").append(best.toString());
            }

            historyArea.setText(sb.toString());
        }

        panel.add(new JScrollPane(historyArea), BorderLayout.CENTER);

        // Back button — closes this screen and returns to the main menu
        JButton backBtn = new JButton("Back to Menu");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(new Color(0, 102, 204));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.setPreferredSize(new Dimension(180, 40));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        backBtn.addActionListener(e -> dispose());

        JPanel btnPanel = new JPanel(new FlowLayout(FlowLayout.CENTER));
        btnPanel.setBackground(new Color(20, 20, 40));
        btnPanel.add(backBtn);
        panel.add(btnPanel, BorderLayout.SOUTH);

        add(panel);
    }
}