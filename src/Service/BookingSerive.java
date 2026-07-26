package Service;

import Entity.Booking;
import Entity.Taxi;

import java.util.ArrayList;

public interface BookingSerive {
    ArrayList<Taxi> getTaxis();

    ArrayList<Booking> getBookings();

    void doBooking(char pickupPoint, char dropPoint, int pickupTime);
}
