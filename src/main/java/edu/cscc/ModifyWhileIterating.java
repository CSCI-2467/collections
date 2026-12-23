package edu.cscc;

import java.util.ArrayList;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.List;

/**
 * Beyond the chapter: removing elements while iterating.
 * The enhanced for loop hides an Iterator; changing the list behind its back fails fast.
 */
public class ModifyWhileIterating {
   public static void main(String[] args) {
      List<String> statuses = buildStatuses();

      // WRONG: remove() on the list inside an enhanced for loop
      try {
         for (String status : statuses) {
            if (status.equals("CLOSED")) {
               statuses.remove(status);
            }
         }
      } catch (ConcurrentModificationException e) {
         System.out.println("Enhanced for + list.remove(): " + e.getClass().getSimpleName());
      }

      // FIX 1: use the Iterator's own remove()
      statuses = buildStatuses();
      Iterator<String> iter = statuses.iterator();
      while (iter.hasNext()) {
         if (iter.next().equals("CLOSED")) {
            iter.remove();
         }
      }
      System.out.println("Iterator.remove(): " + statuses);

      // FIX 2 (preview of lambdas): removeIf
      statuses = buildStatuses();
      statuses.removeIf(status -> status.equals("CLOSED"));
      System.out.println("removeIf():        " + statuses);
   }

   private static List<String> buildStatuses() {
      List<String> statuses = new ArrayList<>();
      statuses.add("OPEN");
      statuses.add("CLOSED");
      statuses.add("OPEN");
      statuses.add("CLOSED");
      statuses.add("OPEN");
      return statuses;
   }
}
