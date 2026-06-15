// MODEL CLASS — TestResult
// Purpose: A simple data holder that stores the result of one typing test.
//          Used by HistoryManager (LinkedList) to keep a record of all tests.

// Stores the result of one typing test — used by HistoryManager to keep record of all tests
public class TestResult {
    private int wpm;           // Words per minute — typing speed
    private double accuracy;   // Accuracy percentage
    private int correctWords;  // Total correctly typed words
    private int wrongWords;    // Total incorrectly typed words

    public TestResult(int wpm, double accuracy, int correctWords, int wrongWords) {
        this.wpm = wpm;
        this.accuracy = accuracy;
        this.correctWords = correctWords;
        this.wrongWords = wrongWords;
    }

    // Getters — follow OOP encapsulation principle
    public int getWpm() { return wpm; }
    public double getAccuracy() { return accuracy; }
    public int getCorrectWords() { return correctWords; }
    public int getWrongWords() { return wrongWords; }

    // Returns a readable one-line summary for display in History screen
    @Override
    public String toString() {
        return "WPM: " + wpm + "  |  Accuracy: " + String.format("%.1f", accuracy) + "%"
                + "  |  Correct: " + correctWords + "  |  Wrong: " + wrongWords;
    }
}