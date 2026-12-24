package ru.uniprint;

import java.util.ArrayList;
import java.util.List;

public class PrintService {
    private static final double BW_PRICE = 5;
    private static final double COLOR_PRICE = 15;
    private static final double STUDENT_DISCOUNT = 0.1;
    private static final double URGENT_FEE = 100;
    private static final double DELIVERY_FEE = 200;
    private final List<String> history = new ArrayList<>();

    public int getHistorySize() {
        return history.size();
    }

    public String submit(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        if (!"BW".equals(type) && !"COLOR".equals(type)) {
            return "ERROR: Unknown print type";
        }
        if (pages < 1 || pages > 500) {
            return "ERROR: Invalid page count";
        }
        if (!"STUDENT".equals(customer) && !"STAFF".equals(customer)) {
            return "ERROR: Unknown customer";
        }
        double total = calculateTotal(type, pages, customer, urgent, delivery);

            String order = type + ";" + pages
                    + ";" + customer + ";" + total;
            history.add(order);

            System.out.println("Order created");
            System.out.println("Price: " + total);

            return "OK:" + total;
    }

    private double calculateTotal(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        double pricePerPage;

        if (type.equals("BW")) {
            pricePerPage = BW_PRICE;
        } else {
            pricePerPage = COLOR_PRICE;
        }

        double total = pages * pricePerPage;

        if (customer.equals("STUDENT")) {
            total = total - total * STUDENT_DISCOUNT;
        }

        if (urgent) {
            total += URGENT_FEE;
        }

        if (delivery) {
            total += DELIVERY_FEE;
        }

        return total;
    }

    public void printReport() {
        for (String order : history) {
            System.out.println(order);
        }
    }

    public void clearHistory() {
        history.clear();
    }
}
