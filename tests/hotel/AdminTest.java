package hotel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class AdminTest {

    @Test
    public void testAdminCanChangeRoomAvailability() {
        Admin admin = new Admin("Eniife", "admin@mail.com", "0800000");
        Room room = new Room(101, "Single", 10000);

        admin.markUnavailable(room);
        assertFalse(room.isAvailable());

        admin.markAvailable(room);
        assertTrue(room.isAvailable());
    }
}
