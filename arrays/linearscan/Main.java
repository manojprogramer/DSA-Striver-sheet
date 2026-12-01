package com.manoj.arrays.linearscan;

public class Main {
    public static void main(String[] args) {
        int[] nums = {-5, 0, -2};
        MaximumProductSubArrayInArray m = new MaximumProductSubArrayInArray();
        System.out.println(m.maximumProductSubArrayInArrayBruteForceApproach(nums));
        System.out.println(m.maximumProductSubArrayInArrayBetterApproach(nums));
        System.out.println(m.maximumProductSubArrayInOptimalApproach(nums));
    }
}

