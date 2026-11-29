package com.krishna.prep.practicedays;

public class PaymentFeeCalculator {
    private static final double MINIMUM_FEE = 1.00;
    private static final double MAXIMUM_FEE = 50.00;
    private static final double CARD_RATE = 0.025;
    private static final double BANK_FLAT_FEE = 0.50;
    private static final double  WALLET_RATE= 0.01;
    private static final double FOREIGN_FEE = 2.00;

    public static double calculateFee(String method, String currency, double amount){
        double fee = switch (method){
            case "CARD" -> amount * CARD_RATE;
            case "BANK" ->  BANK_FLAT_FEE;
            case "WALLET" -> amount * WALLET_RATE;
            default -> throw new IllegalArgumentException("Unknown payment method: " + method);
        };

        if(!"USD".equals(currency)){
            fee += FOREIGN_FEE;
        }

        fee = Math.max(fee, MINIMUM_FEE);
        fee = Math.min(fee, MAXIMUM_FEE);

        return fee;
    }

    public static void main(String[] args) {
        try {
            System.out.println("CARD USD 100 -> " + calculateFee("CARD", "USD", 100));       // expected 2.5
            System.out.println("BANK USD 100 -> " + calculateFee("BANK", "USD", 100));       // expected 1.0
            System.out.println("WALLET EUR 300 -> " + calculateFee("WALLET", "EUR", 300));   // expected 5.0
            System.out.println("CARD USD 5000 -> " + calculateFee("CARD", "USD", 5000));     // expected 50.0
            System.out.println("CRYPTO USD 100 -> " + calculateFee("CRYPTO", "USD", 100));   // expected Rejected (must be last)
        } catch (IllegalArgumentException e){
            System.out.println("Rejected: " + e.getMessage());
        }

    }
}
