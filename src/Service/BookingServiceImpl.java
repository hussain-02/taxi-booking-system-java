package Service;

import Entity.Booking;
import Entity.Taxi;
import Repository.BookingRepository;
import Repository.BookingRepositoryImpl;
import Exception.TaxiNotAvailableException;
import java.util.ArrayList;

public class BookingServiceImpl implements BookingSerive{
    BookingRepository bookingRepository = new BookingRepositoryImpl();
    @Override
    public ArrayList<Taxi> getTaxis() {
        return bookingRepository.getTaxis();
    }

    @Override
    public ArrayList<Booking> getBookings() {
        return bookingRepository.getBookings();
    }

    @Override
    public void doBooking(char pickupPoint, char dropPoint, int pickupTime)  {
        Taxi freeTaxi = bookingRepository.getFreeTaxis(pickupPoint,dropPoint,pickupTime);

        try{
            if(freeTaxi == null){
                throw new TaxiNotAvailableException();
            }else{
                System.out.println("Taci " + freeTaxi.getTaxiId() + " is allocated!!");
            }

            //booking
            int totalTime = Math.abs(pickupPoint - dropPoint);
            int toalDistace = totalTime * 15;
            int amount = 100 + (toalDistace - 5 ) * 10;
            int drop_time = pickupTime + totalTime;

            System.out.println(totalTime + "  " + toalDistace + "  " + drop_time);
            Booking booking = new Booking(freeTaxi.getTaxiId(),pickupPoint,dropPoint,pickupTime,drop_time,amount);
            ArrayList<Booking> bookings = bookingRepository.getBookings();
            bookings.add(booking);
            System.out.println(booking.toString());

            //update taxi

            ArrayList<Taxi> taxis = bookingRepository.getTaxis();

            for(Taxi taxi :taxis){
                if(taxi.getTaxiId() == freeTaxi.getTaxiId()) {
                    taxi.setCurrentLocation(dropPoint);
                    taxi.setFreeTime(drop_time);
                    taxi.setTotalEarnings(taxi.getTotalEarnings() + amount);
                    break;
                }
            }
        } catch (TaxiNotAvailableException e) {
            e.getErrorMessage();
        }
    }
}
