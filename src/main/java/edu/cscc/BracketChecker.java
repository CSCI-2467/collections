package edu.cscc;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Classic stack application: are the brackets in a config/JSON snippet balanced?
 */
public class BracketChecker {
   public static void main(String[] args) {
      String[] samples = {
              """
                  { "user": "maya", "roles": ["tech", "lead"] }""",
         "if (list.get(i] > 0)",
         "{ [ ( ) ]",
      };
      for (String sample : samples) {
         System.out.println((isBalanced(sample) ? "BALANCED   " : "UNBALANCED ") + sample);
      }
   }

   public static boolean isBalanced(String text) {
      Deque<Character> open = new ArrayDeque<>();
      for (char c : text.toCharArray()) {
         if (c == '(' || c == '[' || c == '{') {
            open.push(c);                                   // remember what must close next
         }
         else if (c == ')' || c == ']' || c == '}') {
            if (open.isEmpty() || !matches(open.pop(), c)) {
               return false;                                // closer with no opener, or wrong kind
            }
         }
      }
      return open.isEmpty();                                // leftovers = never closed
   }

   private static boolean matches(char opener, char closer) {
      return (opener == '(' && closer == ')')
          || (opener == '[' && closer == ']')
          || (opener == '{' && closer == '}');
   }
}
