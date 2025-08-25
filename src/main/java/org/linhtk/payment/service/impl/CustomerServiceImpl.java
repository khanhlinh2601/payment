package org.linhtk.payment.service.impl;

import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.repository.CustomerRepository;
import org.linhtk.payment.service.CustomerService;

public class CustomerServiceImpl implements CustomerService {
    private CustomerRepository customerRepository;

    public CustomerServiceImpl(CustomerRepository customerRepository) {
        this.customerRepository = customerRepository;
    }

    @Override
    public void create(String name, double balance) {
        Customer customer = new Customer(name, balance);
        customerRepository.save(customer);
    }

    @Override
    public Customer get(String id) {
        if (id == null || id.isEmpty()) {
            throw new IllegalArgumentException("Customer id cannot be null or empty");
        }
        return customerRepository.findById(id);
    }

    @Override
    public void update(String id, String name, double balance) {
        Customer customer = new Customer(id, name, balance);
        customerRepository.update(customer);
    }

    @Override
    public void delete(String id) {
        customerRepository.delete(id);
    }

    @Override
    public void updateBalance(String id, double amount) {
        Customer customer = customerRepository.findById(id);
        if (customer != null) {
            customer.setBalance(customer.getBalance() + amount);
            customerRepository.update(customer);
        } else {
            throw new IllegalArgumentException("Customer not found with id: " + id);
        }
    }
}
