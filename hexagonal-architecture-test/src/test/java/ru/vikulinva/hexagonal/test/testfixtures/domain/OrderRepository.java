package ru.vikulinva.hexagonal.test.testfixtures.domain;

import java.util.Optional;

public interface OrderRepository {

    Optional<Order> findById(String id);

    Order save(Order order);
}