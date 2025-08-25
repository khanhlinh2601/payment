package org.linhtk.payment.service.impl;

import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.BillState;
import org.linhtk.payment.repository.BillRepository;
import org.linhtk.payment.service.BillService;

import java.time.LocalDate;
import java.util.List;

public class BillServiceImpl implements BillService {

    private BillRepository billRepository;

    public BillServiceImpl(BillRepository billRepository) {
        this.billRepository = billRepository;
    }

    @Override
    public void create(String customerId, String provider, String type, double amount) {
        if (customerId == null || customerId.isEmpty()) {
            throw new IllegalArgumentException("Customer ID cannot be null or empty");
        }
        if (provider == null || provider.isEmpty()) {
            throw new IllegalArgumentException("Provider cannot be null or empty");
        }
        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        Bill bill = new Bill();
        bill.setCustomerId(customerId);
        bill.setProvider(provider);
        bill.setAmount(amount);
        bill.setType(type);
        bill.setDueDate(LocalDate.now().plusDays(30));
        bill.setState(BillState.NOT_PAID);

        billRepository.save(bill);
    }

    @Override
    public Bill get(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }
        Bill bill = billRepository.findById(id);
        if (bill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }
        return bill;
    }

    @Override
    public void update(String id, String customerId, String provider, double amount) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }

        Bill existingBill = billRepository.findById(id);
        if (existingBill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }

        if (customerId != null && !customerId.isEmpty()) {
            existingBill.setCustomerId(customerId);
        }

        if (provider != null && !provider.isEmpty()) {
            existingBill.setProvider(provider);
        }

        if (amount > 0) {
            existingBill.setAmount(amount);
        }

        billRepository.update(existingBill);
    }

    @Override
    public void delete(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }

        Bill existingBill = billRepository.findById(id);
        if (existingBill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }

        billRepository.delete(id);
    }

    @Override
    public List<Bill> search(String customerId, String provider, BillState state) {
        return billRepository.search(customerId, provider, state);
    }

    @Override
    public Bill updatePaymentStatus(String id, BillState state) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Bill ID cannot be null or empty");
        }

        Bill existingBill = billRepository.findById(id);
        if (existingBill == null) {
            throw new IllegalArgumentException("Bill not found with ID: " + id);
        }

        existingBill.setState(state);
        billRepository.update(existingBill);

        return existingBill;
    }
}
