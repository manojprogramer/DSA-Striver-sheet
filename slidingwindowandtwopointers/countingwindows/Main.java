package com.manoj.slidingwindowandtwopointers.countingwindows;

public class Main {
    public static void main(String[] args) {
        String s = "ccabcc";
        int[] nums = {1, 1, 0, 1, 0, 0, 1};
//        NumberOfSubstringsContainingAllThreeCharacters n = new NumberOfSubstringsContainingAllThreeCharacters();
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBruteForceApproach(s));
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBetterApproach(s));
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersOptimalApproach(s));
        BinarySubArraysWithSum b = new BinarySubArraysWithSum();
        System.out.println(b.binarySubArrayWithSumBruteForceApproach(nums,3));
        System.out.println(b.binarySubArrayWithSumBetterApproach(nums,3));
        System.out.println(b.binarySubArrayWithOptimalApproach(nums,3));
    }
}

