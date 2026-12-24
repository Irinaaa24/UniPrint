package ru.uniprint;

import java.util.List;

public interface OrderRepository {

    void save(PrintOrder order);

    List<PrintOrder> findAll();

    int count();

    void clear();
}
