import hotel.*;
import java.time.LocalDate;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);
        Guest guest = new Guest("Default", "default@mail.com", "000");

        while (true) {

            System.out.println("""

                    Welcome to Eniife Hotel!

                    Options:
                    1. Book Room
                    2. View Bookings
                    3. Cancel Booking
                    4. View Available Rooms
                    5. Payment Status
                    0. Exit 

                    """);

            int choice = 0;

            try {
                System.out.print("Choose from above: ");
                choice = input.nextInt();
                input.nextLine();

                if (choice < 0 || choice > 5) {
                    throw new IllegalArgumentException("Please choose from 1 - 5");
                }

            } catch (IllegalArgumentException error) {
                System.out.println("Error: " + error.getMessage());
                continue;
            } catch (InputMismatchException error) {
                System.out.println("Oga, only numbers are allowed!");
                input.nextLine();
                continue;
            }

            switch (choice) {

                case 1 -> {

                    System.out.print("Enter your name: ");
                    guest.setName(input.nextLine());

                    System.out.print("Enter your email: ");
                    guest.setEmail(input.nextLine());

                    System.out.print("Enter your phone: ");
                    guest.setPhone(input.nextLine());

                    guest.showAvailableRooms();

                    System.out.print("\nEnter room number: ");
                    int roomNumber = input.nextInt();
                    input.nextLine();

                    Room chosenRoom = guest.findRoom(roomNumber);
                    if (chosenRoom == null || !chosenRoom.isAvailable()) {
                        System.out.println("Room not available.");
                        break;
                    }

                    System.out.print("Enter check-in date (YYYY-MM-DD): ");
                    LocalDate checkIn = LocalDate.parse(input.nextLine());

                    System.out.print("Number of nights: ");
                    int nights = input.nextInt();
                    input.nextLine();

                    Payment pay = new Payment();
                    double total = pay.calculatePayment(chosenRoom, nights);

                    Booking booking = guest.createBooking(guest, chosenRoom, checkIn, nights, total);

                    System.out.println("\nBooking Successful!");
                    System.out.println("Reference: " + booking.getReferenceNumber());
                    System.out.println("Total Cost: ₦" + booking.getTotalCost());
                }

                case 2 -> {
                    if (guest.getAllBookings().isEmpty()) {
                        System.out.println("No booking found.");
                        break;
                    }

                    for (Booking viewRoom : guest.getAllBookings()) {
                        System.out.println("\nBooking Reference: " + viewRoom.getReferenceNumber());
                        System.out.println("Room: " + viewRoom.getRoom().getRoomNumber());
                        System.out.println("Check-in: " + viewRoom.getCheckInDate());
                        System.out.println("Nights: " + viewRoom.getNights());
                        System.out.println("Total Cost: ₦" + viewRoom.getTotalCost());
                    }
                }

                case 3 -> {
                    System.out.print("Enter booking reference to cancel: ");
                    String referenceNumber = input.nextLine();

                    Booking found = null;

                    for (Booking viewBooking : guest.getAllBookings()) {
                        if (viewBooking.getReferenceNumber().equals(referenceNumber)) {
                            found = viewBooking;
                            break;
                        }
                    }

                    if (found == null) {
                        System.out.println("Booking not found!");
                    } else {
                        found.getRoom().setAvailable(true);
                        guest.getAllBookings().remove(found);
                        System.out.println("Booking canceled successfully.");
                    }
                }

                case 4 -> guest.showAvailableRooms();

                case 5 -> {
                    if (guest.getAllBookings().isEmpty()) {
                        System.out.println("No payment found.");
                        break;
                    }

                    for (Booking viewPayment : guest.getAllBookings()) {
                        System.out.println("Reference: " + viewPayment.getReferenceNumber());
                        System.out.println("Amount Paid: ₦" + viewPayment.getTotalCost());
                    }
                }

                case 0 -> {
                    System.out.println("Goodbye!");
                    return;
                }

                default -> System.out.println("Invalid choice!");
            }
        }
    }
}
