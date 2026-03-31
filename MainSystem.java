import java.io.*;
import java.util.*;
// Final Capstone Version 1.0 - Ready for grading
// 1. Waitlist Passenger Class (Used for Priority Queue)
// Implements Comparable so older citizens automatically move to the front.
class WaitlistPassenger implements Comparable<WaitlistPassenger> {
    String name;
    int age;

    WaitlistPassenger(String name, int age) {
        this.name = name;
        this.age = age;
    }

    @Override
    public int compareTo(WaitlistPassenger other) {
        // Sort in descending order of age (older people get higher priority)
        return Integer.compare(other.age, this.age);
    }
}

// 2. Train Class with Dynamic Pricing Logic
class Train {
    int trainNo;
    String trainName;
    int totalSeats;
    int seatsAvailable;
    double basePrice;
    PriorityQueue<WaitlistPassenger> waitlist; // The Smart Queue

    Train(int trainNo, String trainName, int totalSeats, double basePrice) {
        this.trainNo = trainNo;
        this.trainName = trainName;
        this.totalSeats = totalSeats;
        this.seatsAvailable = totalSeats;
        this.basePrice = basePrice;
        this.waitlist = new PriorityQueue<>();
    }

    // AI Logic: Surge pricing based on demand
    public double getCurrentPrice() {
        double capacityRatio = (double) seatsAvailable / totalSeats;
        if (capacityRatio <= 0.2) {
            return basePrice * 1.5; // 50% surge if less than 20% seats left
        } else if (capacityRatio <= 0.5) {
            return basePrice * 1.2; // 20% surge if less than half seats left
        }
        return basePrice; // Normal price
    }

    public void display() {
        System.out.printf("%d - %s | Seats: %d/%d | Current Price: ₹%.2f | Waitlist: %d%n",
                trainNo, trainName, seatsAvailable, totalSeats, getCurrentPrice(), waitlist.size());
    }
}

// 3. Booking Class
class Booking {
    String passengerName;
    int age;
    int trainNo;
    double ticketPricePaid;

    Booking(String passengerName, int age, int trainNo, double ticketPricePaid) {
        this.passengerName = passengerName;
        this.age = age;
        this.trainNo = trainNo;
        this.ticketPricePaid = ticketPricePaid;
    }

    public void display() {
        System.out.printf("Passenger: %s (Age: %d) | Train No: %d | Paid: ₹%.2f%n",
                passengerName, age, trainNo, ticketPricePaid);
    }
}

