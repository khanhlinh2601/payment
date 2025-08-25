package org.linhtk.payment.service.impl;

import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;
import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.dto.PaymentTransaction;
import org.linhtk.payment.dto.PaymentTransactionState;
import org.linhtk.payment.repository.PaymentTransactionRepository;
import org.linhtk.payment.service.BillService;
import org.linhtk.payment.service.CustomerService;
import org.linhtk.payment.service.PaymentTransactionService;

import java.time.LocalDate;
import java.util.UUID;

public class PaymentTransactionServiceImpl implements PaymentTransactionService {

    private final BillService billService;
    private final CustomerService customerService;
    private final PaymentTransactionRepository paymentTransactionRepository;

    public PaymentTransactionServiceImpl(BillService billService, CustomerService customerService,
                                         PaymentTransactionRepository paymentTransactionRepository) {
        this.billService = billService;
        this.customerService = customerService;
        this.paymentTransactionRepository = paymentTransactionRepository;
    }

    @Override
    public void processPayment(String customerId, String billId) {
        if (customerId == null || customerId.isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }

        if (billId == null || billId.isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }

        Bill bill = billService.get(billId);
        if (bill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + billId);
        }

        if (!bill.getCustomerId().equals(customerId)) {
            throw new IllegalArgumentException("Bill " + billId + " does not belong to customer " + customerId);
        }

        if (bill.getState() == BillState.PAID) {
            throw new IllegalStateException("Bill " + billId + " has already been paid");
        }

        Customer customer = customerService.get(customerId);
        if (customer == null) {
            throw new IllegalArgumentException("Customer not found with ID: " + customerId);
        }

        if (customer.getBalance() < bill.getAmount()) {
            throw new IllegalStateException("Customer " + customerId +
                                           " has insufficient funds to pay bill " + billId +
                                           ". Required: " + bill.getAmount() +
                                           ", Available: " + customer.getBalance());
        }

        customerService.updateBalance(customerId, -bill.getAmount());

        billService.updatePaymentStatus(billId, BillState.PAID);

        PaymentTransaction transaction = new PaymentTransaction();
        transaction.setId(UUID.randomUUID().toString());
        transaction.setAmount(bill.getAmount());
        transaction.setPaymentDate(LocalDate.now());
        transaction.setState(PaymentTransactionState.PROCESSED);
        transaction.setBillId(billId);
        transaction.setCustomerId(customerId);

        paymentTransactionRepository.save(transaction);
    }
}
