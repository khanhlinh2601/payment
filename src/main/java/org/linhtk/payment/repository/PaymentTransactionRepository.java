package org.linhtk.payment.repository;

import org.linhtk.payment.dto.PaymentTransaction;

public interface PaymentTransactionRepository {
    void save(PaymentTransaction paymentTransaction);
}
