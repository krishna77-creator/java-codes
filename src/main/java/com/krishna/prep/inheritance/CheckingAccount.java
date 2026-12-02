package com.krishna.prep.inheritance;

public class CheckingAccount extends BankAccount {
    private double overdraftLimit;

    public CheckingAccount(String accountNumber, double balance, double overdraftLimit){
        super(accountNumber, balance);
        this.overdraftLimit = overdraftLimit;
    }

    public double getOverdraftLimit(){
        return overdraftLimit;
    }

    @Override
    public void printSummary(){
        super.printSummary();
        System.out.println("Overdraft Limit: " + getOverdraftLimit());
    }
}
