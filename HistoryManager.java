// MODULE 4 — HistoryManager (LinkedList)
// DSA Used: LinkedList
// Purpose: Stores the result of every test the user takes. A LinkedList is
//          used because the number of tests is not fixed and can keep
//          growing — an Array would need a fixed size in advance.

import java.util.LinkedList;

import java.util.LinkedList;

// DSA Used: LinkedList
// Stores all test results dynamically — no fixed size needed unlike an Array
public class HistoryManager {
    private LinkedList<TestResult> history = new LinkedList<>();

    // Add a new test result at the end of the list
    public void saveResult(TestResult result) {
        history.add(result);
    }

    // Return the full list so HistoryScreen can display all results
    public LinkedList<TestResult> getHistory() {
        return history;
    }

    // Loop through all results and return the one with highest WPM
    public TestResult getBestResult() {
        TestResult best = null;
        for (TestResult r : history) {
            if (best == null || r.getWpm() > best.getWpm()) {
                best = r;
            }
        }
        return best;
    }

    // Used by HistoryScreen to check if any test has been taken yet
    public boolean isEmpty() {
        return history.isEmpty();
    }
}
