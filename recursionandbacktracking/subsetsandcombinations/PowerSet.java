package com.manoj.recursionandbacktracking.subsetsandcombinations;

import java.util.ArrayList;
import java.util.List;

public class PowerSet {
    public List<List<Integer>> powerSet(int[] nums){
        List<List<Integer>> ans = new ArrayList<>();
        generate(0,nums,new ArrayList<>(),ans);
        return ans;
    }
    public void generate(int index, int[] nums,List<Integer> list, List<List<Integer>> ans){
        if(index == nums.length){
            ans.add(new ArrayList<>(list));
            return;
        }

//        PICK
        list.add(nums[index]);
        generate(index+1,nums,list,ans);

//        NOT PICK
        list.remove(list.size()-1);
        generate(index+1,nums,list,ans);
    }
}
