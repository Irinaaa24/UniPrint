package ru.uniprint;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import java.util.ArrayList;
import java.util.List;
import static org.junit.jupiter.api.Assertions.*;

class PrintServiceTest {
    private PrintService service;

    @BeforeEach
    void setUp() {
        service = new PrintService();
        service.clearHistory();
    }

    @Test
    void blackAndWhiteForStaff() {
        assertAmount(50.0, service.submit("BW", 10, "STAFF", false, false));
    }

    @Test
    void blackAndWhiteForStudent() {
        assertAmount(45.0, service.submit("BW", 10, "STUDENT", false, false));
    }

    @Test
    void colorForStaff() {
        assertAmount(150.0, service.submit("COLOR", 10, "STAFF", false, false));
    }

    @Test
    void colorForStudentWithUrgent() {
        assertAmount(235.0, service.submit("COLOR", 10, "STUDENT", true, false));
    }

    @Test
    void colorWithDelivery() {
        assertAmount(350.0, service.submit("COLOR", 10, "STAFF", false, true));
    }

    @Test
    void rejectsZeroPages() {
        assertRejected("BW", 0, "STAFF");
    }

    @Test
    void rejectsNegativePages() {
        assertRejected("BW", -10, "STAFF");
    }

    @Test
    void rejectsMoreThan500Pages() {
        assertRejected("BW", 501, "STAFF");
    }

    @Test
    void rejectsUnknownPrintType() {
        assertRejected("PHOTO", 10, "STAFF");
    }

    @Test
    void rejectsUnknownCustomer() {
        assertRejected("BW", 10, "OTHER");
    }

    @Test
    void rejectsNullPrintType() {
        assertRejected(null, 10, "STAFF");
    }

    // ДОП ПРОВЕРКИ
    @Test
    void acceptsMinimumPageCount() {
        assertAmount(5.0, service.submit("BW", 1, "STAFF", false, false));
    }
    @Test
    void acceptsMaximumPageCount() {
        assertAmount(2500.0, service.submit("BW", 500, "STAFF", false, false));
    }
    @Test
    void urgentAndDeliveryAreAddedTogether() {
        assertAmount(350.0, service.submit("BW", 10, "STAFF", true, true));
    }
    @Test
    void studentDiscountDoesNotApplyToAdditionalServices() {
        assertAmount(345.0, service.submit("BW", 10, "STUDENT", true, true));
    }
    @Test
    void studentAndStaffHaveDifferentPrices() {
        String staffResult = service.submit("BW", 10, "STAFF", false, false);
        String studentResult = service.submit("BW", 10, "STUDENT", false, false);

        assertAmount(50.0, staffResult);
        assertAmount(45.0, studentResult);
    }
    @Test
    void separateServicesShouldHaveIndependentHistory() {
        PrintService anotherService = new PrintService();

        service.submit("BW", 10, "STAFF", false, false);

        assertEquals(1, service.getHistorySize());
        assertEquals(0, anotherService.getHistorySize());
    }

    @Test
    void blackAndWhiteForTeacher() {
        String result = service.submit("BW", 10, "TEACHER", false, false);

        assertEquals("OK:42.5", result);
    }

    @Test
    void colorForTeacher() {
        String result = service.submit("COLOR", 10, "TEACHER", false, false);

        assertEquals("OK:127.5", result);
    }

    @Test
    void colorForTeacherWithUrgent() {
        String result = service.submit("COLOR", 10, "TEACHER", true, false);

        assertEquals("OK:227.5", result);
    }

    private void assertRejected(String type, int pages, String customer) {
        int historySizeBefore = service.getHistorySize();

        String result = service.submit(type, pages, customer, false, false);

        assertAll(
                () -> assertFalse(result.startsWith("OK"),
                        "Недопустимая заявка не должна завершаться успехом"),
                () -> assertEquals(historySizeBefore, service.getHistorySize(),
                        "Отклонённая заявка не должна сохраняться")
        );
    }

    private void assertAmount(double expected, String result) {
        assertTrue(result.startsWith("OK:"));
        assertEquals(expected, Double.parseDouble(result.substring(3)), 0.000001);
    }
    @Test
    void saveFailureShouldNotReturnSuccess() {
        OrderRepository failingRepository = new OrderRepository() {
            @Override
            public void save(PrintOrder order) {
                throw new IllegalStateException("Storage failure");
            }

            @Override
            public List<PrintOrder> findAll() {
                return new ArrayList<>();
            }

            @Override
            public int count() {
                return 0;
            }

            @Override
            public void clear() {
            }
        };

        PrintService failingService = new PrintService(failingRepository);

        assertThrows(
                IllegalStateException.class,
                () -> failingService.submit("BW", 10, "STAFF", false, false)
        );

        assertEquals(0, failingService.getHistorySize());
    }
}
