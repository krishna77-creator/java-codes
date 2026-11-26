package com.krishna.prep.payflow;

import java.util.ArrayList;

public class PaymentListDemo {
    public static void main(String[] args) {
        ArrayList<Payment> payments = new ArrayList<>();

        Payment b1 = new Payment("P1", 250.0, "USD");
        Payment b2 = new Payment("P2", 1000.0, "EUR");
        Payment b3 = new Payment("P3", 1500.0, "INR");

        payments.add(b1);
        payments.add(b2);
        payments.add(b3);

        double count = 0;
        for (Payment pay : payments){
            System.out.println(pay.getId() + " " + pay.getAmount() );
            count += pay.getAmount();
        }
        System.out.println("Total of all amounts: " + count);

        int high = 0;
        for (Payment pay : payments){
            if(pay.isHighValue()){
                high++;
            }
        }
        System.out.println(high);

    }
}
