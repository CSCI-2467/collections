package edu.cscc;

import java.util.PriorityQueue;
import java.util.Queue;

/**
 * PriorityQueue: the most urgent ticket is always at the head.
 */
public class TriageQueue {
   public static void main(String[] args) {
      Queue<SupportTicket> triage = new PriorityQueue<>();
      triage.add(new SupportTicket(4821, 3, "Printer jam in library"));
      triage.add(new SupportTicket(4822, 1, "Exam server down"));
      triage.add(new SupportTicket(4823, 4, "Request: second monitor"));
      triage.add(new SupportTicket(4824, 2, "Faculty email not syncing"));
      triage.add(new SupportTicket(4825, 1, "Wi-Fi outage, Nestor Hall"));

      System.out.println("peek(): " + triage.peek());

      // Iteration order is the internal heap layout - NOT priority order
      System.out.println("Enhanced for (heap order):");
      for (SupportTicket t : triage) {
         System.out.println("   " + t);
      }

      // poll() always returns the highest-priority remaining element
      System.out.println("poll() order (priority order):");
      while (!triage.isEmpty()) {
         System.out.println("   " + triage.poll());
      }
      System.out.println("poll() on empty -> " + triage.poll());
   }
}
