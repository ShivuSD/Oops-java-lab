import java.util.InputMismatchException;
import java.util.Scanner;

class SeatAlreadyBookedException extends Exception {
    SeatAlreadyBookedException(String message) {
        super(message);
    }
}

class Reservation {
    private boolean[] seats = new boolean[10];

    void reserve(int seatNo) throws SeatAlreadyBookedException {
        // throws ArrayIndexOutOfBoundsException for an invalid seat number
        if (seats[seatNo - 1]) {
            throw new SeatAlreadyBookedException("Seat " + seatNo + " is already booked.");
        }
        seats[seatNo - 1] = true;
        System.out.println("Seat " + seatNo + " reserved successfully.");
    }
}

public class RailwayApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        Reservation r = new Reservation();

        while (true) {
            System.out.print("\nEnter seat number (1-10), 0 to exit: ");
            try {
                int seat = sc.nextInt();
                if (seat == 0) break;
                r.reserve(seat);
            } catch (ArrayIndexOutOfBoundsException e) {
                System.out.println("Invalid seat number.");
            } catch (InputMismatchException e) {
                System.out.println("Incorrect input. Enter a number.");
                sc.next(); // discard the bad input
            } catch (SeatAlreadyBookedException e) {
                System.out.println(e.getMessage());
            } finally {
                System.out.println("Transaction completed.");
            }
        }
    }
}
