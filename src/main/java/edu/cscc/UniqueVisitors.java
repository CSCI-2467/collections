package edu.cscc;

import java.util.HashSet;
import java.util.Set;
import java.util.TreeSet;

/**
 * HashSet: unique elements, boolean return values, and set algebra.
 * Which students visited the help desk?
 */
public class UniqueVisitors {
   public static void main(String[] args) {
      String[] mondaySwipes = {"S104", "S221", "S104", "S350", "S221", "S104"};

      Set<String> monday = new HashSet<>();
      for (String id : mondaySwipes) {
         boolean isNew = monday.add(id);              // false when id is already in the set
         System.out.println("swipe " + id + (isNew ? "  -> new visitor" : "  -> repeat (ignored)"));
      }
      System.out.println("Swipes: " + mondaySwipes.length + ", unique visitors: " + monday.size());
      System.out.println("contains(\"S350\")? " + monday.contains("S350"));

      Set<String> tuesday = new HashSet<>();
      tuesday.add("S221");
      tuesday.add("S350");
      tuesday.add("S477");

      // Set algebra (beyond the chapter) - always work on a COPY so the originals survive
      Set<String> either = new HashSet<>(monday);
      either.addAll(tuesday);                         // union

      Set<String> both = new HashSet<>(monday);
      both.retainAll(tuesday);                        // intersection

      Set<String> mondayOnly = new HashSet<>(monday);
      mondayOnly.removeAll(tuesday);                  // difference

      // TreeSet copies only to print in a predictable order
      System.out.println("Union        (either day): " + new TreeSet<>(either));
      System.out.println("Intersection (both days):  " + new TreeSet<>(both));
      System.out.println("Difference   (Mon only):   " + new TreeSet<>(mondayOnly));
   }
}
