package edu.cscc;

/**
 * A help desk ticket ordered by severity (1 = critical ... 4 = low),
 * then by ticket id so that no two different tickets compare as equal.
 */
public class SupportTicket implements Comparable<SupportTicket> {
   private final int id;
   private final int severity;
   private final String summary;

   public SupportTicket(int id, int severity, String summary) {
      this.id = id;
      this.severity = severity;
      this.summary = summary;
   }

   public int getId() { return id; }
   public int getSeverity() { return severity; }
   public String getSummary() { return summary; }

   @Override
   public int compareTo(SupportTicket other) {
      int result = Integer.compare(severity, other.severity);   // lower number = more urgent
      if (result == 0) {
         result = Integer.compare(id, other.id);                 // tie-breaker: older ticket first
      }
      return result;
   }

   @Override
   public String toString() {
      return "#" + id + " [S" + severity + "] " + summary;
   }
}
