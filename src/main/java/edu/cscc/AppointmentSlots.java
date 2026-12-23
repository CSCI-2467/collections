package edu.cscc;

import java.util.HashSet;
import java.util.Iterator;
import java.util.Set;
import java.util.TreeSet;

/**
 * TreeSet: sorted, unique, and navigable.
 * Open appointment slots stored as 24-hour clock ints (930 = 9:30).
 */
public class AppointmentSlots {
   public static void main(String[] args) {
      TreeSet<Integer> open = new TreeSet<>();
      int[] slots = {1400, 930, 1100, 1530, 1000, 1300, 930};
      for (int slot : slots) {
         open.add(slot);                                 // duplicate 930 ignored
      }
      System.out.println("Open slots (always sorted): " + open);
      System.out.println("first(): " + open.first() + "   last(): " + open.last());

      int now = 1015;
      System.out.println("Next slot after " + now + ": higher() = " + open.higher(now));
      System.out.println("Latest slot before " + now + ": lower() = " + open.lower(now));
      System.out.println("ceiling(1100) = " + open.ceiling(1100) + "   higher(1100) = " + open.higher(1100));

      System.out.println("Morning   headSet(1200)       = " + open.headSet(1200));
      System.out.println("Afternoon tailSet(1200)       = " + open.tailSet(1200));
      System.out.println("Window    subSet(1000, 1400)  = " + open.subSet(1000, 1400));

      open.remove(1100);                                 // slot got booked
      System.out.print("Latest first (descendingIterator): ");
      Iterator<Integer> iter = open.descendingIterator();
      while (iter.hasNext()) {
         System.out.print(iter.next() + " ");
      }
      System.out.println();

      // HashSet vs TreeSet: same elements, different iteration order
      String[] buildings = {"Nestor", "Aquinas", "Davidson", "Workforce", "Columbus"};
      Set<String> hashed = new HashSet<>();
      Set<String> sorted = new TreeSet<>();
      for (String b : buildings) {
         hashed.add(b);
         sorted.add(b);
      }
      System.out.println("HashSet: " + hashed);
      System.out.println("TreeSet: " + sorted);
   }
}
