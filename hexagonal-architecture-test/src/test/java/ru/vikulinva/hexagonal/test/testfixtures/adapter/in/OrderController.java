package ru.vikulinva.hexagonal.test.testfixtures.adapter.in;

import ru.vikulinva.hexagonal.InboundAdapter;
import ru.vikulinva.hexagonal.test.testfixtures.app.PlaceOrderUseCase;

@InboundAdapter("REST controller for orders")
public class OrderController {

    private final PlaceOrderUseCase placeOrderUseCase;

    public OrderController(PlaceOrderUseCase placeOrderUseCase) {
        this.placeOrderUseCase = placeOrderUseCase;
    }

    public void placeOrder(String orderId) {
        placeOrderUseCase.execute(orderId);
    }
}