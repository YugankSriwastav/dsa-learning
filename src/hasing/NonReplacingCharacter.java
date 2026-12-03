package hasing;
import java.util.LinkedHashMap;
import java.util.Map;

public class NonReplacingCharacter {
    public int checkNonReplacing(String first){
        // first step to check the length of string
        Map<Character, Integer> hashMap = new LinkedHashMap<>();
        // store the characters in hashmap
        for(char ch : first.toCharArray()){
            hashMap.put(ch, hashMap.getOrDefault(ch, 0) + 1);
        }
        // now we need to the first character when has value 1

         for (Map.Entry<Character, Integer> entries : hashMap.entrySet()){
             if(entries.getValue() == 1){
                 return first.indexOf(entries.getKey());
             }
         }

     return - 1;
    }
}
