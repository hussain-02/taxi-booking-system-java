package Controller;

import Entity.Booking;
import Entity.Taxi;
import Service.BookingSerive;
import Service.BookingServiceImpl;

import java.util.ArrayList;
import java.util.Scanner;

public class BookingController {
    public static void main(String[] args){
        BookingSerive bookingSerive = new BookingServiceImpl();
        Scanner sc = new Scanner(System.in);

        ArrayList<Taxi> taxis = bookingSerive.getTaxis();

        ArrayList<Booking> bookings = bookingSerive.getBookings();
        for(Taxi taxi : taxis){
            System.out.println(taxi);
        }

        int userOption = 1;
            while (userOption == 1){
                System.out.println("Stay --> enter 1");
                System.out.println("Exit --> enter 2");

                userOption = sc.nextInt();

                if(userOption == 1){
                    System.out.println("Enter PickUp point : ");
                    char pickup_point = sc.next().charAt(0);

                    System.out.println("Enter Drop point : ");
                    char drop_point = sc.next().charAt(0);

                    System.out.println("Enter PickUp time : ");
                    int pickup_time = sc.nextInt();

                    bookingSerive.doBooking(pickup_point,drop_point,pickup_time);


                }else if(userOption == 2){
                    break;
                }
            }
            for(int i = 1 ; i <= 4 ; i++){
                System.out.println("Taxi :" + i);
                for(Booking booking : bookings){
                    if(i == booking.getTaxiId()){
                        System.out.println(booking.toString());
                    }
                }
                System.out.println();
            }
            System.out.println();

            for(Taxi taxi : taxis){
                System.out.println(taxi.toString());
            }

    }
}
