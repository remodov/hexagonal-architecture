package ru.vikulinva.hexagonal.test.testfixtures.app;

import ru.vikulinva.hexagonal.OutboundPort;
import ru.vikulinva.hexagonal.test.testfixtures.domain.Order;

import java.util.Optional;

@OutboundPort
public interface OrderPersistencePort {

    Optional<Order> findById(String id);

    Order save(Order order);
}
