package org.linhtk.payment.service;

import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;

import java.util.List;

public interface BillService {
    void create(String customerId, String provider, String type, double amount);
    Bill get(String id);
    void update(String id, String customerId, String provider, double amount);
    void delete(String id);
    List<Bill> search(String customerId, String provider, BillState state);
    Bill updatePaymentStatus(String id, BillState state);
}
