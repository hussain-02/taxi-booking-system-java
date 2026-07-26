package Entity;

public class Taxi {
    private int taxiId;
    private char currentLocation;
    private double totalEarnings;
    private int freeTime;

    public Taxi(int taxiId , char currentLocation , double totalEarnings , int freeTime){
        this.taxiId = taxiId;
        this.currentLocation = currentLocation;
        this.totalEarnings = totalEarnings;
        this.freeTime = freeTime;
    }
    public void setTaxiId(int taxiId){
        this.taxiId = taxiId;
    }

    public int getTaxiId(){
        return this.taxiId;
    }

    public char getCurrentLocation() {
        return currentLocation;
    }

    public void setCurrentLocation(char currentLocation) {
        currentLocation = currentLocation;
    }

    public double getTotalEarnings() {
        return totalEarnings;
    }

    public void setTotalEarnings(double totalEarnings) {
        this.totalEarnings = totalEarnings;
    }

    public int getFreeTime() {
        return freeTime;
    }

    public void setFreeTime(int freeTime) {
        this.freeTime = freeTime;
    }


    @Override
    public String toString() {
        return "Taxi{" +
                "taxiId=" + taxiId +
                ", CurrentLocation=" + currentLocation +
                ", totalEarnings=" + totalEarnings +
                ", freeTime=" + freeTime +
                '}';
    }
}
