package org.linhtk.payment.repository.impl;

import org.linhtk.payment.dao.Datastore;
import org.linhtk.payment.dto.PaymentTransaction;
import org.linhtk.payment.repository.PaymentTransactionRepository;

public class PaymentTransactionRepositoryImpl implements PaymentTransactionRepository {

    private Datastore datastore;
    public PaymentTransactionRepositoryImpl(Datastore datastore) {
        this.datastore = datastore;
    }
    @Override
    public void save(PaymentTransaction paymentTransaction) {
        if (paymentTransaction.getId() == null) {
            paymentTransaction.setId(datastore.getTransactions().size() + 1 + "");
        }
        datastore.getTransactions().add(paymentTransaction);
    }
}
