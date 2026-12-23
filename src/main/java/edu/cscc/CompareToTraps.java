package edu.cscc;

import java.util.Set;
import java.util.TreeSet;

/**
 * Beyond the chapter: two compareTo() traps.
 *  1. compareTo() returning 0 means "duplicate" to a TreeSet - elements silently vanish.
 *  2. Subtraction (a - b) can overflow; Integer.compare(a, b) cannot.
 */
public class CompareToTraps {

   static class SeverityOnlyTicket implements Comparable<SeverityOnlyTicket> {
      final int id;
      final int severity;
      SeverityOnlyTicket(int id, int severity) { this.id = id; this.severity = severity; }

      @Override
      public int compareTo(SeverityOnlyTicket other) {
         return Integer.compare(severity, other.severity);      // ignores id!
      }

      @Override
      public String toString() { return "#" + id + "[S" + severity + "]"; }
   }

   public static void main(String[] args) {
      Set<SeverityOnlyTicket> open = new TreeSet<>();
      System.out.println(open.add(new SeverityOnlyTicket(4822, 1)));   // true
      System.out.println(open.add(new SeverityOnlyTicket(4825, 1)));   // false - "same" as 4822
      System.out.println("TreeSet kept: " + open);

      Set<SupportTicket> fixed = new TreeSet<>();
      fixed.add(new SupportTicket(4822, 1, "Exam server down"));
      fixed.add(new SupportTicket(4825, 1, "Wi-Fi outage"));
      System.out.println("With id tie-breaker: " + fixed.size() + " tickets");

      int big = 2_000_000_000;
      int negative = -2_000_000_000;
      System.out.println("big - negative          = " + (big - negative) + "  (overflow: says big < negative)");
      System.out.println("Integer.compare(big, negative) = " + Integer.compare(big, negative));
   }
}
