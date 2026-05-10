package com.example.bank_system;

import java.util.ArrayList;

public class CustomerManager {
    private static ArrayList<Customer> customers = new ArrayList<>();

    public static void addCustomer(Customer c) {
        customers.add(c);
    }

    public static Customer findByName(String name) {
        for (Customer c : customers) {
            if (c.getName().equalsIgnoreCase(name)) return c;
        }
        return null;
    }

    public static ArrayList<Customer> getAllCustomers() {
        return customers;
    }
}
