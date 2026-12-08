package com.manoj.slidingwindowandtwopointers.countingwindows;

import java.util.HashMap;
import java.util.Map;

public class CountNumberOfNiceSubArrays {
    public int countNumberOfNiceSubArraysBruteForceApproach(int[] nums, int k){
        int count = 0;
        for(int i = 0; i < nums.length; i++){
            int oddCount = 0;
            for(int j = i; j < nums.length; j++){
                if(nums[i]%2 != 0) oddCount++;
                if(oddCount == k) count++;
            }
        }
        return count;
    }
    public int countNumberOfNiceSubArrayBetterApproach(int[] nums, int k){
        int count = 0;
        int oddCount = 0;
        Map<Integer,Integer> map = new HashMap<>();
        map.put(0,1);
        for(int i = 0; i < nums.length; i++){
            if(nums[i]%2 != 0) oddCount++;
            int remain = oddCount-k;
            count += map.getOrDefault(remain,0);
            map.put(oddCount,map.getOrDefault(oddCount,0)+1);
        }
        return count;
    }
    public int countNumberOfNiceSubArrayOptimalApproach(int[] nums, int k){
        return atMost(nums,k)-atMost(nums,k-1);
    }
    public int atMost(int[] nums, int k){
        int left = 0, right = 0, sum = 0, count = 0;
        while(right < nums.length){
            sum += nums[right]%2;
            while(sum > k){
                sum -= nums[left]%2;
                left++;
            }
            count += right-left+1;
            right++;
        }
        return count;
    }
}
