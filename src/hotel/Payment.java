package hotel;

public class Payment {

    public double calculatePayment(Room room, int nights) {
        return room.getPricePerNight() * nights;
    }
}