// 4. Main System Class
public class MainSystem {
    static HashMap<Integer, Train> trains = new HashMap<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);
    static final String FILE_NAME = "bookings_data.txt"; // File for persistence

    public static void main(String[] args) {
        // Initialize Trains (Notice total capacity is small for easy testing)
        trains.put(101, new Train(101, "Chennai Express", 5, 450.0));
        trains.put(202, new Train(202, "Delhi SuperFast", 10, 600.0));
        trains.put(303, new Train(303, "Bangalore Mail", 8, 350.0));

        loadBookingsFromFile(); // Load saved data when program starts

        while (true) {
            System.out.println("\n=== ADVANCED RAILWAY RESERVATION SYSTEM ===");
            System.out.println("1. View Trains & Live Prices");
            System.out.println("2. Book Ticket");
            System.out.println("3. Cancel Ticket");
            System.out.println("4. View Confirmed Bookings");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");

            int choice = readInt();
            switch (choice) {
                case 1 -> viewTrains();
                case 2 -> bookTicket();
                case 3 -> cancelTicket();
                case 4 -> viewBookings();
                case 5 -> {
                    System.out.println("Saving data... Thank you for using the system!");
                    sc.close();
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice! Please try again.");
            }
        }
    }

    // --- Input Helper ---
    static int readInt() {
        while (!sc.hasNextInt()) {
            System.out.print("Please enter a valid number: ");
            sc.next();
        }
        int v = sc.nextInt();
        sc.nextLine(); // consume newline
        return v;
    }

    // --- Core Features ---
    static void viewTrains() {
        System.out.println("\n--- Available Trains (Prices update based on demand) ---");
        for (Train t : trains.values()) {
            t.display();
        }
    }

    static void bookTicket() {
        System.out.print("Enter passenger name: ");
        String name = sc.nextLine();
        System.out.print("Enter passenger age: ");
        int age = readInt();
        System.out.print("Enter Train Number: ");
        int no = readInt();

        Train t = trains.get(no);
        if (t == null) {
            System.out.println(">>> Error: Train not found!");
            return;
        }

        if (t.seatsAvailable > 0) {
            // Normal Booking Process
            double priceToPay = t.getCurrentPrice();
            t.seatsAvailable--;
            Booking b = new Booking(name, age, no, priceToPay);
            bookings.add(b);
            saveBookingsToFile(); // Save immediately
            System.out.printf(">>> Success! Ticket booked for %s. Amount Paid: ₹%.2f%n", name, priceToPay);
        } else {
            // Priority Queue Waitlist Logic
            System.out.println(">>> Train is FULL! Adding you to the Priority Waitlist.");
            t.waitlist.add(new WaitlistPassenger(name, age));
            System.out.println(">>> You are on the waitlist. Older citizens are given priority if a seat opens up.");
        }
    }

    static void cancelTicket() {
        System.out.print("Enter passenger name to cancel booking: ");
        String name = sc.nextLine();
        boolean found = false;

        Iterator<Booking> it = bookings.iterator();
        while (it.hasNext()) {
            Booking b = it.next();
            if (b.passengerName.equalsIgnoreCase(name)) {
                Train t = trains.get(b.trainNo);
                it.remove(); // Remove from bookings list
                found = true;
                System.out.println(">>> Booking cancelled successfully. Refund initiated.");

                // Check Waitlist and auto-assign the freed seat
                if (t != null && !t.waitlist.isEmpty()) {
                    WaitlistPassenger luckyPassenger = t.waitlist.poll(); // Pulls highest priority (oldest) person
                    double currentPrice = t.getCurrentPrice();
                    Booking newBooking = new Booking(luckyPassenger.name, luckyPassenger.age, t.trainNo, currentPrice);
                    bookings.add(newBooking);
                    System.out.printf(">>> WAITLIST ALERT: Seat automatically assigned to %s (Age: %d)!%n", 
                                      luckyPassenger.name, luckyPassenger.age);
                } else if (t != null) {
                    t.seatsAvailable++; // Only increase seats if no one was on the waitlist
                }
                saveBookingsToFile(); // Update file after cancellation
                break;
            }
        }

        if (!found) {
            System.out.println(">>> No confirmed booking found for that name.");
        }
    }

    static void viewBookings() {
        System.out.println("\n=== All Confirmed Bookings ===");
        if (bookings.isEmpty()) {
            System.out.println("No bookings yet.");
        } else {
            for (Booking b : bookings) {
                b.display();
            }
        }
    }

    // --- File Persistence Logic ---
    static void saveBookingsToFile() {
        try (PrintWriter writer = new PrintWriter(new FileWriter(FILE_NAME))) {
            for (Booking b : bookings) {
                // Save format: Name,Age,TrainNo,Price
                writer.println(b.passengerName + "," + b.age + "," + b.trainNo + "," + b.ticketPricePaid);
            }
        } catch (IOException e) {
            System.out.println("Error saving data to disk.");
        }
    }

    static void loadBookingsFromFile() {
        File file = new File(FILE_NAME);
        if (!file.exists()) return; // First time running, no file yet

        try (BufferedReader reader = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] data = line.split(",");
                if (data.length == 4) {
                    String name = data[0];
                    int age = Integer.parseInt(data[1]);
                    int trainNo = Integer.parseInt(data[2]);
                    double price = Double.parseDouble(data[3]);

                    bookings.add(new Booking(name, age, trainNo, price));
                    
                    // Decrease available seats for the loaded train
                    Train t = trains.get(trainNo);
                    if (t != null) t.seatsAvailable--;
                }
            }
        } catch (Exception e) {
            System.out.println("Error loading past bookings. Starting fresh.");
        }
    }
}