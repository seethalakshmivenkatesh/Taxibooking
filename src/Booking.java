public class Booking {
    private int BookingId;
    private int dropTime;
    private int charges;
    private Customer customer;

    Booking(int id, int dropTime, int charges , Customer customer){
        this.BookingId= id;
        this.dropTime = dropTime;
        this.charges= charges;
        this.customer= customer;
    }

    public int getBookingId() {
        return BookingId;
    }

    public int getDropTime() {
        return dropTime;
    }

    public int getCharges() {
        return charges;
    }

    public Customer getCustomer() {
        return customer;
    }
}
