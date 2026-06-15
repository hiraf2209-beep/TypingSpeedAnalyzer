
// MODULE 2 — InputProcessor (Queue)
// DSA Used: Queue (implemented using LinkedList)
// Purpose: Stores the words typed by the user in the same order they were
//          typed, so they can be processed one by one in FIFO order
//          (First word typed = First word checked).

import java.util.LinkedList;
import java.util.Queue;

public class InputProcessor {

    private Queue<String> wordQueue = new LinkedList<>();  // Queue follows FIFO order

    // Take the user's typed sentence and add each word into the queue
    public void processInput(String userInput) {
        wordQueue.clear();
        String[] words = userInput.trim().split("\\s+");
        for (String word : words) {
            wordQueue.add(word);  // Enqueue — added to the back of the queue
        }
    }

    // Remove and return the next word from the front of the queue
    public String getNextWord() {
        return wordQueue.poll();  // Dequeue — FIFO order, first word added comes out first
    }

    // Check if all words have been processed
    public boolean isEmpty() {
        return wordQueue.isEmpty();
    }

    // Clear the queue (used before starting a new check)
    public void clear() {
        wordQueue.clear();
    }
}