package Repository;

import Entity.Booking;
import Entity.Taxi;

import java.util.ArrayList;

public interface BookingRepository {
    ArrayList<Taxi> getTaxis();
    ArrayList<Booking> getBookings();


    Taxi getFreeTaxis(char pickupTime, char dropPoint, int pickupTime1);
}
