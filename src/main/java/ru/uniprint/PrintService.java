package ru.uniprint;


public class PrintService {
    private static final double BW_PRICE = 5;
    private static final double COLOR_PRICE = 15;
    private static final double STUDENT_DISCOUNT = 0.1;
    private static final double TEACHER_DISCOUNT = 0.15;
    private static final double URGENT_FEE = 100;
    private static final double DELIVERY_FEE = 200;
    private static final String BW_TYPE = "BW";
    private static final String COLOR_TYPE = "COLOR";
    private static final String STUDENT_CUSTOMER = "STUDENT";
    private static final String TEACHER_CUSTOMER = "TEACHER";
    private static final String STAFF_CUSTOMER = "STAFF";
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

        if (!BW_TYPE.equals(type) && !COLOR_TYPE.equals(type)) {
            return "ERROR: Unknown print type";
        }
        if (pages < 1 || pages > 500) {
            return "ERROR: Invalid page count";
        }
        if (!STUDENT_CUSTOMER.equals(customer)
                && !STAFF_CUSTOMER.equals(customer)
                && !TEACHER_CUSTOMER.equals(customer)) {
            return "ERROR: Unknown customer";
        }
        double total = calculateTotal(type, pages, customer, urgent, delivery);

        PrintOrder order = new PrintOrder(type, pages, customer, total);
        repository.save(order);


            return "OK:" + total;
    }

    private double calculateTotal(
            String type,
            int pages,
            String customer,
            boolean urgent,
            boolean delivery) {

        double pricePerPage;

        if (BW_TYPE.equals(type)) {
            pricePerPage = BW_PRICE;
        } else {
            pricePerPage = COLOR_PRICE;
        }

        double total = pages * pricePerPage;

        if (STUDENT_CUSTOMER.equals(customer)) {
            total = total - total * STUDENT_DISCOUNT;
        } else if (TEACHER_CUSTOMER.equals(customer)) {
            total = total - total * TEACHER_DISCOUNT;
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
