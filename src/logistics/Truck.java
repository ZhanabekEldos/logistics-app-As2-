package logistics;

public class Truck implements Transport {
    @Override
    public void deliver() {
        System.out.println("Truck: Delivering cargo by road.");
    }
}
