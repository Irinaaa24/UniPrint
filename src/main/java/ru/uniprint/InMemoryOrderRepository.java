package ru.uniprint;

import java.util.ArrayList;
import java.util.List;

public class InMemoryOrderRepository implements OrderRepository {

    private final List<PrintOrder> orders = new ArrayList<>();

    @Override
    public void save(PrintOrder order) {
        orders.add(order);
    }

    @Override
    public List<PrintOrder> findAll() {
        return new ArrayList<>(orders);
    }

    @Override
    public int count() {
        return orders.size();
    }

    @Override
    public void clear() {
        orders.clear();
    }
}