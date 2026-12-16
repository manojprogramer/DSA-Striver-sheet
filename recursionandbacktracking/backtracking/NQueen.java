package com.manoj.recursionandbacktracking.backtracking;

import java.util.ArrayList;
import java.util.List;

public class NQueen {
    public List<List<String>> nQueen(int n){
        boolean[][] board = new boolean[n][n];
        List<List<String>> ans = new ArrayList<>();
        solveNQueen(0,board,ans);
        return ans;

    }
    public void solveNQueen(int row, boolean[][] match, List<List<String>> ans) {
        if(row == match.length){
            List<String>list = new ArrayList<>();
            for(int i = 0; i < match.length; i++) {
                StringBuilder temp = new StringBuilder();
                for(int j = 0; j < match[0].length; j++) {
                    if(match[i][j]){
                        temp.append("Q");
                    }
                    else temp.append(".");
                }
                list.add(temp.toString());
                ans.add(new ArrayList<>(list));
            }
            return;
        }
        for(int i = 0; i < match.length; i++){
            if(isSafe(row,i,match)){
                match[row][i] = true;
                solveNQueen(row+1,match,ans);
                match[row][i] = false;
            }
        }
    }
    private boolean isSafe(int row, int col, boolean[][] match) {
//      Upper  Column Check
        for(int i = row-1; i >= 0; i--)
            if(match[i][col])
                return false;

//      Upper Left Diagonal Check
        for(int i = row-1,j = col-1; i >= 0 && j >= 0; i--,j--) {
            if(match[i][j]) return false;
        }

//        Upper Right Diagonal Check
        for(int i = row-1,j = col+1; i >= 0 && j < match[0].length; i--,j++) {
            if (match[i][j]) return false;
        }
        return true;
    }
}
