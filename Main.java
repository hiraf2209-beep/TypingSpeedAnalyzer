
// MAIN  — GUI Screen 1
// This is the starting screen of the application, built using Java Swing.
// It gives the user three options: Start Test, View History, or Exit.;

import javax.swing.*;
import java.awt.*;

// GUI Screen 1 — Starting screen with three options: Start Test, View History, Exit
public class Main extends JFrame {

    private HistoryManager historyManager;  // Shared across all screens to preserve history

    // Default constructor — creates a fresh HistoryManager when app first launches
    public Main() {
        this(new HistoryManager());
    }

    // Overloaded constructor — accepts existing HistoryManager to keep history intact
    public Main(HistoryManager historyManager) {
        this.historyManager = historyManager;

        setTitle("Typing Speed Analyzer");
        setSize(500, 400);
        setDefaultCloseOperation(JFrame.EXIT_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(30, 30, 50));
        panel.setLayout(new GridBagLayout());
        GridBagConstraints gbc = new GridBagConstraints();
        gbc.insets = new Insets(10, 10, 10, 10);
        gbc.fill = GridBagConstraints.HORIZONTAL;

        // App title
        JLabel title = new JLabel("Typing Speed Analyzer", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 26));
        title.setForeground(new Color(100, 200, 255));
        gbc.gridy = 0;
        panel.add(title, gbc);

        // Subtitle
        JLabel subtitle = new JLabel("Test your typing speed and accuracy", JLabel.CENTER);
        subtitle.setFont(new Font("Arial", Font.PLAIN, 13));
        subtitle.setForeground(Color.LIGHT_GRAY);
        gbc.gridy = 1;
        panel.add(subtitle, gbc);

        // Three main buttons
        JButton startBtn = makeButton("Start Test", new Color(0, 153, 76));
        gbc.gridy = 2;
        panel.add(startBtn, gbc);

        JButton historyBtn = makeButton("View History", new Color(0, 102, 204));
        gbc.gridy = 3;
        panel.add(historyBtn, gbc);

        JButton exitBtn = makeButton("Exit", new Color(180, 30, 30));
        gbc.gridy = 4;
        panel.add(exitBtn, gbc);

        // Pass the same historyManager to TestScreen so results are not lost
        startBtn.addActionListener(e -> {
            dispose();
            new TestScreen(historyManager).setVisible(true);
        });

        // Pass the same historyManager to HistoryScreen so past results are visible
        historyBtn.addActionListener(e -> {
            new HistoryScreen(historyManager).setVisible(true);
        });

        exitBtn.addActionListener(e -> System.exit(0));

        add(panel);
    }

    // Helper method — creates a styled button to avoid repeating code
    private JButton makeButton(String text, Color color) {
        JButton btn = new JButton(text);
        btn.setFont(new Font("Arial", Font.BOLD, 15));
        btn.setBackground(color);
        btn.setForeground(Color.WHITE);
        btn.setFocusPainted(false);
        btn.setBorderPainted(false);
        btn.setPreferredSize(new Dimension(250, 45));
        btn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        return btn;
    }

    // Entry point — launches the application
    public static void main(String[] args) {
        SwingUtilities.invokeLater(() -> new Main().setVisible(true));
    }
}