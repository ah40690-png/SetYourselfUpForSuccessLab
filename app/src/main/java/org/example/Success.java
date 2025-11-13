package org.example;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.Set;

public class Success {


    public static <T> ArrayList<T> removeDuplicates(ArrayList<T> list) {
        Set<T> set = new HashSet<>(list); 
        return new ArrayList<>(set); 
    }

    public static void main(String[] args) {
        ArrayList<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(1);
        numbers.add(3);
        numbers.add(3);
        numbers.add(5);
        numbers.add(5);

        System.out.println("Original list: " + numbers);
        System.out.println("Without duplicates: " + removeDuplicates(numbers));

        ArrayList<String> words = new ArrayList<>();
        words.add("A");
        words.add("A");
        words.add("B");

        System.out.println("Original list: " + words);
        System.out.println("Without duplicates: " + removeDuplicates(words));
    }
}