import java.io.*;
import java.util.ArrayList;
import java.util.Scanner;

public class HotelReservationSystem {

    static ArrayList<Room> rooms = new ArrayList<>();
    static ArrayList<Booking> bookings = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    static final String FILE_NAME = "bookings.ser";

    public static void main(String[] args) {

        initRooms();
        loadBookings();

        int choice;

        do {
            System.out.println("\n===== HOTEL SYSTEM =====");
            System.out.println("1. View Rooms");
            System.out.println("2. Book Room");
            System.out.println("3. Cancel Booking");
            System.out.println("4. View Bookings");
            System.out.println("5. Exit");

            choice = readInt("Enter choice: ");

            switch (choice) {
                case 1 -> viewRooms();
                case 2 -> bookRoom();
                case 3 -> cancelBooking();
                case 4 -> viewBookings();
                case 5 -> saveBookings();
                default -> System.out.println("Invalid choice.");
            }

        } while (choice != 5);
    }

    static void initRooms() {
        rooms.add(new Room(101, "Standard", 100));
        rooms.add(new Room(102, "Standard", 100));
        rooms.add(new Room(201, "Deluxe", 180));
        rooms.add(new Room(202, "Deluxe", 180));
        rooms.add(new Room(301, "Suite", 300));
        rooms.add(new Room(302, "Suite", 300));
    }

    static void viewRooms() {
        boolean found = false;

        for (Room r : rooms) {
            if (r.isAvailable()) {
                System.out.println(r);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No rooms available.");
        }
    }

    static void bookRoom() {

        viewRooms();

        String name = readName("Enter Name: ");

        int roomNo = readInt("Enter Room Number: ");

        Room selectedRoom = null;

        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo) {
                selectedRoom = r;
                break;
            }
        }

        if (selectedRoom == null) {
            System.out.println("Room does not exist.");
            return;
        }

        if (!selectedRoom.isAvailable()) {
            System.out.println("Room already booked.");
            return;
        }

        String pay;

        while (true) {
            System.out.print("Confirm payment (yes/no): ");
            pay = sc.nextLine().trim();

            if (pay.equalsIgnoreCase("yes") || pay.equalsIgnoreCase("no")) {
                break;
            }

            System.out.println("Invalid input. Type yes or no.");
        }

        if (pay.equalsIgnoreCase("yes")) {

            selectedRoom.setAvailable(false);

            bookings.add(new Booking(
                    name,
                    selectedRoom.getRoomNumber(),
                    selectedRoom.getCategory(),
                    selectedRoom.getPrice()
            ));

            saveBookings();
            System.out.println("Booking Successful");
        } else {
            System.out.println("Payment Cancelled");
        }
    }

    static void cancelBooking() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings found.");
            return;
        }

        int roomNo = readInt("Enter room number: ");

        Booking target = null;

        for (Booking b : bookings) {
            if (b.getRoomNumber() == roomNo) {
                target = b;
                break;
            }
        }

        if (target == null) {
            System.out.println("Booking not found.");
            return;
        }

        bookings.remove(target);

        for (Room r : rooms) {
            if (r.getRoomNumber() == roomNo) {
                r.setAvailable(true);
                break;
            }
        }

        saveBookings();
        System.out.println("Booking Cancelled");
    }

    static void viewBookings() {

        if (bookings.isEmpty()) {
            System.out.println("No bookings available.");
            return;
        }

        for (Booking b : bookings) {
            System.out.println(
                    b.getCustomerName() + " | " +
                            b.getRoomNumber() + " | " +
                            b.getRoomCategory() + " | $" +
                            b.getAmountPaid()
            );
        }
    }

    static void saveBookings() {

        try (ObjectOutputStream oos =
                     new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {

            oos.writeObject(bookings);

        } catch (Exception e) {
            System.out.println("Save error");
        }
    }

    static void loadBookings() {

        File f = new File(FILE_NAME);

        if (!f.exists()) return;

        try (ObjectInputStream ois =
                     new ObjectInputStream(new FileInputStream(FILE_NAME))) {

            bookings = (ArrayList<Booking>) ois.readObject();

            for (Booking b : bookings) {
                for (Room r : rooms) {
                    if (r.getRoomNumber() == b.getRoomNumber()) {
                        r.setAvailable(false);
                        break;
                    }
                }
            }

        } catch (Exception e) {
            System.out.println("Load error");
        }
    }

    static int readInt(String msg) {
        while (true) {
            System.out.print(msg);
            if (sc.hasNextInt()) {
                int val = sc.nextInt();
                sc.nextLine();
                return val;
            }
            System.out.println("Invalid input. Enter a number.");
            sc.next();
        }
    }

    static String readName(String msg) {
        while (true) {
            System.out.print(msg);
            String name = sc.nextLine().trim();

            if (!name.isEmpty()) {
                return name;
            }

            System.out.println("Name cannot be empty.");
        }
    }
}