package hasing;

import java.util.HashMap;
import java.util.HashSet;

public class CheckAnagram {
    public boolean checkAnagram(String first, String second){
        // first step to check the length of string
        if(first.length() != second.length()){
            return false;
        }
        HashMap<Character, Integer> hashMap = new HashMap<>();
       // store the characters in hashmap
        for(char ch : first.toCharArray()){
            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
        }
        // second string

        for (char ch : second.toCharArray()){
            if(!hashMap.containsKey(ch)){
                return false;
            }
            hashMap.put(ch, hashMap.get(ch) - 1);
            if(ch == 0){
                hashMap.remove(ch);
            }
        }
        return hashMap.isEmpty();
    }
}
