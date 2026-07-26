package Entity;

public class Booking {

    private static int bookingId;
    private static int customerId;
    private int taxiId;
    private char pickup_point;
    private char drop_point;
    private int pickup_time;
    private int drop_time;
    private double amount;

    public Booking(int taxiId,char pickup_point ,
                   char drop_point,int pickup_time,int drop_time , double amount){
        bookingId++;
        customerId++;
        this.taxiId = taxiId;
        this.pickup_point = pickup_point;
        this.drop_point = drop_point;
        this.pickup_time = pickup_time;
        this.drop_time = drop_time;
        this.amount = amount;

    }

    public static int getBookingId() {
        return bookingId;
    }

    public static void setBookingId(int bookingId) {
        Booking.bookingId = bookingId;
    }

    public static int getCustomerId() {
        return customerId;
    }

    public static void setCustomerId(int customerId) {
        Booking.customerId = customerId;
    }

    public int getTaxiId() {
        return taxiId;
    }

    public void setTaxiId(int taxiId) {
        this.taxiId = taxiId;
    }

    public char getPickup_point() {
        return pickup_point;
    }

    public void setPickup_point(char pickup_point) {
        this.pickup_point = pickup_point;
    }

    public char getDrop_point() {
        return drop_point;
    }

    public void setDrop_point(char drop_point) {
        this.drop_point = drop_point;
    }

    public int getPickup_time() {
        return pickup_time;
    }

    public void setPickup_time(int pickup_time) {
        this.pickup_time = pickup_time;
    }

    public int getDrop_time() {
        return drop_time;
    }

    public void setDrop_time(int drop_time) {
        this.drop_time = drop_time;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    @Override
    public String toString() {
        return "Booking{" +
                "taxiId=" + taxiId +
                ", pickup_point=" + pickup_point +
                ", drop_point=" + drop_point +
                ", pickup_time=" + pickup_time +
                ", drop_time=" + drop_time +
                ", amount=" + amount +
                '}';
    }
}
