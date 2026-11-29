package com.krishna.prep.leetcodes;


public class RichestCustomerWealth {
    public static int maximumWealth(int[][] accounts) {
        int richestWealth =0;
        for (int row = 0; row < accounts.length; row++) {
            int customerWealth = 0;
            for (int column = 0; column < accounts[row].length; column++) {
                customerWealth += accounts[row][column];
            }
            richestWealth = Math.max(customerWealth, richestWealth);
        }
        return richestWealth;
    }

    public static void main(String[] args) {
        int[][] values = {
                {1,5},
                {7,3},
                {3,50}
        };
        System.out.println(maximumWealth(values));
    }
}
