package edu.cscc;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Beyond the chapter: why an indexed loop over a LinkedList is slow.
 * Times three ways of visiting every element. Results vary by machine; the SHAPE is the lesson.
 */
public class ListPerformance {
   public static void main(String[] args) {
      int[] sizes = {10_000, 20_000, 40_000, 80_000};
      warmUp();
      System.out.println("n, ArrayList get(i) ms, LinkedList get(i) ms, LinkedList enhanced-for ms");
      for (int n : sizes) {
         List<Integer> arrayList = fill(new ArrayList<>(), n);
         List<Integer> linkedList = fill(new LinkedList<>(), n);
         System.out.printf("%d, %.2f, %.2f, %.2f%n", n,
               timeIndexed(arrayList), timeIndexed(linkedList), timeEnhanced(linkedList));
      }
   }

   private static List<Integer> fill(List<Integer> list, int n) {
      for (int i = 0; i < n; ++i) {
         list.add(i);
      }
      return list;
   }

   private static double timeIndexed(List<Integer> list) {
      long start = System.nanoTime();
      long sum = 0;
      for (int i = 0; i < list.size(); ++i) {
         sum += list.get(i);              // LinkedList: walks from an end every time
      }
      long elapsed = System.nanoTime() - start;
      if (sum < 0) System.out.println(sum);  // keep JIT from discarding the loop
      return elapsed / 1_000_000.0;
   }

   private static double timeEnhanced(List<Integer> list) {
      long start = System.nanoTime();
      long sum = 0;
      for (int value : list) {
         sum += value;                     // iterator just follows the next link
      }
      long elapsed = System.nanoTime() - start;
      if (sum < 0) System.out.println(sum);
      return elapsed / 1_000_000.0;
   }

   private static void warmUp() {
      for (int i = 0; i < 5; ++i) {
         timeIndexed(fill(new LinkedList<>(), 5_000));
         timeIndexed(fill(new ArrayList<>(), 5_000));
         timeEnhanced(fill(new LinkedList<>(), 5_000));
      }
   }
}
