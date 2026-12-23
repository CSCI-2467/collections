package edu.cscc;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.Stack;

/**
 * Stack (LIFO): undo for edits to a ticket's status.
 * Shows the legacy Stack class, then the recommended Deque replacement.
 */
public class UndoEdits {
   public static void main(String[] args) {
      // Legacy java.util.Stack
      Stack<String> history = new Stack<>();
      history.push("NEW");
      history.push("ASSIGNED");
      history.push("WAITING ON USER");
      System.out.println("Stack peek(): " + history.peek());
      System.out.println("Undo -> pop(): " + history.pop());
      System.out.println("Now: " + history.peek() + "  size: " + history.size());

      // Recommended: Deque as a stack (same method names)
      Deque<String> undo = new ArrayDeque<>();
      undo.push("NEW");
      undo.push("ASSIGNED");
      undo.push("WAITING ON USER");
      undo.push("RESOLVED");
      while (undo.size() > 1) {
         System.out.println("Undo " + undo.pop() + " -> back to " + undo.peek());
      }

      // Same data, different print order: Stack prints bottom->top, Deque prints top->bottom
      Stack<Integer> s = new Stack<>();
      Deque<Integer> d = new ArrayDeque<>();
      for (int i = 1; i <= 3; ++i) {
         s.push(i);
         d.push(i);
      }
      System.out.println("Stack toString: " + s + "   Deque toString: " + d);
   }
}
