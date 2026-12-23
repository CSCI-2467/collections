package edu.cscc;

import java.util.ArrayList;
import java.util.List;

/**
 * Beyond the chapter: List<Integer>.remove(1) removes by INDEX, not by value.
 */
public class RemoveIndexOrValue {
   public static void main(String[] args) {
      List<Integer> windowNumbers = new ArrayList<>();
      windowNumbers.add(3);
      windowNumbers.add(7);
      windowNumbers.add(1);

      List<Integer> copy = new ArrayList<>(windowNumbers);

      windowNumbers.remove(1);                    // remove(int index)  -> removes 7
      System.out.println("remove(1):                 " + windowNumbers);

      copy.remove(Integer.valueOf(1));            // remove(Object o)   -> removes the value 1
      System.out.println("remove(Integer.valueOf(1)): " + copy);
   }
}
