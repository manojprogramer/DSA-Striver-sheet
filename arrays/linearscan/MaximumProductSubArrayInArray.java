package com.manoj.arrays.linearscan;

public class MaximumProductSubArrayInArray {
    public int maximumProductSubArrayInArrayBruteForceApproach(int[] nums){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            for(int j = i; j < nums.length; j++){
                int product = 1;
                for(int k = i; k < j; k++){
                    product *= nums[k];
                    max = Math.max(product,max);
                }
            }
        }
        return max;
    }
    public int maximumProductSubArrayInArrayBetterApproach(int[] nums){
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            int product = 1;
            for(int j = i; j < nums.length; j++){
                    product *= nums[j];
                    max = Math.max(product,max);
                }
            }
        return max;
    }
    public int maximumProductSubArrayInOptimalApproach(int[] nums){
        int prefix = 1, suffix = 1;
        int max = Integer.MIN_VALUE;
        for(int i = 0; i < nums.length; i++){
            prefix *= nums[i];
            suffix *= nums[nums.length-i-1];
            max = Math.max(max,Math.max(prefix,suffix));
        }
        return max;
    }
}
