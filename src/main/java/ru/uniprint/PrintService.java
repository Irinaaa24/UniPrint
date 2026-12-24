package ru.uniprint;


public class PrintService {
    private static final double BW_PRICE = 5;
    private static final double COLOR_PRICE = 15;
    private static final double STUDENT_DISCOUNT = 0.1;
    private static final double URGENT_FEE = 100;
    private static final double DELIVERY_FEE = 200;
    private final OrderRepository repository;

    public PrintService() {
        this(new InMemoryOrderRepository());
    }

    public PrintService(OrderRepository repository) {
        this.repository = repository;
    }

    public int getHistorySize() {
        return repository.count();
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

        PrintOrder order = new PrintOrder(type, pages, customer, total);
        repository.save(order);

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
        for (PrintOrder order : repository.findAll()) {
            System.out.println(order);
        }
    }

    public void clearHistory() {
        repository.clear();
    }
}
