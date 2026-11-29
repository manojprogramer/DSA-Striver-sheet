package com.manoj.slidingwindowandtwopointers.slidingwindow;

public class MinimumWindowSubstring {
    public String minimumWindowSubStringBruteForceApproach(String s, String t){
        int minLen = Integer.MAX_VALUE;
        int firstIndex = -1;
        for(int i = 0; i < s.length(); i++){
            int[] hash = new int[256];
            for(int j = 0; j < t.length(); j++) hash[t.charAt(j)]++;
            int count = 0;
            for(int j = 0; j < s.length(); j++){
                if(hash[s.charAt(j)] > 0) {
                    hash[s.charAt(j)]--;
                    count++;
                }
                if(count == t.length()) {
                    if(minLen > j-i+1){
                        minLen = j-i+1;
                        firstIndex = i;
                    }
                    break;
                }
            }

        }
        if(firstIndex == -1) return "";
        else return s.substring(firstIndex,firstIndex+minLen);
    }
    public String minimumWindowSubStringOptimalApproach(String s, String t){
        int left = 0, right = 0, minLen = Integer.MAX_VALUE;
        int count = 0, firstIndex = -1;
        int[] hash = new int[256];
        for(int i = 0; i < t.length(); i++)
            hash[t.charAt(i)]++;
        while(right < s.length()){
            if(hash[s.charAt(right)] > 0) count++;
            hash[s.charAt(right)]--;
            while(count == t.length()){
               if(minLen > right-left+1){
                   minLen = right-left+1;
                   firstIndex = left;
               }
               hash[s.charAt(left)]++;
               if(hash[s.charAt(left)] > 0) count--;
               left++;
            }
            right++;
        }
        return (firstIndex == -1) ? "" : s.substring(firstIndex,firstIndex+minLen);
    }
}
