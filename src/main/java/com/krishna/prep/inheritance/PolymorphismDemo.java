package com.krishna.prep.inheritance;

import java.util.ArrayList;
import java.util.List;

public class PolymorphismDemo {
    public static void printStatement(BankAccount account){
        System.out.println("----Monthly Statement-----");
        account.printSummary();
    }

    public static void main(String[] args) {
        List<BankAccount> accounts = new ArrayList<>();
        accounts.add(new BankAccount("B1", 500.0));
        accounts.add(new SavingsAccount("S1", 1000.0, 0.05));
        accounts.add(new CheckingAccount("C1", 300.0, 200.0));

        for(BankAccount account : accounts){
            printStatement(account);
        }

    }
}
