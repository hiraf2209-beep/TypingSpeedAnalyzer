// TEST SCREEN — GUI Screen 2
// This screen shows the paragraph to type, takes user input, runs a timer,
// and calculates the result when the user submits.
import javax.swing.*;
import java.awt.*;
import java.awt.event.*;

// GUI Screen 2 — Shows paragraph, takes user input, runs timer, calculates result on submit
public class TestScreen extends JFrame {

    private TextManager textManager = new TextManager();         // Array — stores paragraph words
    private InputProcessor inputProcessor = new InputProcessor(); // Queue — processes typed words in order
    private ErrorTracker errorTracker = new ErrorTracker();       // HashMap — tracks mistyped words
    private UndoManager undoManager = new UndoManager();          // Stack — handles backspace (LIFO)
    private HistoryManager historyManager;                        // LinkedList — shared history across screens

    private JLabel paragraphLabel;
    private JTextArea inputArea;
    private JLabel timerLabel;
    private Timer swingTimer;
    private int secondsElapsed = 0;
    private boolean testStarted = false;

    public TestScreen(HistoryManager historyManager) {
        this.historyManager = historyManager;

        textManager.loadRandomText();  // Pick a random paragraph for this test

        setTitle("Typing Speed Test");
        setSize(600, 450);
        setDefaultCloseOperation(JFrame.DISPOSE_ON_CLOSE);
        setLocationRelativeTo(null);
        setResizable(false);

        JPanel panel = new JPanel();
        panel.setBackground(new Color(20, 20, 40));
        panel.setLayout(new BorderLayout(10, 10));
        panel.setBorder(BorderFactory.createEmptyBorder(20, 30, 20, 30));

        // Instruction at the top
        JLabel title = new JLabel("Type the paragraph below:", JLabel.CENTER);
        title.setFont(new Font("Arial", Font.BOLD, 16));
        title.setForeground(new Color(100, 200, 255));
        panel.add(title, BorderLayout.NORTH);

        JPanel centerPanel = new JPanel(new GridLayout(3, 1, 0, 10));
        centerPanel.setBackground(new Color(20, 20, 40));

        // Paragraph display — user must type this text
        paragraphLabel = new JLabel("<html><body style='width:500px; padding:5px'>"
                + textManager.getFullText() + "</body></html>");
        paragraphLabel.setFont(new Font("Arial", Font.PLAIN, 15));
        paragraphLabel.setForeground(Color.WHITE);
        paragraphLabel.setOpaque(true);
        paragraphLabel.setBackground(new Color(40, 40, 70));
        paragraphLabel.setBorder(BorderFactory.createEmptyBorder(10, 10, 10, 10));
        centerPanel.add(paragraphLabel);

        JLabel inputLabel = new JLabel("Your Input (start typing to begin timer):");
        inputLabel.setForeground(Color.LIGHT_GRAY);
        inputLabel.setFont(new Font("Arial", Font.PLAIN, 13));
        centerPanel.add(inputLabel);

        // Text area where user types the paragraph
        inputArea = new JTextArea(3, 40);
        inputArea.setFont(new Font("Arial", Font.PLAIN, 14));
        inputArea.setBackground(new Color(50, 50, 80));
        inputArea.setForeground(Color.WHITE);
        inputArea.setCaretColor(Color.WHITE);
        inputArea.setLineWrap(true);
        inputArea.setWrapStyleWord(true);
        inputArea.setBorder(BorderFactory.createEmptyBorder(8, 8, 8, 8));
        centerPanel.add(new JScrollPane(inputArea));

        panel.add(centerPanel, BorderLayout.CENTER);

        JPanel bottomPanel = new JPanel(new FlowLayout(FlowLayout.CENTER, 20, 5));
        bottomPanel.setBackground(new Color(20, 20, 40));

        // Timer label — updates every second
        timerLabel = new JLabel("Time: 0s");
        timerLabel.setFont(new Font("Arial", Font.BOLD, 16));
        timerLabel.setForeground(new Color(255, 200, 0));
        bottomPanel.add(timerLabel);

        JButton submitBtn = new JButton("Submit");
        submitBtn.setFont(new Font("Arial", Font.BOLD, 14));
        submitBtn.setBackground(new Color(0, 153, 76));
        submitBtn.setForeground(Color.WHITE);
        submitBtn.setFocusPainted(false);
        submitBtn.setBorderPainted(false);
        submitBtn.setPreferredSize(new Dimension(130, 40));
        submitBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bottomPanel.add(submitBtn);

        JButton backBtn = new JButton("Back");
        backBtn.setFont(new Font("Arial", Font.BOLD, 14));
        backBtn.setBackground(new Color(100, 100, 100));
        backBtn.setForeground(Color.WHITE);
        backBtn.setFocusPainted(false);
        backBtn.setBorderPainted(false);
        backBtn.setPreferredSize(new Dimension(110, 40));
        backBtn.setCursor(new Cursor(Cursor.HAND_CURSOR));
        bottomPanel.add(backBtn);

        panel.add(bottomPanel, BorderLayout.SOUTH);

        // Swing timer — increments secondsElapsed every 1000ms
        swingTimer = new Timer(1000, e -> {
            secondsElapsed++;
            timerLabel.setText("Time: " + secondsElapsed + "s");
        });

        // KeyListener — starts timer on first keypress, tracks chars via UndoManager (Stack)
        inputArea.addKeyListener(new KeyAdapter() {
            @Override
            public void keyTyped(KeyEvent e) {
                char c = e.getKeyChar();
                if (!testStarted && c != KeyEvent.VK_BACK_SPACE) {
                    testStarted = true;
                    swingTimer.start();
                }
                // UndoManager (Stack) tracks every character typed — LIFO order for backspace
                if (c == KeyEvent.VK_BACK_SPACE) {
                    undoManager.backspace();  // Pop last character from stack
                } else {
                    undoManager.typeChar(c);  // Push character onto stack
                }
            }
        });

        submitBtn.addActionListener(e -> submitTest());

        // Back — stop timer and return to menu with history preserved
        backBtn.addActionListener(e -> {
            swingTimer.stop();
            dispose();
            new Main(historyManager).setVisible(true);
        });

        add(panel);
    }

