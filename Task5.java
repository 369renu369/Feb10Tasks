import java.util.*;

public class Task5 {

    enum Category {
        PREMIUM(300), REGULAR(200), ECONOMY(150);
        int price;
        Category(int price) { this.price = price; }
    }

    static class Theatre {
        private Map<Category, Integer> seats = new HashMap<>();
        private List<String> history = new ArrayList<>();

        Theatre(int p, int r, int e) {
            seats.put(Category.PREMIUM, p);
            seats.put(Category.REGULAR, r);
            seats.put(Category.ECONOMY, e);
        }

        public void book(String user, Category cat, int count) {
            synchronized (this) {
                int available = seats.get(cat);
                if (count <= available) {
                    seats.put(cat, available - count);
                    int total = count * cat.price;
                    String record = user + " booked " + count + " " + cat +
                            " seats. Total: ₹" + total;
                    history.add(record);
                    System.out.println("Success: " + record);
                } else {
                    System.out.println("Failed: Not enough " + cat + " seats for " + user);
                }
            }
        }

        void show() {
            System.out.println("\nAvailable Seats: " + seats);
            System.out.println("Booking History: " + history);
        }
    }

    public static void main(String[] args) throws InterruptedException {

        Theatre theatre = new Theatre(5, 10, 8);

        Thread t1 = new Thread(() -> theatre.book("Alice", Category.PREMIUM, 3));
        Thread t2 = new Thread(() -> theatre.book("Bob", Category.PREMIUM, 4));
        Thread t3 = new Thread(() -> theatre.book("Charlie", Category.REGULAR, 5));

        t1.start(); t2.start(); t3.start();

        t1.join(); t2.join(); t3.join();

        theatre.show();
    }
}

