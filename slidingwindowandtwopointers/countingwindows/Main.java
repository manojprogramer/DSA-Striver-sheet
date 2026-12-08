package com.manoj.slidingwindowandtwopointers.countingwindows;

public class Main {
    public static void main(String[] args) {
        String s = "ccabcc";
        int[] nums = {1, 1, 2, 1, 1};
//        NumberOfSubstringsContainingAllThreeCharacters n = new NumberOfSubstringsContainingAllThreeCharacters();
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBruteForceApproach(s));
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBetterApproach(s));
//        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersOptimalApproach(s));
//        BinarySubArraysWithSum b = new BinarySubArraysWithSum();
//        System.out.println(b.binarySubArrayWithSumBruteForceApproach(nums,3));
//        System.out.println(b.binarySubArrayWithSumBetterApproach(nums,3));
//        System.out.println(b.binarySubArrayWithOptimalApproach(nums,3));
        CountNumberOfNiceSubArrays c = new CountNumberOfNiceSubArrays();
        System.out.println(c.countNumberOfNiceSubArraysBruteForceApproach(nums,3));
        System.out.println(c.countNumberOfNiceSubArrayBetterApproach(nums,3));
        System.out.println(c.countNumberOfNiceSubArrayOptimalApproach(nums,3));
    }
}

