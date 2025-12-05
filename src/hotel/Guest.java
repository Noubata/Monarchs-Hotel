package hotel;

import java.util.List;

public class Guest extends HotelMonarchs {

    public Guest(String name, String email, String phone) {
        super(name, email, phone);
    }

    public void showAvailableRooms() {
        List<Room> rooms = viewAvailableRooms();
        System.out.println("Available Rooms:");
        for (Room check : rooms) {
            System.out.println("Room " + check.getRoomNumber() + " (" + check.getRoomType() + ") - ₦" + check.getPricePerNight());
        }
    }
}
