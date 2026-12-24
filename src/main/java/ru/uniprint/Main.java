package ru.uniprint;

public class Main {
    public static void main(String[] args) {
        PrintService service = new PrintService();
        System.out.println(service.submit("BW", 10, "STAFF", false, false));
        System.out.println(service.submit("COLOR", 10, "STAFF", false, true));
        System.out.println("Report:");
        service.printReport();
    }
}
