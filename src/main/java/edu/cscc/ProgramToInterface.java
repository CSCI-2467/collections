package edu.cscc;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/**
 * Program to the interface: declare variables AND parameters with the interface type.
 */
public class ProgramToInterface {
   public static void main(String[] args) {
      // Concrete type on the left
      LinkedList<String> concreteNotes = new LinkedList<String>();
      concreteNotes.add("Ticket #4821 opened");

      // Interface type on the left; diamond <> infers <String>
      List<String> notes = new LinkedList<>();
      notes.add("Ticket #4821 opened");

      List<String> arrayStatuses = new ArrayList<>();
      arrayStatuses.add("OPEN");
      arrayStatuses.add("CLOSED");
      arrayStatuses.add("OPEN");

      List<String> linkedStatuses = new LinkedList<>();
      linkedStatuses.add("OPEN");
      linkedStatuses.add("CLOSED");

      // A List parameter accepts any List implementation
      System.out.println("ArrayList open:  " + countOpen(arrayStatuses));
      System.out.println("LinkedList open: " + countOpen(linkedStatuses));
   }

   static int countOpen(List<String> statuses) {
      int open = 0;
      for (String s : statuses) {
         if (s.equals("OPEN")) { ++open; }
      }
      return open;
   }
}
