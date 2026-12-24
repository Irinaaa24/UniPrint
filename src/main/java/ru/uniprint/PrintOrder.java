package ru.uniprint;

public class PrintOrder {
    private final String type;
    private final int pages;
    private final String customer;
    private final double total;

    public PrintOrder(String type, int pages, String customer, double total) {
        this.type = type;
        this.pages = pages;
        this.customer = customer;
        this.total = total;
    }

    public String getType() {
        return type;
    }

    public int getPages() {
        return pages;
    }

    public String getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }

    @Override
    public String toString() {
        return type + ";" + pages + ";" + customer + ";" + total;
    }
}
