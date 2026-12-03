package hasing;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

public class FrequentlyCount {
    public int frequentlyCount(int [] array){
        Map<Integer, Integer> map = new HashMap<>();
        for (int value : array){
            map.put(value, map.getOrDefault(value, 0) + 1);
        }

        // now we are finding the maximum value and thier keys


        Map.Entry<Integer, Integer> result =
                Collections.max(
                        map.entrySet(),
                        Map.Entry.comparingByKey()
                );

        return result.getKey();
    }
}
