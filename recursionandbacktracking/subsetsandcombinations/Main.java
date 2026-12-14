package com.manoj.recursionandbacktracking.subsetsandcombinations;

public class Main {
    public static void main(String[] args) {
        int[] nums = {1,2,3};
//        String s = "34";
//        PowerSet p = new PowerSet();
//        System.out.println(p.powerSet(nums));
//        GenerateParenthesis g = new GenerateParenthesis();
//        System.out.println(g.generateParenthesis(3));
//        LetterCombinationsOfPhoneNumber l = new LetterCombinationsOfPhoneNumber();
//        System.out.println(l.letterCombinationsOfPhoneNumberApproach1(s));
//        System.out.println(l.letterCombinationsOfPhoneNumberApproach2(s));
        SubSetI s = new SubSetI();
        System.out.println(s.subsetI(nums));

    }
}
