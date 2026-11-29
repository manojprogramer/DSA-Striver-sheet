package com.manoj.slidingwindowandtwopointers.slidingwindow;

import java.util.HashMap;
import java.util.Map;

public class LongestSubstringWithAtMostKCharacters {
    public int longestSubStringWithAtMostKCharactersBruteForceApproach(String s, int k){
        int maxLen = 0;
        for(int i = 0; i < s.length(); i++){
            Map<Character,Integer> map= new HashMap<>();
            for(int j = i; j < s.length(); j++){
                map.put(s.charAt(i),map.getOrDefault(s.charAt(i),0)+1);
                if(map.size() > k) break;
                maxLen = Math.max(maxLen,j-i+1);
            }
        }
        return maxLen;
    }
    public int longestSubStringWithAtMostKCharactersBetterApproach(String s, int k){
        int maxLen = 0, right = 0, left = 0;
        int  n = s.length();
        Map<Character,Integer> map = new HashMap<>();
        while(right < n){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            while(map.size() > k){
                map.replace(s.charAt(left),map.get(s.charAt(left))-1);
                if(map.get(s.charAt(left)) == 0) map.remove(s.charAt(left));
                left++;
            }
            maxLen = Math.max(maxLen,right-left+1);
            right++;

        }
        return maxLen;
    }
    public int longestSubStringWithAtMostKCharactersOptimalApproach(String s, int k){
        int maxLen = 0;
        int left = 0, right = 0;
        Map<Character,Integer> map = new HashMap<>();
        while(right < s.length()){
            map.put(s.charAt(right),map.getOrDefault(s.charAt(right),0)+1);
            if(map.size() > k){
                map.replace(s.charAt(left),map.get(s.charAt(left))-1);
                if(map.get(s.charAt(left)) == 0) map.remove(s.charAt(left));
                left++;
            }
            maxLen = Math.max(maxLen,right-left+1);
            right++;
        }
        return maxLen;
    }
}
