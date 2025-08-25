package org.linhtk.payment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;
import org.linhtk.payment.repository.BillRepository;
import org.linhtk.payment.service.BillService;
import org.linhtk.payment.service.impl.BillServiceImpl;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

import java.time.LocalDate;

public class BillServiceTests {
    private BillRepository mockRepository;
    private BillService billService;

    @BeforeEach
    public void setUp() {
        mockRepository = mock(BillRepository.class);
        billService = new BillServiceImpl(mockRepository);
    }

    @Test
    public void create_WithValidInputs_ShouldSaveBill() {
        String customerId = "cust123";
        String provider = "Electric Company";
        String type = "Electricity";
        double amount = 100.0;


        billService.create(customerId, provider, type, amount);

        // Assert
        verify(mockRepository).save(argThat(bill ->
            bill.getCustomerId().equals(customerId) &&
            bill.getProvider().equals(provider) &&
            bill.getType().equals(type) &&
            bill.getAmount() == amount &&
            bill.getState() == BillState.NOT_PAID &&
            bill.getDueDate().equals(LocalDate.now().plusDays(30))
        ));
    }

    @Test
    public void create_WithNullCustomerId_ShouldThrowException() {
        String customerId = null;
        String provider = "Electric Company";
        String type = "Electricity";
        double amount = 100.0;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            billService.create(customerId, provider, type, amount);
        });

        assertEquals("Customer ID cannot be null or empty", exception.getMessage());
        verify(mockRepository, never()).save(any(Bill.class));
    }

    @Test
    public void create_WithEmptyCustomerId_ShouldThrowException() {
        String customerId = "";
        String provider = "Electric Company";
        String type = "Electricity";
        double amount = 100.0;

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            billService.create(customerId, provider, type, amount);
        });

        assertEquals("Customer ID cannot be null or empty", exception.getMessage());
        verify(mockRepository, never()).save(any(Bill.class));
    }
}
