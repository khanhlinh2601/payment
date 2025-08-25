package org.linhtk.payment.repository.impl;

import org.linhtk.payment.dao.Datastore;
import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;
import org.linhtk.payment.repository.BillRepository;

import java.util.List;
import java.util.stream.Collectors;

public class BillRepositoryImpl implements BillRepository {

    private final Datastore datastore;

    public BillRepositoryImpl(Datastore datastore) {
        this.datastore = datastore;
    }

    @Override
    public void save(Bill bill) {
        // Simulate auto-increment ID if not provided
        if (bill.getId() == null) {
            bill.setId(datastore.getBills().size() + 1 + "");
        }
        datastore.getBills().add(bill);
    }

    @Override
    public Bill findById(String id) {
        return datastore.getBills().stream()
                .filter(b -> b.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void update(Bill bill) {
        datastore.getBills().removeIf(b -> b.getId().equals(bill.getId()));
        datastore.getBills().add(bill);
    }

    @Override
    public void delete(String id) {
        datastore.getBills().removeIf(b -> b.getId().equals(id));
    }

    @Override
    public List<Bill> findAll() {
        return datastore.getBills().stream()
                .collect(Collectors.toList());
    }

    @Override
    public List<Bill> search(String customerId, String provider, BillState state) {
        return datastore.getBills().stream()
                .filter(b -> customerId == null || b.getCustomerId().equals(customerId))
                .filter(b -> provider == null || b.getProvider().equalsIgnoreCase(provider))
                .filter(b -> state == null || b.getState() == state)
                .collect(Collectors.toList());
    }

}
