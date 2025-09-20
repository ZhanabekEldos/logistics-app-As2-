package logistics;

public class Main {
    public static void main(String[] args) {
        // Тестируем RoadLogistics
        Logistics road = new RoadLogistics();
        road.planDelivery();

        // Тестируем SeaLogistics
        Logistics sea = new SeaLogistics();
        sea.planDelivery();
    }
}
