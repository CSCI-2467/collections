package edu.cscc;

import java.util.LinkedList;
import java.util.List;
import java.util.ListIterator;

/**
 * LinkedList basics and ListIterator.
 * A help desk ticket keeps a work log of note lines.
 */
public class TicketNotes {
   public static void main(String[] args) {
      List<String> notes = new LinkedList<>();
      notes.add("User cannot join campus Wi-Fi");      // add to end
      notes.add("password: Buckeye2026!");
      notes.add("");
      notes.add("Reset network profile");
      notes.add(0, "Ticket #4821 opened");             // insert at index 0

      System.out.println("get(1): " + notes.get(1));
      String old = notes.set(4, "Reset network profile; user reconnected");
      System.out.println("set(4, ...) replaced: " + old);
      printNotes("Before cleanup", notes);

      // ListIterator: walk once, fix lines in place
      ListIterator<String> iter = notes.listIterator();
      while (iter.hasNext()) {
         String line = iter.next();
         if (line.startsWith("password:")) {
            iter.set("[REDACTED]");                   // replace last element returned by next()
         } else if (line.isBlank()) {
            iter.remove();                            // remove last element returned by next()
         }
      }
      iter.add("Ticket #4821 closed");                // insert at the iterator's position (the end)

      printNotes("After cleanup", notes);
      System.out.println("size(): " + notes.size());
   }

   private static void printNotes(String title, List<String> notes) {
      System.out.println(title + ":");
      int lineNum = 1;
      for (String line : notes) {
         System.out.println("  " + lineNum + ". " + line);
         ++lineNum;
      }
   }
}
