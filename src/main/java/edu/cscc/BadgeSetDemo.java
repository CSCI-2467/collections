package edu.cscc;

import java.util.HashSet;
import java.util.Objects;
import java.util.Set;

/**
 * Beyond the chapter: HashSet/HashMap use equals() AND hashCode().
 * A user-defined class must override BOTH or "duplicates" slip in.
 */
public class BadgeSetDemo {

   // No equals/hashCode: two badges with the same id are different objects
   static class NaiveBadge {
      private final String studentId;

      NaiveBadge(String studentId) {
         this.studentId = studentId;
      }
   }

   // equals and hashCode based on the same field
   static class Badge {
      private final String studentId;

      Badge(String studentId) {
         this.studentId = studentId;
      }

      @Override
      public boolean equals(Object other) {
         if (this == other) return true;
         if (!(other instanceof Badge)) return false;
         Badge that = (Badge) other;
         return studentId.equals(that.studentId);
      }

      @Override
      public int hashCode() {
         return Objects.hash(studentId);
      }
   }

   // A record generates equals, hashCode, and toString for you
   record BadgeRecord(String studentId) { }

   public static void main(String[] args) {
      Set<NaiveBadge> naive = new HashSet<>();
      naive.add(new NaiveBadge("S104"));
      naive.add(new NaiveBadge("S104"));
      System.out.println("NaiveBadge set size:  " + naive.size());   // 2 - duplicate slipped in

      Set<Badge> fixed = new HashSet<>();
      fixed.add(new Badge("S104"));
      fixed.add(new Badge("S104"));
      System.out.println("Badge set size:       " + fixed.size());   // 1

      Set<BadgeRecord> records = new HashSet<>();
      records.add(new BadgeRecord("S104"));
      records.add(new BadgeRecord("S104"));
      System.out.println("BadgeRecord set size: " + records.size()); // 1
   }
}
