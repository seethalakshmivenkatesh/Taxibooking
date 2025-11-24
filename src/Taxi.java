import java.util.ArrayList;
import java.util.List;

public class Taxi {

    private int taxiId;
    private char currentSpot;
    private int freeTime;
    private int earnings;
    private List<Booking>booking;

    Taxi(int id){
        this.taxiId=id;
        this.currentSpot='A';
        this.freeTime=0;
        this.earnings=0;
        this.booking=new ArrayList<>();

    }
    public boolean isFree(char pickUp , int pickupTime){
        int travelTime = Math.abs(pickUp-currentSpot);
        if(travelTime+freeTime<=pickupTime){
            return true;
        }
        return false;
    }

    public void assignBooking(Booking b){
        booking.add(b);
    }

    public int getTaxiId() {return taxiId;}
    public char getCurrentSpot() {return currentSpot;}
    public int getFreeTime() {return freeTime;}
    public int getEarnings() {return earnings;}
    public List<Booking> getBooking() {return booking;}
    public void setFreeTime(int freeTime){
        this.freeTime = freeTime;
    }
    public  void setEarnings(int earnings){
        this.earnings=earnings;
    }
    public  void setCurrentSpot(char s){
        this.currentSpot=s;
    }

}
 