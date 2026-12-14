class BusReservation {
    private boolean seatBooked = false;

    void book(String customer) {
        if (!seatBooked) {
            try {
                Thread.sleep(100); // widens the gap so the race is visible
            } catch (InterruptedException e) {
                Thread.currentThread().interrupt();
            }
            seatBooked = true;
            System.out.println(customer + ": booking CONFIRMED");
        } else {
            System.out.println(customer + ": seat already booked");
        }
    }

    synchronized void bookSafely(String customer) {
        book(customer);
    }
}

public class BusDemo {
    static void simulate(boolean useSync) throws InterruptedException {
        BusReservation bus = new BusReservation();
        String[] customers = {"Asha", "Ravi", "Kiran"};
        Thread[] threads = new Thread[customers.length];

        for (int i = 0; i < customers.length; i++) {
            String name = customers[i];
            threads[i] = new Thread(() -> {
                if (useSync) bus.bookSafely(name);
                else bus.book(name);
            });
            threads[i].start();
        }
        for (Thread t : threads) t.join();
    }

    public static void main(String[] args) throws InterruptedException {
        System.out.println("--- Without synchronization (race condition) ---");
        simulate(false);

        System.out.println("\n--- With synchronization ---");
        simulate(true);
    }
}
