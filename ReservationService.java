package reservation;

import util.FileUtil;

public class ReservationService {

    public void reserve(String equipment, String slot) {
        FileUtil.write("reservations.txt", equipment + "," + slot);
        System.out.println("Reservation successful");
    }
}
