package org.linhtk.payment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;
import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.dto.PaymentTransaction;
import org.linhtk.payment.dto.PaymentTransactionState;
import org.linhtk.payment.repository.PaymentTransactionRepository;
import org.linhtk.payment.service.BillService;
import org.linhtk.payment.service.CustomerService;
import org.linhtk.payment.service.PaymentTransactionService;
import org.linhtk.payment.service.impl.PaymentTransactionServiceImpl;
import org.mockito.ArgumentCaptor;

import java.time.LocalDate;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class PaymentTransactionTests {
    private BillService mockBillService;
    private CustomerService mockCustomerService;
    private PaymentTransactionRepository mockTransactionRepository;
    private PaymentTransactionService paymentService;

    @BeforeEach
    public void setUp() {
        mockBillService = mock(BillService.class);
        mockCustomerService = mock(CustomerService.class);
        mockTransactionRepository = mock(PaymentTransactionRepository.class);
        
        paymentService = new PaymentTransactionServiceImpl(
            mockBillService, 
            mockCustomerService, 
            mockTransactionRepository
        );
    }

    @Test
    public void processPayment_WhenAllValidationsPass_ShouldCompletePaymentSuccessfully() {
        String customerId = "cust123";
        String billId = "bill456";
        double billAmount = 50.0;
        double customerBalance = 100.0;

        Bill mockBill = new Bill();
        mockBill.setId(billId);
        mockBill.setCustomerId(customerId);
        mockBill.setAmount(billAmount);
        mockBill.setState(BillState.NOT_PAID);
        
        Customer mockCustomer = new Customer(customerId, "John Doe", customerBalance);

        when(mockBillService.get(billId)).thenReturn(mockBill);
        when(mockCustomerService.get(customerId)).thenReturn(mockCustomer);
        paymentService.processPayment(customerId, billId);
        verify(mockCustomerService).updateBalance(customerId, -billAmount);

        verify(mockBillService).updatePaymentStatus(billId, BillState.PAID);

        ArgumentCaptor<PaymentTransaction> transactionCaptor = ArgumentCaptor.forClass(PaymentTransaction.class);
        verify(mockTransactionRepository).save(transactionCaptor.capture());
        
        PaymentTransaction capturedTransaction = transactionCaptor.getValue();
        assertEquals(billAmount, capturedTransaction.getAmount());
        assertEquals(PaymentTransactionState.PROCESSED, capturedTransaction.getState());
        assertEquals(billId, capturedTransaction.getBillId());
        assertEquals(customerId, capturedTransaction.getCustomerId());
        assertEquals(LocalDate.now(), capturedTransaction.getPaymentDate());
        assertNotNull(capturedTransaction.getId(), "Transaction ID should not be null");
    }

    @Test
    public void processPayment_WhenCustomerDoesNotHaveSufficientFunds_ShouldThrowException() {
        String customerId = "cust123";
        String billId = "bill456";
        double billAmount = 100.0;
        double customerBalance = 50.0;
        
        Bill mockBill = new Bill();
        mockBill.setId(billId);
        mockBill.setCustomerId(customerId);
        mockBill.setAmount(billAmount);
        mockBill.setState(BillState.NOT_PAID);
        
        Customer mockCustomer = new Customer(customerId, "John Doe", customerBalance);
        
        when(mockBillService.get(billId)).thenReturn(mockBill);
        when(mockCustomerService.get(customerId)).thenReturn(mockCustomer);

        IllegalStateException exception = assertThrows(IllegalStateException.class, () -> {
            paymentService.processPayment(customerId, billId);
        });
        
        assertTrue(exception.getMessage().contains("insufficient funds"));
        assertTrue(exception.getMessage().contains("Required: " + billAmount));
        assertTrue(exception.getMessage().contains("Available: " + customerBalance));

        verify(mockCustomerService, never()).updateBalance(any(), anyDouble());
        verify(mockBillService, never()).updatePaymentStatus(any(), any());
        verify(mockTransactionRepository, never()).save(any());
    }
}
