package ru.uniprint;

import java.util.ArrayList;
import java.util.List;

public class PrintService {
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
        try {
            double total = 0;

            if (type.equals("BW")) {
                total = pages * 5;
                if (customer.equals("STUDENT")) {
                    total = total - total * 0.1;
                }
                if (urgent) {
                    total += 100;
                }
                if (delivery) {
                    total += 200;
                }
            } else {
                total = pages * 15;
                if (customer.equals("STUDENT")) {
                    total = total - total * 0.1;
                }
                if (urgent) {
                    total += 100;
                }
                if (delivery) {
                    total += 200;
                }
            }

            String order = type + ";" + pages
                    + ";" + customer + ";" + total;
            history.add(order);

            System.out.println("Order created");
            System.out.println("Price: " + total);

            return "OK:" + total;
        } catch (Exception e) {
            return "OK";
        }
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
