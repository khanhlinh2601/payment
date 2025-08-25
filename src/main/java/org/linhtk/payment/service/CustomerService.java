package org.linhtk.payment.service;

import org.linhtk.payment.dto.Customer;

public interface CustomerService {
    void create(String name, double balance);
    Customer get(String id);
    void update(String id, String name, double balance);
    void delete(String id);
    void updateBalance(String id, double amount);
}