    // Calculates WPM and accuracy, saves result, opens ResultScreen
    private void submitTest() {
        swingTimer.stop();

        String userInput = inputArea.getText().trim();
        if (userInput.isEmpty()) {
            JOptionPane.showMessageDialog(this, "Please type something first!", "Warning", JOptionPane.WARNING_MESSAGE);
            swingTimer.start();
            return;
        }

        // InputProcessor (Queue) loads typed words in FIFO order for comparison
        inputProcessor.processInput(userInput);
        errorTracker.clear();
        undoManager.clear();

        String[] originalWords = textManager.getWords();
        int correct = 0, wrong = 0;

        // Compare each typed word with the original word at same position
        for (int i = 0; i < originalWords.length; i++) {
            String typed = inputProcessor.getNextWord();  // Dequeue next typed word
            if (typed == null) break;

            if (typed.equals(originalWords[i])) {
                correct++;
            } else {
                wrong++;
                errorTracker.recordError(originalWords[i]);  // Record in HashMap
            }
        }

        // WPM = correct words typed per minute
        double minutes = secondsElapsed / 60.0;
        int wpm = (minutes > 0) ? (int) (correct / minutes) : 0;

        // Accuracy = percentage of correct words out of total original words
        double accuracy = (originalWords.length > 0)
                ? (correct * 100.0 / originalWords.length) : 0;

        // Save result to LinkedList history
        TestResult result = new TestResult(wpm, accuracy, correct, wrong);
        historyManager.saveResult(result);

        dispose();
        new ResultScreen(result, errorTracker, historyManager).setVisible(true);
    }
}