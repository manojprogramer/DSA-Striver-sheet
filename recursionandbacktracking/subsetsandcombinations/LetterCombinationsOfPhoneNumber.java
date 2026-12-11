package com.manoj.recursionandbacktracking.subsetsandcombinations;

import java.util.ArrayList;
import java.util.List;

public class LetterCombinationsOfPhoneNumber {
    String[] keypad = {"","","abc","def","ghi","jkl","mno","pqrs","tuv","wxyz"};
    public List<String> letterCombinationsOfPhoneNumberApproach1(String digits){
        List<String> ans = new ArrayList<>();
        generateApproach1(digits,"",ans);
        return ans;
    }
    public void generateApproach1(String digits, String temp,List<String> ans){
        if(digits.isEmpty()){
            ans.add(temp);
            return;
        }
        String key = keypad[digits.charAt(0)-'0'];
        for (int i=  0; i < key.length(); i++){
            generateApproach1(digits.substring(1),temp+key.charAt(i),ans);
        }
    }


    public List<String> letterCombinationsOfPhoneNumberApproach2(String digits){
        List<String> ans = new ArrayList<>();
        generateApproach2(0,digits,new StringBuilder(),ans);
        return ans;
    }
    public void generateApproach2(int index,String digits, StringBuilder temp,List<String> ans){
        if(index == digits.length()){
            ans.add(temp.toString());
            return;
        }
        String key = keypad[digits.charAt(index)-'0'];
        for (int i=  0; i < key.length(); i++){
            temp.append(key.charAt(i));
            generateApproach2(index+1,digits,temp,ans);
            temp.deleteCharAt(temp.length()-1);
        }
    }

}
