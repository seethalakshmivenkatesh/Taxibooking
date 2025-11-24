import java.util.ArrayList;
import java.util.List;

public class BookingTaxi {
    private List<Taxi> taxis;
    int bookingId =1;
    public  BookingTaxi(int TaxiCount){
        taxis = new ArrayList<>();
        for(int i=0; i<TaxiCount; i++){
            taxis.add(new Taxi(i));
        }

    }
    public int CalculateCharges(int pickup, int drop){
        int distance = Math.abs(pickup- drop)*15;
        int charges = 100;
        distance -= 5;
        charges += distance*10;
        return  charges;
    }
    Taxi FindTaxi (char pickup,int pickupTime){
        List<Taxi> freetaxis = new ArrayList<>();
        for(Taxi  t: taxis){
            if(t.isFree( pickup, pickupTime)){
                freetaxis.add(t);
            }

        }
        if (freetaxis.isEmpty())
            return  null;
        int mindistance = Integer.MAX_VALUE;
        for(Taxi t : freetaxis){
            int distance = Math.abs(pickup - t.getCurrentSpot());
            if(distance<mindistance){
                mindistance =  distance;
            }
        }
        List<Taxi> closest = new ArrayList<>();
        for(Taxi t:freetaxis){
            int distance = Math.abs(pickup - t.getCurrentSpot());
            if(distance == mindistance){
                closest.add(t);
            }
        }
        Taxi selected = closest.get(0);
        for(Taxi t:closest){
            if(t.getEarnings()<selected.getEarnings()){
                selected = t;
            }
        }
        return selected;
    }
    void booktaxi(Customer c){
        Taxi selected = FindTaxi (c.getPickUp(), c.getPickupTime());
        if(selected == null){
            System.out.println("No taxi is Available");
            return;
        }
        int travelTime = Math.abs(c.getPickUp() -c.getDrop());
        int dropTime = c.getPickupTime()+travelTime;
        int charges = CalculateCharges(c.getPickUp(),c.getDrop());

        Booking booking = new Booking(bookingId, dropTime,charges,c);
        bookingId++;
        selected.assignBooking(booking);
        selected.setFreeTime(dropTime);
        selected.setEarnings(selected.getEarnings()+charges);
        selected.setCurrentSpot(c.getDrop());
        System.out.println("taxi "+selected.getTaxiId()+"is allocated!");
    }

    void  displayTaxi(){
        for(Taxi t:taxis){
            System.out.println("Taxi-"+t.getTaxiId()+"Earnings:"+t.getEarnings());
        }
    }



}

