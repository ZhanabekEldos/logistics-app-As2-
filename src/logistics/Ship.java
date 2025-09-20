package logistics;

public class Ship implements Transport {
    @Override
    public void deliver() {
        System.out.println("Ship: Delivering cargo by sea.");
    }
}
