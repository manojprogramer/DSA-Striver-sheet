package com.manoj.interview.prep;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Streams {

    public static void main(String[] args) {
        List<Integer> list = new ArrayList<>();
        List<Integer> even = list.stream().filter(n -> n%2 == 0).toList();
        List<Integer> odd = list.stream().filter(n -> n%2 != 0).toList();
        List<Integer> greaterThan15 = list.stream().filter(n -> n>15).toList();
        Optional<Integer> min = list.stream().min(Integer::compareTo);
        Optional<Integer> max = list.stream().max(Integer::compareTo);
        System.out.println(max);
    }
}
