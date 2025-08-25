package org.linhtk.payment.dao;

import org.linhtk.payment.dto.Bill;
import org.linhtk.payment.dto.Customer;
import org.linhtk.payment.dto.PaymentTransaction;

import java.util.HashSet;
import java.util.Set;

//This class simulates a simple in-memory datastore for Customers, PaymentTransactions, and Bills.
public class Datastore {
    private Set<Customer> customers = new HashSet<>();
    private Set<PaymentTransaction> transactions = new HashSet<>();
    private Set<Bill> bills = new HashSet<>();

    public Set<Customer> getCustomers() {
        return customers;
    }

    public Set<PaymentTransaction> getTransactions() {
        return transactions;
    }

    public Set<Bill> getBills() {
        return bills;
    }
}
