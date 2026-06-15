// MODULE 3 — UndoManager (Stack)
// DSA Used: Stack
// Purpose: Keeps track of typed characters so that pressing Backspace
//          removes the most recently typed character first (LIFO order).

import java.util.Stack;

public class UndoManager {

    private Stack<Character> typedChars = new Stack<>();  // Stack follows LIFO order

    // Called when the user types a character — push it onto the stack
    public void typeChar(char c) {
        typedChars.push(c);
    }

    // Called when the user presses Backspace — remove the last character
    public void backspace() {
        if (!typedChars.isEmpty()) {
            typedChars.pop();  // LIFO — last character typed is removed first
        }
    }

    // Build and return the current word from the characters in the stack
    public String getCurrentWord() {
        StringBuilder sb = new StringBuilder();
        for (char c : typedChars) {
            sb.append(c);
        }
        return sb.toString();
    }

    // Clear the stack to start typing a new word
    public void clear() {
        typedChars.clear();
    }
}
