
// MODULE 1 — TextManager (Array)
// DSA Used: Array
// Purpose: Stores the paragraph as an array of words so each word can be
//          accessed quickly by its index when comparing with user input.

public class TextManager {

    private String[] originalWords;  // Array that stores the words of the current paragraph

    // A fixed set of sample paragraphs for the typing test
    private String[] paragraphs = {
            "The quick brown fox jumps over the lazy dog",
            "Practice makes a man perfect in every skill",
            "Java is a powerful programming language used worldwide",
            "Data structures help us organize and manage data efficiently",
            "Typing speed improves with regular daily practice sessions"
    };

    // Pick a random paragraph and split it into words (stored in the array)
    public void loadRandomText() {
        int index = (int) (Math.random() * paragraphs.length);
        String text = paragraphs[index];
        originalWords = text.split(" ");  // Split sentence into an array of words
    }

    // Join the array back into a single sentence (used for display)
    public String getFullText() {
        return String.join(" ", originalWords);
    }

    // Return the word array so it can be used for comparison in other classes
    public String[] getWords() {
        return originalWords;
    }
}