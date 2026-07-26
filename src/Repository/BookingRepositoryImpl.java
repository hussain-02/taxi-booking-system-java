package Repository;

import Entity.Booking;
import Entity.Taxi;

import java.util.ArrayList;

public class BookingRepositoryImpl implements BookingRepository{

    private ArrayList<Taxi> taxis ;
    private ArrayList<Booking> bookings = new ArrayList<>();

    public BookingRepositoryImpl(){
        taxis = new ArrayList<>();

        for(int i = 1 ; i <= 4; i++){
            taxis.add(new Taxi(i,'A',0,6));
        }
    }

    public ArrayList<Taxi> getTaxis() {
        return taxis;
    }

    public ArrayList<Booking> getBookings() {
        return bookings;
    }

    @Override
    public Taxi getFreeTaxis(char pickup_point, char dropPoint, int pickupTime) {
        ArrayList<Taxi> availableTaxis = new ArrayList<>();

        for (Taxi taxi : taxis){
            if(taxi.getFreeTime() <= pickupTime){
                if(
                        Math.abs(taxi.getCurrentLocation() - pickup_point) <= Math.abs(pickupTime - taxi.getFreeTime())
                ){
                    availableTaxis.add(taxi);
                }
            }
        }
        if(availableTaxis.isEmpty()) return null;

        Taxi nearByTaxiAvailable = availableTaxis.get(0);
        int nearDistance = Math.abs(nearByTaxiAvailable.getCurrentLocation() - pickup_point);
        for(Taxi taxi : availableTaxis){
            int distance = Math.abs((taxi.getCurrentLocation() - pickup_point));
            if(distance < nearDistance){
                nearDistance = distance;
                nearByTaxiAvailable = taxi;
            }
        }


        Taxi lessEarningsNearByAvailbleTaxi = nearByTaxiAvailable;
        double lessEarnings = lessEarningsNearByAvailbleTaxi.getTotalEarnings();

        for(Taxi taxi : availableTaxis){
            int disttace = Math.abs(taxi.getCurrentLocation() - pickup_point);

            if(nearDistance == disttace && taxi.getTotalEarnings() < lessEarnings){
                lessEarningsNearByAvailbleTaxi = taxi;
                lessEarnings = taxi.getTotalEarnings();
            }
        }

        return lessEarningsNearByAvailbleTaxi;
    }


}
