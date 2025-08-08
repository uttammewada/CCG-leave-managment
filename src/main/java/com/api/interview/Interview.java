package com.api.interview;

import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

class EmptyString extends Exception{
    public EmptyString (String mesage){
        super(mesage);
    }
}
public class Interview {

    public static void main(String a[]){
        String s = "hello";
        Map<Character,Integer> linkedHashMap = new LinkedHashMap<>();

        Map<Character, Long> map = s.chars().mapToObj(c->(char)c).
                collect(Collectors.groupingBy(Function.identity()
                        ,Collectors.counting()));
        System.out.println(map);
//        for(Map.Entry<Character,Long> entry : map.entrySet()){
//            System.out.println(entry.getKey() + "->" + entry.getValue());
//        }
        for(char c :s.toCharArray()){
            linkedHashMap.put(c,linkedHashMap.getOrDefault(c,0)+1);
        }
        for(Map.Entry<Character,Integer> entry : linkedHashMap.entrySet()){
            if(entry.getValue() == 1){
                System.out.println("First non-repeating character is: " + entry.getKey());
                break;
            }
        }

        Map<Character,Long> mapi = s.chars().mapToObj(c->(char)c).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));


    }



}
