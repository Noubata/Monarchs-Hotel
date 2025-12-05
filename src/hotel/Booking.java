package hotel;

import java.time.LocalDate;
import java.util.UUID;

public class Booking {

    private String referenceNumber;
    private Guest guest;
    private Room room;
    private LocalDate checkInDate;
    private LocalDate checkOutDate;
    private int nights;
    private double totalCost;

    public Booking(Guest guest, Room room, LocalDate checkInDate, int nights, double totalCost) {
        this.referenceNumber = "RES-" + UUID.randomUUID().toString().substring(0, 4).toUpperCase();
        this.guest = guest;
        this.room = room;

        this.checkInDate = checkInDate;
        this.nights = nights;

        this.checkOutDate = checkInDate.plusDays(nights);

        this.totalCost = totalCost;
    }

    public String getReferenceNumber() {
        return referenceNumber;
    }
    public Room getRoom() {
        return room;
    }
    public LocalDate getCheckInDate() {
        return checkInDate;
    }
    public int getNights() {
        return nights;
    }
    public double getTotalCost() {
        return totalCost;
    }
}
