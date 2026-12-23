package edu.cscc;

import java.util.ArrayList;
import java.util.List;

/**
 * Enhanced for loop over an array and an ArrayList.
 * Running example: Campus IT Help Desk.
 */
public class EnhancedForDemo {
   public static void main(String[] args) {
      // Enhanced for works on arrays...
      int[] waitMinutes = {4, 12, 7, 3, 9};
      int total = 0;
      for (int minutes : waitMinutes) {
         total += minutes;
      }
      System.out.println("Average wait: " + (double) total / waitMinutes.length + " min");

      // ...and on any Collection
      List<String> techsOnShift = new ArrayList<>();
      techsOnShift.add("Avery");
      techsOnShift.add("Jordan");
      techsOnShift.add("Priya");

      for (String tech : techsOnShift) {
         System.out.println("On shift: " + tech);
      }

      // Local variable type inference: var is inferred as String
      for (var tech : techsOnShift) {
         System.out.println("Badge name: " + tech.toUpperCase());
      }

      // Reassigning the loop variable does NOT change the list
      for (String tech : techsOnShift) {
         tech = "Nobody";
      }
      System.out.println("List after reassigning loop variable: " + techsOnShift);

      // When you need the index (or to replace elements), use a regular for loop
      for (int i = 0; i < techsOnShift.size(); ++i) {
         techsOnShift.set(i, (i + 1) + "-" + techsOnShift.get(i));
      }
      System.out.println("List after indexed set(): " + techsOnShift);
   }
}
