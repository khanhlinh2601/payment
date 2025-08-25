package org.linhtk.payment.repository;

import org.linhtk.payment.dto.Customer;

public interface CustomerRepository {
    Customer findById(String id);
    void save(Customer customer);
    void update(Customer customer);
    void delete(String id);
}
