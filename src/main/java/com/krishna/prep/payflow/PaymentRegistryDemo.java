package com.krishna.prep.payflow;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;

public class PaymentRegistryDemo {
    public static void main(String[] args) {
        List<Payment> payments = new ArrayList<Payment>();
        HashMap<String, Payment> paymentById = new HashMap<String, Payment>();

        Payment payment1 = new Payment("P1", 150.0, "USD");
        Payment payment2 = new Payment("P2", 1000.0, "EUR");
        Payment payment3 = new Payment("P3", 1500.0, "INR");

        payments.add(payment1);
        payments.add(payment2);
        payments.add(payment3);
        
        for(Payment Pay : payments){
            paymentById.put(Pay.getId(),Pay);
        }

        Payment found = paymentById.get("P2");
        System.out.println("Found " + found.getId() + ": " + found.getAmount() +  " " + found.getCurrency());

        HashSet<String> processedIds = new HashSet<String>();
        String[] incomingIds = {"P1", "P2", "P1"};

        for (String i: incomingIds){
            if (processedIds.contains(i)){
                System.out.println("Duplicate, rejected: " + i);
            }
            else {
                processedIds.add(i);
                System.out.println("Processed: " + i);
            }
        }

    }
}
