package com.krishna.prep.inheritance;

public class SavingsAccount extends BankAccount {
    private double interestRate;

    public SavingsAccount(String accountNumber, double balance, double interestRate){
        super(accountNumber, balance);
        this.interestRate = interestRate;
    }

    public double getInterestRate(){
        return interestRate;
    }

    public void addInterest(){
        double interest = getBalance() * interestRate;
        deposit(interest);
    }

    @Override
    public void printSummary() {
        super.printSummary();
        System.out.println("Interest Rate: " + interestRate);
    }
}
