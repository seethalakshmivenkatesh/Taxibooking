public class Customer {
    private int customerId;
    private  char pickUp;
    private  char drop;
    private int pickupTime;

    Customer(int Id,char pickUp,char drop,int pickupTime){
        this.customerId=Id;
        this.pickUp=pickUp;
        this.drop=drop;
        this.pickupTime=pickupTime;
    }

    public int getCustomerId() {
        return customerId;
    }

    public char getPickUp() {
        return pickUp;
    }

    public char getDrop() {
        return drop;
    }

    public int getPickupTime() {
        return pickupTime;
    }
}
