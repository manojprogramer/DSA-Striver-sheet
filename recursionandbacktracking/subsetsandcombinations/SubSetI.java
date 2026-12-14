package com.manoj.recursionandbacktracking.subsetsandcombinations;

import java.util.ArrayList;
import java.util.List;

public class SubSetI {
    public List<List<Integer>> subsetI(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        subset(0,nums,new ArrayList<>(),ans);
        return ans;
    }
    public void subset(int index, int[] nums, List<Integer> list, List<List<Integer>> ans){
        if(index == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

        list.add(nums[index]);
        subset(index+1,nums,list,ans);

        list.remove(list.size()-1);
        subset(index+1,nums,list,ans);

    }
}
