package hotel;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class HotelMonarchs {

    protected String name;
    protected String email;
    protected String phone;

    protected List<Room> allRooms = new ArrayList<>();
    protected List<Booking> allBookings = new ArrayList<>();

    public HotelMonarchs(String name, String email, String phone) {
        this.name = name;
        this.email = email;
        this.phone = phone;

        if (allRooms.isEmpty()) {
            allRooms.add(new Room(101, "Single", 10000));
            allRooms.add(new Room(102, "Double", 15000));
            allRooms.add(new Room(103, "Suite", 25000));
            allRooms.add(new Room (104, "Single", 10000));
        }
    }

    public String getName() {
        return name;
    }
    public String getEmail() {
        return email;
    }
    public String getPhone() {
        return phone;
    }

    public List<Booking> getAllBookings() {
        return allBookings;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }


    public Room findRoom(int roomNumber) {
        for (Room room : allRooms) {
            if (room.getRoomNumber() == roomNumber) {
                return room;
            }
        }
        return null;
    }

    public List<Room> viewAvailableRooms() {
        List<Room> available = new ArrayList<>();
        for (Room myRoom : allRooms) {
            if (myRoom.isAvailable()) {
                available.add(myRoom);
            }
        }
        return available;
    }
    public Booking createBooking(Guest guest, Room room, LocalDate checkIn, int nights, double cost) {
        Booking booking = new Booking(guest, room, checkIn, nights, cost);
        room.setAvailable(false);
        allBookings.add(booking);
        return booking;
    }
}