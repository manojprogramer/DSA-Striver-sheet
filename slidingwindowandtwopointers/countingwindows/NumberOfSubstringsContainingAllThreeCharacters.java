package com.manoj.slidingwindowandtwopointers.countingwindows;

import java.util.Arrays;

public class NumberOfSubstringsContainingAllThreeCharacters {
    public int numberOfSubStringsContainingAllThreeCharactersBruteForceApproach(String s){
        int count = 0;
        for(int i = 0; i < s.length(); i++){
            int[] hash = new int[3];
            for(int j = i; j < s.length(); j++){
                hash[s.charAt(j)-'a'] = 1;
                if(hash[0]+hash[1]+hash[2] == 3)
                    count++;
            }
        }
        return count;
    }
    public int numberOfSubStringsContainingAllThreeCharactersBetterApproach(String s){
        int count = 0;
        int n = s.length();
        for(int i = 0; i < s.length(); i++){
            int[] hash = new int[3];
            for(int j = i; j < s.length(); j++){
                hash[s.charAt(j)-'a'] = 1;
                if(hash[0]+hash[1]+hash[2] == 3)
                {
                    count += n-j;
                    break;
                }
            }
        }
        return count;
    }
    public int numberOfSubStringsContainingAllThreeCharactersOptimalApproach(String s){
        int count = 0;
        int n = s.length();
        int min = 0;
        int[] hash = new int[3];
        Arrays.fill(hash,-1);
        for(int i = 0; i < s.length(); i++){
            hash[s.charAt(i)-'a'] = i;
            if(hash[0] != -1 && hash[1] != -1 && hash[2] != -1){
                min = Math.min(hash[0],hash[1]);
                min = Math.min(min,hash[2]);
                count = count+(1+min);
            }
        }
        return count;
    }

}
