package ru.vikulinva.hexagonal.test.testfixtures.app;

import ru.vikulinva.hexagonal.InboundPort;
import ru.vikulinva.hexagonal.test.testfixtures.domain.Order;

@InboundPort
public class PlaceOrderUseCase {

    private final OrderPersistencePort persistencePort;

    public PlaceOrderUseCase(OrderPersistencePort persistencePort) {
        this.persistencePort = persistencePort;
    }

    public void execute(String orderId) {
        Order order = persistencePort.findById(orderId)
                .orElseThrow(() -> new IllegalArgumentException("Order not found: " + orderId));
        order.place();
        persistencePort.save(order);
    }
}
