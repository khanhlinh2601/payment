package org.linhtk.payment.dto;

import java.time.LocalDate;

public class PaymentTransaction {
    private String id;
    private double amount;
    private LocalDate paymentDate;
    private PaymentTransactionState state;
    private String billId;
    private String customerId;

    public PaymentTransaction() {
    }

    public PaymentTransaction(String id, double amount, LocalDate paymentDate, PaymentTransactionState state, String billId, String customerId) {
        this.id = id;
        this.amount = amount;
        this.paymentDate = paymentDate;
        this.state = state;
        this.billId = billId;
        this.customerId = customerId;
    }

    public String getId() {
        return id;
    }

    public void setId(String id) {
        this.id = id;
    }

    public double getAmount() {
        return amount;
    }

    public void setAmount(double amount) {
        this.amount = amount;
    }

    public LocalDate getPaymentDate() {
        return paymentDate;
    }

    public void setPaymentDate(LocalDate paymentDate) {
        this.paymentDate = paymentDate;
    }

    public PaymentTransactionState getState() {
        return state;
    }

    public void setState(PaymentTransactionState state) {
        this.state = state;
    }

    public String getBillId() {
        return billId;
    }

    public void setBillId(String billId) {
        this.billId = billId;
    }

    public String getCustomerId() {
        return customerId;
    }

    public void setCustomerId(String customerId) {
        this.customerId = customerId;
    }
}
