package edu.cscc;

import java.util.ArrayDeque;
import java.util.Deque;

/**
 * Deque used at BOTH ends: a "recently viewed tickets" list capped at 3.
 * Newest goes on the front; oldest falls off the back.
 */
public class RecentlyViewed {
   private static final int MAX_RECENT = 3;
   private static Deque<Integer> recent = new ArrayDeque<>();

   public static void main(String[] args) {
      int[] views = {4821, 4830, 4821, 4902, 4977};
      for (int ticketId : views) {
         view(ticketId);
         System.out.println("viewed #" + ticketId + "  recent: " + recent);
      }
      System.out.println("peekFirst() newest: " + recent.peekFirst());
      System.out.println("peekLast()  oldest: " + recent.peekLast());
   }

   private static void view(int ticketId) {
      recent.remove(ticketId);          // remove(Object): drop it if already present
      recent.addFirst(ticketId);        // newest at the head
      if (recent.size() > MAX_RECENT) {
         recent.removeLast();           // oldest leaves from the tail
      }
   }
}
