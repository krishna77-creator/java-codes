package com.krishna.prep.leetcodes;

import java.util.List;
import java.util.ArrayList;

public class KidsCandies {


    public static List<Boolean> kidsWithCandies(int[] candies, int extracandies){
        List<Boolean> result = new ArrayList<>();
        int greatestCandies = 0;
        for (int candy : candies) {
            if(candy > greatestCandies){
                greatestCandies = candy;
            }
        }
        for(int candy: candies){
            int sum =  candy + extracandies;
            if(sum<greatestCandies){
                result.add(false);
            }
            else {
                result.add(true);
            }
        }
        return result;
    }


    public static void main(String[] args) {
        int[] candies = {2,3,5,1,3};
        int extracandies = 3;
        System.out.println(kidsWithCandies(candies, extracandies));
    }

}
