package logistics;

public abstract class Logistics {

    // Фабричный метод (каждый подкласс решает, какой транспорт создавать)
    protected abstract Transport createTransport();

    // Общая логика планирования доставки
    public void planDelivery() {
        Transport transport = createTransport();
        transport.deliver();
    }
}
