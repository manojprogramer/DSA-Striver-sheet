package com.manoj.slidingwindowandtwopointers.countingwindows;

import java.util.HashMap;
import java.util.Map;

public class BinarySubArraysWithSum {
    public int binarySubArrayWithSumBruteForceApproach(int[] nums, int goal){
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            int sum = 0;
            for(int j = 0; j < nums.length; j++){
                sum += nums[i];
                if(sum == goal) count++;
            }
        }
        return count;
    }
    public int binarySubArrayWithSumBetterApproach(int[] nums, int goal){
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        int sum = 0,count = 0;
        for(int i = 0; i < nums.length; i++){
            sum += nums[i];
            int remain = sum-goal;
            count += map.getOrDefault(remain,0);
            map.put(sum,map.getOrDefault(sum,0)+1);
        }
        return count;
    }
    public int binarySubArrayWithOptimalApproach(int[] nums, int goal){
        return atMost(nums,goal)-atMost(nums,goal-1);
    }
    public int atMost(int[] nums, int goal){
        int left = 0, right = 0, sum = 0;
        int count = 0;
        while(right < nums.length){
            sum += nums[right];
            while(sum > goal) {
                sum -= nums[left];
                left++;
            }
            count += right-left+1;
            right++;
        }
        return count;
    }
}
