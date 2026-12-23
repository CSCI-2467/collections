package edu.cscc;

import java.util.HashMap;
import java.util.Map;
import java.util.TreeMap;

/**
 * HashMap counting pattern.
 * Which words show up most in today's help desk ticket subjects?
 */
public class WordFrequency {
   public static void main(String[] args) {
      String[] subjects = {
         "wifi down in library", "printer jam", "wifi slow",
         "password reset", "printer offline", "wifi down"
      };

      // Version 1: containsKey (beginner-friendly)
      Map<String, Integer> counts = new HashMap<>();
      for (String subject : subjects) {
         for (String word : subject.split(" ")) {
            if (counts.containsKey(word)) {
               counts.put(word, counts.get(word) + 1);
            } else {
               counts.put(word, 1);
            }
         }
      }

      // Version 2: getOrDefault (one line, same result)
      Map<String, Integer> counts2 = new HashMap<>();
      for (String subject : subjects) {
         for (String word : subject.split(" ")) {
            counts2.put(word, counts2.getOrDefault(word, 0) + 1);
         }
      }

      System.out.println("Same result? " + counts.equals(counts2));
      System.out.println("HashMap order (not guaranteed): " + counts);
      System.out.println("TreeMap order (sorted by key):  " + new TreeMap<>(counts));

      // Iterate key/value pairs together with entrySet()
      for (Map.Entry<String, Integer> entry : counts.entrySet()) {
         if (entry.getValue() >= 2) {
            System.out.println(entry.getKey() + " -> " + entry.getValue());
         }
      }
   }
}
