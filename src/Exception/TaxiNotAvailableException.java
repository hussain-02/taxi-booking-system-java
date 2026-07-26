package Exception;

public class TaxiNotAvailableException extends Exception {

    public void getErrorMessage(){
        System.out.println("Sorry!!....There is no Free Taxi Available");
    }
}
