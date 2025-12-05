package hotel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

public class GuestTest {

    @Test
    public void testGuest() {
        Guest guest = new Guest("Nelson", "nelson@mail.com", "080000000");

        assertEquals("Nelson", guest.getName());
        assertEquals("nelson@mail.com", guest.getEmail());
        assertEquals("080000000", guest.getPhone());
    }
}
