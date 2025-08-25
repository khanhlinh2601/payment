package org.linhtk.payment.service;

public interface PaymentTransactionService {
    void processPayment(String customerId, String billId);
}
