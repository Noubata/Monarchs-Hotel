    package hotel;

    public class Admin extends HotelMonarchs {

        public Admin(String name, String email, String phone) {
            super(name, email, phone);
        }

        public void markUnavailable(Room room) {
            room.setAvailable(false);
        }

        public void markAvailable(Room room) {
            room.setAvailable(true);
        }
    }
