package org.linhtk.payment.repository.impl;

import org.linhtk.payment.dao.Datastore;
import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.repository.CustomerRepository;

public class CustomerRepositoryImpl implements CustomerRepository {
    // In a real implementation, this would interact with a database
    // Here, we provide a simple in-memory implementation for demonstration
    private final Datastore datastore;

    public CustomerRepositoryImpl(Datastore datastore) {
        this.datastore = datastore;
    }
    @Override
    public Customer findById(String id) {
        return datastore.getCustomers().stream()
                .filter(c -> c.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    @Override
    public void save(Customer customer) {
        //simulate auto-increment ID
        if (customer.getId() == null) {
            customer.setId(datastore.getCustomers().size() + 1 + "");
        }
        datastore.getCustomers().add(customer);
    }

    @Override
    public void update(Customer customer) {
        datastore.getCustomers().removeIf(c -> c.getId().equals(customer.getId()));
        datastore.getCustomers().add(customer);
    }

    @Override
    public void delete(String id) {
        datastore.getCustomers().removeIf(c -> c.getId().equals(id));
    }
}
