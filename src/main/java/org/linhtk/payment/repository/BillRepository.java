package org.linhtk.payment.repository;

import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;

import java.util.List;

public interface BillRepository {
    //create, read, update, delete
    void save(Bill bill);
    Bill findById(String id);
    void update(Bill bill);
    void delete(String id);
    List<Bill> findAll();
    List<Bill> search(String customerId, String provider, BillState state);


}
