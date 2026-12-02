package com.krishna.prep.inheritance;

public class InheritanceDemo {
    public static void main(String[] args) {
        BankAccount basicAccount = new BankAccount("B1", 500.0);
        SavingsAccount savingsAccount = new SavingsAccount("S1", 1000.0, 0.05);

        basicAccount.printSummary();
        savingsAccount.printSummary();
        savingsAccount.addInterest();
        savingsAccount.printSummary();

    }
}
