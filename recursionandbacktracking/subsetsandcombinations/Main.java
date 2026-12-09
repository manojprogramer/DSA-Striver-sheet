package com.manoj.recursionandbacktracking.subsetsandcombinations;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
//        PowerSet p = new PowerSet();
//        System.out.println(p.powerSet(nums));
        GenerateParenthesis g = new GenerateParenthesis();
        System.out.println(g.generateParenthesis(3));

    }
}
