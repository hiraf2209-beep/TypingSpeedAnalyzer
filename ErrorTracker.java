
// MODULE 5 — ErrorTracker (HashMap)
// DSA Used: HashMap
// Purpose: Stores each mistyped word along with how many times it was
//          mistyped. A HashMap gives fast (O(1)) lookup — given a word,
//          we can instantly check/update its mistake count.

import java.util.HashMap;
import java.util.Map;

public class ErrorTracker {

    private HashMap<String, Integer> errors = new HashMap<>();  // Key = word, Value = number of times mistyped

    // Record a mistyped word (increase its count, or add it with count 1)
    public void recordError(String word) {
        if (errors.containsKey(word)) {
            errors.put(word, errors.get(word) + 1);  // Already exists — increase count
        } else {
            errors.put(word, 1);  // First time this word is mistyped
        }
    }

    // Build a readable summary of all mistyped words for display
    public String getErrorSummary() {
        if (errors.isEmpty()) {
            return "No mistakes!";
        }
        StringBuilder sb = new StringBuilder();
        for (Map.Entry<String, Integer> entry : errors.entrySet()) {
            sb.append("\"").append(entry.getKey()).append("\" -> ")
                    .append(entry.getValue()).append(" time(s)\n");
        }
        return sb.toString();
    }

    // Reset the error tracker before a new test
    public void clear() {
        errors.clear();
    }
}