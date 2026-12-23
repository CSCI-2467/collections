package edu.cscc;

import java.util.HashMap;
import java.util.Map;

/**
 * HashMap core methods.
 * Asset tag -> who has the loaner laptop.
 */
public class DeviceRegistry {
   public static void main(String[] args) {
      Map<String, String> loaners = new HashMap<>();

      loaners.put("LT-101", "Maya");
      loaners.put("LT-102", "Theo");
      String previous = loaners.put("LT-101", "Sam");   // key exists: value replaced
      System.out.println("put() replaced " + previous + " with " + loaners.get("LT-101"));

      loaners.putIfAbsent("LT-102", "Zoe");            // ignored, key exists
      loaners.putIfAbsent("LT-103", "Zoe");            // added
      System.out.println("After putIfAbsent: " + loaners.size() + " entries");

      System.out.println("get(\"LT-999\") = " + loaners.get("LT-999"));
      System.out.println("containsKey(\"LT-103\") = " + loaners.containsKey("LT-103"));
      System.out.println("containsValue(\"Theo\") = " + loaners.containsValue("Theo"));

      loaners.remove("LT-102");                         // Theo returned the laptop
      System.out.println("Checked out tags: " + loaners.keySet());
      System.out.println("Borrowers:        " + loaners.values());

      // Trap: auto-unboxing a missing value
      Map<String, Integer> daysOut = new HashMap<>();
      daysOut.put("LT-101", 3);
      try {
         int days = daysOut.get("LT-999");             // null -> int  => NullPointerException
         System.out.println(days);
      } catch (NullPointerException e) {
         System.out.println("Unboxing null from get(): NullPointerException");
      }
      int safeDays = daysOut.getOrDefault("LT-999", 0);
      System.out.println("getOrDefault: " + safeDays);
   }
}
