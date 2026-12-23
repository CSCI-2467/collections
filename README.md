# CSCI-2467 Unit 13 – Collections: Example Code

Running example: **Campus IT Help Desk**. All code is original.
Requires Java 17+ (records). Maven is not required: the included Maven wrapper (`mvnw`) downloads Maven 3.9.16 on first use.

## Compile and run

Use `./mvnw` on macOS/Linux, or `mvnw.cmd` on Windows.

```bash
./mvnw compile                                   # compile everything into target/classes
java -cp target/classes edu.cscc.TicketNotes     # replace with any class name below
./mvnw test                                      # run the unit tests
```

All classes are in the `edu.cscc` package, so use the full name (`edu.cscc.TicketNotes`) when running.
Maven compiles every file together, so `TriageQueue`, `CompareToTraps`, and `HelpDeskDay` find `SupportTicket` automatically.

## Slide-to-file map

Mapped by slide title so it works for both decks (the core 45-60 minute deck and the full reference deck). Files marked *full deck only* are optional demos or homework when you teach from the core deck.

| Slide title | File | Topic |
|---|---|---|
| Anatomy of the enhanced for loop | EnhancedForDemo.java | Enhanced for, `var`, loop variable is a copy |
| Never remove inside an enhanced for | ModifyWhileIterating.java | ConcurrentModificationException, `Iterator.remove()`, `removeIf` |
| List and LinkedList; ListIterator: edit while you walk | TicketNotes.java | LinkedList methods, ListIterator `set`/`remove`/`add` |
| Same interface, different costs | ListPerformance.java | ArrayList vs LinkedList benchmark (timings vary by machine) |
| *full deck only*: Trap: List<Integer>.remove(1) | RemoveIndexOrValue.java | `remove(int)` vs `remove(Object)` trap |
| put, get, and what happens on a miss | DeviceRegistry.java | HashMap `put`/`get`/`putIfAbsent`, null-unboxing trap |
| The counting pattern | WordFrequency.java | Counting pattern, `getOrDefault`, `entrySet`, TreeMap order |
| Set and HashSet | UniqueVisitors.java | HashSet booleans; set algebra (homework extension) |
| Your own class in a HashSet: equals + hashCode | BadgeSetDemo.java | `equals` + `hashCode` contract, records |
| Queue: first in, first out | WalkUpLine.java | Queue FIFO, `offer`/`poll`/`peek` vs `add`/`remove` |
| *full deck only*: recently viewed tickets | RecentlyViewed.java | Deque used at both ends |
| Stacks: use a Deque, not Stack | UndoEdits.java | Legacy Stack vs Deque-as-stack, print-order difference |
| *full deck only*: balanced brackets | BracketChecker.java | Balanced brackets with a stack |
| TreeSet: always sorted, easy to navigate | AppointmentSlots.java | TreeSet navigation, HashSet vs TreeSet order |
| Your own class in a TreeSet: Comparable; PriorityQueue: most urgent first | SupportTicket.java, TriageQueue.java | Comparable, PriorityQueue heap vs poll order |
| Your own class in a TreeSet: Comparable | CompareToTraps.java | `compareTo()==0` drops elements; subtraction overflow |
| Key takeaways (homework) | HelpDeskDay.java | Capstone: six collections, one program |

## Notes for the instructor

- `ListPerformance` output drives the chart on the "Same interface, different costs" slide. Run it live; absolute numbers differ, but doubling *n* roughly quadruples the LinkedList `get(i)` time on any machine.

## Capstone extension ideas (Create level)

1. Add `Map<String, List<Integer>> ticketsByStudent`.
2. Make undo actually reverse the last action.
3. Swap `LinkedList` for `ArrayDeque` in the walk-up line. What else had to change? (Nothing.)
