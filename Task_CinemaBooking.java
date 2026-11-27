import java.util.*;

/*
=======================================================================
TASK: Cinema Seat Booking  -  a HashMap with your own class as the key
=======================================================================

A cinema hall has rows A to E, with seats 1 to 6 in each row.
You will store the bookings in a HashMap:

    key   = Seat     (a class you finish below, for example B5)
    value = String   (the name of the customer who booked it)

STEP 1  Complete Parts A to G in main(). Each part says what to print.
STEP 2  Run the program BEFORE writing equals() and hashCode().
        Some results will be wrong. That is expected - write down which ones.
STEP 3  Write equals() and hashCode() in the Seat class.
STEP 4  Run it again and compare with the EXPECTED OUTPUT below.
STEP 5  Answer the questions at the bottom of this file.

RULES
- Every time you use a seat, create a NEW object: new Seat('B', 5).
    A real program works the same way: when a customer types "B5",
    the program makes a new Seat object for it.
- Do not change printChart().

EXPECTED OUTPUT (after STEP 3)
The order inside { } may be different in your output. HashMap has no order.

Bookings:           {A1=Ali, C3=Mona, A2=Sara, B5=Omar}
Who booked C3:      Mona
Is A2 taken:        true
Is E6 taken:        false
Youssef -> B5:      refused, taken by Omar
After Ali moved:    {C3=Mona, A2=Sara, B5=Omar, D2=Ali}
Hana -> E1:         refused, seat is broken
Seats booked:       4

        1  2  3  4  5  6
A    .  X  .  .  .  .
B    .  .  .  .  X  .
C    .  .  X  .  .  .
D    .  X  .  .  .  .
E    #  #  .  .  .  .
*/

class Task_CinemaBooking {

    // A seat in the cinema hall, for example B5 = row B, seat number 5.
    // static so that main() can create Seat objects directly.
    static class Seat {
        final char row; // 'A' to 'E'
        final int number; // 1 to 6

        Seat(char row, int number) {
            this.row = row;
            this.number = number;
        }

        @Override
        public String toString() {
            return "" + row + number;
        }

        @Override
        public boolean equals(Object o) {
            if (this == o)
                return true;

            if (!(o instanceof Seat))
                return false;

            Seat seat = (Seat) o;

            return row == seat.row && number == seat.number;
        }

    @Override
        public int hashCode() {
            return Objects.hash(row, number);
        }
    }

    public static void main(String[] args) {

        // Key = Seat, Value = name of the customer who booked it
        HashMap<Seat, String> bookings = new HashMap<>();
        HashSet<Seat> broken = new HashSet<>();
        bookings.put(new Seat('A', 1), "Ali");
        bookings.put(new Seat('A', 2), "Sara");
        bookings.put(new Seat('B', 5), "Omar");
        bookings.put(new Seat('C', 3), "Mona");

        System.out.println("Bookings: " + bookings);

        System.out.println("Who booked C3: " + bookings.get(new Seat('C', 3)));

        System.out.println("Is A2 taken: " + bookings.containsKey(new Seat('A', 2)));
        System.out.println("Is E6 taken: " + bookings.containsKey(new Seat('E', 6)));

        String previous = bookings.putIfAbsent(new Seat('B', 5), "Youssef");

        if (previous == null) {
            System.out.println("Youssef -> B5: booked");
        } else {
            System.out.println("Youssef -> B5: refused, taken by " + previous);
        }

        bookings.remove(new Seat('A', 1));

        bookings.put(new Seat('D', 2), "Ali");

        System.out.println("After Ali moved: " + bookings);

        broken.add(new Seat('E', 1));
        broken.add(new Seat('E', 2));

        if (broken.contains(new Seat('E', 1))) {
            System.out.println("Hana -> E1: refused, seat is broken");
        } else {
            bookings.put(new Seat('E', 1), "Hana");
            System.out.println("Hana -> E1: booked");
        }

        System.out.println("Seats booked: " + bookings.size());

        // GIVEN - prints the seating chart
        System.out.println();
        printChart(bookings, broken);
    }

    // GIVEN - do not change. Prints the hall: X = booked # = broken . = free
    static void printChart(HashMap<Seat, String> bookings, HashSet<Seat> broken) {
        System.out.println("     1  2  3  4  5  6");
        for (char row = 'A'; row <= 'E'; row++) {
            System.out.print(row + "  ");
            for (int number = 1; number <= 6; number++) {
                Seat seat = new Seat(row, number);
                if (bookings.containsKey(seat)) {
                    System.out.print("  X");
                } else if (broken.contains(seat)) {
                    System.out.print("  #");
                } else {
                    System.out.print("  .");
                }
            }
            System.out.println();
        }
    }
}

/*
 * QUESTIONS - write your answers here
 * 
 * Q1.Why did we have to override hashcode() and equals()?
 *    We override equals() to compare Seat objects using their row and seat number. 
 *    We also override hashCode() so HashMap and HashSet can identify equal objects correctly. 
 *    Equal objects must have the same hash code.
 * 
 * 
 * Q2. Delete your hashCode() but keep equals(), and run again.
 * What happens? Why?
 *    Some operations may give wrong results because Java uses the default hashCode().
 *    Two equal Seat objects may have different hash codes, so HashMap and HashSet may not find the correct seat
 * 
 * 
 * Q3. Why are row and number final? What could go wrong if the number
 * of a booked seat could be changed after it was put in the map?
 *     We use final to prevent changing the seat information. If the row or number changes, 
 *     the hash code may also change, and the HashMap may not find the seat in its correct location
 * 
 * 
 * Q4. Change equals(Object o) to equals(Seat o). What happens?
 * Then also remove @Override and run again. What happens now?
 *     If we keep @Override, a compilation error will appear because the method parameters are different from the original
 *     equals() method.
*      If we remove @Override, the program will run, but the comparison will not work correctly because this is overloading,
*      not overriding. HashMap and HashSet will still use the original equals() method.
*
*
 * BONUS. Replace the whole Seat class with this one line:
 * record Seat(char row, int number) {}
 * Run it. What happens, and why?
 *   The program works correctly because Java Records automatically create equals(), hashCode(),
 *   and other useful methods. They also make the fields unchangeable after creating the object.
 */
