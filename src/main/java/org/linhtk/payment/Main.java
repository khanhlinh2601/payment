package org.linhtk.payment;

import org.linhtk.payment.dao.Datastore;
import org.linhtk.payment.repository.BillRepository;
import org.linhtk.payment.repository.CustomerRepository;
import org.linhtk.payment.repository.PaymentTransactionRepository;
import org.linhtk.payment.repository.impl.BillRepositoryImpl;
import org.linhtk.payment.repository.impl.CustomerRepositoryImpl;
import org.linhtk.payment.repository.impl.PaymentTransactionRepositoryImpl;
import org.linhtk.payment.service.BillService;
import org.linhtk.payment.service.CustomerService;
import org.linhtk.payment.service.PaymentTransactionService;
import org.linhtk.payment.service.impl.BillServiceImpl;
import org.linhtk.payment.service.impl.CustomerServiceImpl;
import org.linhtk.payment.service.impl.PaymentTransactionServiceImpl;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        //DI Container
        System.out.println("Payment Service is running...");
        Datastore datastore = new Datastore();
        // Initialize repositories and services
        CustomerRepository customerRepository = new CustomerRepositoryImpl(datastore);
        CustomerService customerService = new CustomerServiceImpl(customerRepository);

        BillRepository billRepository = new BillRepositoryImpl(datastore);
        BillService billService = new BillServiceImpl(billRepository);

        PaymentTransactionRepository paymentTransactionRepository = new PaymentTransactionRepositoryImpl(datastore);
        PaymentTransactionService paymentTransactionService = new PaymentTransactionServiceImpl(billService, customerService, paymentTransactionRepository);

        //Create a customer
        customerService.create("Momo", 1000.0);
        customerService.create("Zalopay", 2000.0);
        customerService.create("ShoppePay", 3000.0);

        //Create some bills for testing
        billService.create("1", "Electric Company", "Electricity", 150.0);
        billService.create("1", "Water Company", "Water", 75.0);
        billService.create("2", "Internet Provider", "Internet", 60.0);
        billService.create("3", "Phone Company", "Phone", 90.0);
        billService.create("2", "Gas Company", "Gas", 120.0);

        Scanner scanner = new Scanner(System.in);
        System.out.print("Enter customer ID to login: ");
        String customerId = scanner.nextLine();
        try {
            var customer = customerService.get(customerId);
            if (customer == null) {
                System.out.println("Customer not found with ID: " + customerId);
                return;
            }
            System.out.println("Welcome " + customer.getName() + "! Your current balance is: " + customer.getBalance());
        }
        catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
            return;
        }

        boolean exit = false;
        while (!exit) {
            showMenu();
            String choice = scanner.nextLine();
            switch (choice) {
                case "1":
                    System.out.print("Enter amount to cash in: ");
                    double amount = Double.parseDouble(scanner.nextLine());
                    customerService.updateBalance(customerId, amount);
                    System.out.println("New balance: " + customerService.get(customerId).getBalance());
                    break;
                case "2":
                    // List Bill format table with id, provider, type, amount, state, dueDate
                    System.out.printf("%-10s %-20s %-15s %-10s %-10s %-15s%n", "Bill ID", "Provider", "Type", "Amount", "State", "Due Date");
                    billService.search(customerId, null, null).forEach(bill -> {
                        System.out.printf("%-10s %-20s %-15s %-10.2f %-10s %-15s%n",
                                bill.getId(),
                                bill.getProvider(),
                                bill.getType(),
                                bill.getAmount(),
                                bill.getState(),
                                bill.getDueDate());
                    });
                    break;
                case "3":
                    System.out.println("Enter Bill ID to pay: ");
                    String billId = scanner.nextLine();
                    try {
                        paymentTransactionService.processPayment(customerId, billId);
                        System.out.println("Payment successful for Bill ID: " + billId);
                        System.out.println("New balance: " + customerService.get(customerId).getBalance());
                    } catch (IllegalArgumentException | IllegalStateException e) {
                        System.out.println("Payment failed: " + e.getMessage());
                    }
                    break;
                case "4":
                    System.out.println("Due Date - Feature not implemented yet.");
                    break;
                case "5":
                    System.out.println("Schedule Payment - Feature not implemented yet.");
                    break;
                case "6":
                    System.out.println("List Payment History - Feature not implemented yet.");
                    break;
                case "7":
                    System.out.println("Search Bill by Provider - Feature not implemented yet.");
                    break;
                case "8":
                    exit = true;
                    System.out.println("Exiting... Goodbye!");
                    break;
                default:
                    System.out.println("Invalid option. Please try again.");
            }
        }

    }

    public static void showMenu() {
        System.out.println("1. Cash In");
        System.out.println("2. List Bill");
        System.out.println("3. Pay Bill");
        System.out.println("4. Due Date");
        System.out.println("5. Schedule Payment");
        System.out.println("6. List Payment History");
        System.out.println("7. Search Bill by Provider");
        System.out.println("8. Exit");
        System.out.print("Select an option: ");
    }

}
