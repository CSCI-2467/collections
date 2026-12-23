package edu.cscc;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.Map;
import java.util.PriorityQueue;
import java.util.Queue;
import java.util.Set;
import java.util.TreeSet;

/**
 * Capstone: one help desk shift, one collection per job.
 * <p>
 *   Queue          walk-up line (first come, first served)
 *   Set            unique students served today
 *   Map            ticket lookup by id
 *   PriorityQueue  triage: most urgent ticket first
 *   TreeSet        open appointment slots, sorted
 *   Deque (stack)  undo log of actions
 */
public class HelpDeskDay {
   private final Queue<String> walkUps = new LinkedList<>();
   private final Set<String> studentsServed = new HashSet<>();
   private final Map<Integer, SupportTicket> ticketsById = new HashMap<>();
   private final PriorityQueue<SupportTicket> triage = new PriorityQueue<>();
   private final TreeSet<Integer> openSlots = new TreeSet<>();
   private final Deque<String> actionLog = new ArrayDeque<>();
   private int nextTicketId = 5001;

   public static void main(String[] args) {
      HelpDeskDay desk = new HelpDeskDay();
      desk.addSlots(900, 1000, 1100, 1400, 1500);

      desk.arrive("S104");
      desk.arrive("S221");
      desk.arrive("S104");                         // same student, second visit

      desk.serveNext(3, "Printer jam");
      desk.serveNext(1, "Cannot submit exam");
      desk.serveNext(2, "Email not syncing");

      System.out.println("Unique students served: " + desk.studentsServed.size());
      System.out.println("Lookup #5002: " + desk.ticketsById.get(5002));
      System.out.println("Next appointment after 10:15 -> " + desk.bookNextSlot(1015));

      System.out.println("Work tickets in priority order:");
      while (!desk.triage.isEmpty()) {
         System.out.println("   " + desk.triage.poll());
      }
      System.out.println("Undo last action: " + desk.actionLog.pop());
   }

   private void addSlots(int... slots) {
      for (int slot : slots) {
         openSlots.add(slot);
      }
   }

   private void arrive(String studentId) {
      walkUps.offer(studentId);
      actionLog.push("arrive " + studentId);
   }

   private void serveNext(int severity, String summary) {
      String studentId = walkUps.poll();
      if (studentId == null) {
         System.out.println("Nobody waiting.");
         return;
      }
      studentsServed.add(studentId);
      SupportTicket ticket = new SupportTicket(nextTicketId, severity, summary + " (" + studentId + ")");
      ++nextTicketId;
      ticketsById.put(ticket.getId(), ticket);
      triage.add(ticket);
      actionLog.push("open #" + ticket.getId());
   }

   private Integer bookNextSlot(int afterTime) {
      Integer slot = openSlots.higher(afterTime);  // null if no later slot
      if (slot != null) {
         openSlots.remove(slot);
         actionLog.push("book " + slot);
      }
      return slot;
   }
}
