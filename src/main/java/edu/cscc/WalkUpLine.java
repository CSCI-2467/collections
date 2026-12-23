package edu.cscc;

import java.util.LinkedList;
import java.util.NoSuchElementException;
import java.util.Queue;

/**
 * Queue (FIFO). The walk-up line at the help desk counter.
 */
public class WalkUpLine {
   public static void main(String[] args) {
      Queue<String> line = new LinkedList<>();     // program to the interface

      line.add("Maya");                             // join at the tail
      line.offer("Theo");
      line.offer("Zoe");
      System.out.println("Line: " + line);
      System.out.println("peek(): next up is " + line.peek());   // look, don't remove

      while (!line.isEmpty()) {
         String student = line.poll();              // leave from the head
         System.out.println("Helping " + student + " (" + line.size() + " still waiting)");
      }

      // Empty queue: two families of methods behave differently
      System.out.println("poll() on empty -> " + line.poll());
      System.out.println("peek() on empty -> " + line.peek());
      try {
         line.remove();
      } catch (NoSuchElementException e) {
         System.out.println("remove() on empty -> NoSuchElementException");
      }
   }
}
