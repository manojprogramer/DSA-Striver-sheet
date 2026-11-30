package com.manoj.slidingwindowandtwopointers.countingwindows;

public class Main {
    public static void main(String[] args) {
        String s = "ccabcc";
        NumberOfSubstringsContainingAllThreeCharacters n = new NumberOfSubstringsContainingAllThreeCharacters();
        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBruteForceApproach(s));
        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersBetterApproach(s));
        System.out.println(n.numberOfSubStringsContainingAllThreeCharactersOptimalApproach(s));
    }
}

