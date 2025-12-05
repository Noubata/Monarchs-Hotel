package hotel;

import static org.junit.jupiter.api.Assertions.*;

import org.junit.jupiter.api.Test;

import java.util.List;

public class HotelMonarchsTest {

    @Test
    public void testSuperclassFields() {
        HotelMonarchs person = new HotelMonarchs("John", "john@mail.com", "08012345678");

        assertEquals("John", person.getName());
        assertEquals("john@mail.com", person.getEmail());
        assertEquals("08012345678", person.getPhone());
    }

}
