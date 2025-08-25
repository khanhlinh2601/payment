package org.linhtk.payment;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.repository.CustomerRepository;
import org.linhtk.payment.service.CustomerService;
import org.linhtk.payment.service.impl.CustomerServiceImpl;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

public class CustomerServiceTests {
    private CustomerRepository mockRepository;
    private CustomerService customerService;

    @BeforeEach
    public void setUp() {
        mockRepository = mock(CustomerRepository.class);
        customerService = new CustomerServiceImpl(mockRepository);
    }

    @Test
    public void updateBalance_WhenCustomerExists_ShouldAddAmountToBalance() {
        String customerId = "cust123";
        double initialBalance = 100.0;
        double amountToAdd = 50.0;
        double expectedBalance = 150.0;

        Customer existingCustomer = new Customer(customerId, "John Doe", initialBalance);
        when(mockRepository.findById(customerId)).thenReturn(existingCustomer);

        // Act (When)
        customerService.updateBalance(customerId, amountToAdd);

        // Assert (Then)
        assertEquals(expectedBalance, existingCustomer.getBalance());
        verify(mockRepository).update(existingCustomer);
    }

    @Test
    public void updateBalance_WhenCustomerExistsAndAmountIsNegative_ShouldSubtractFromBalance() {
        String customerId = "cust123";
        double initialBalance = 100.0;
        double amountToSubtract = -30.0;
        double expectedBalance = 70.0;

        Customer existingCustomer = new Customer(customerId, "John Doe", initialBalance);
        when(mockRepository.findById(customerId)).thenReturn(existingCustomer);

        customerService.updateBalance(customerId, amountToSubtract);

        assertEquals(expectedBalance, existingCustomer.getBalance());
        verify(mockRepository).update(existingCustomer);
    }

    @Test
    public void updateBalance_WhenCustomerDoesNotExist_ShouldThrowException() {
        String nonExistentCustomerId = "nonexistent123";
        when(mockRepository.findById(nonExistentCustomerId)).thenReturn(null);

        IllegalArgumentException exception = assertThrows(IllegalArgumentException.class, () -> {
            customerService.updateBalance(nonExistentCustomerId, 100.0);
        });

        assertEquals("Customer not found with id: " + nonExistentCustomerId, exception.getMessage());
        verify(mockRepository, never()).update(any(Customer.class));
    }
}
