package ru.vikulinva.hexagonal.test.testfixtures.domain;

public class Order {

    private final String id;
    private String status;

    public Order(String id) {
        this.id = id;
        this.status = "DRAFT";
    }

    public String getId() {
        return id;
    }

    public String getStatus() {
        return status;
    }

    public void place() {
        this.status = "PLACED";
    }
}