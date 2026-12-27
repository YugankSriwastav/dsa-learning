import java.util.*;

public class ThreeSum {
    // Brute Force
    public static List<List<Integer>> bruteForce(int [] array){
        Set<List<Integer>> result = new HashSet<>();
        // first loop
        for (int i = 0; i < array.length - 2; i++) {
            for (int j = i + 1; j < array.length - 1; j++) {
                for (int k = j + 1; k < array.length; k++) {
                    if(array[i] + array[j] + array[k] == 0){
                        List<Integer> triplet = Arrays.asList(array[i],array[j], array[k]);
                        Collections.sort(triplet);
                         result.add(triplet);
                    }
                }
            }
        }

        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        int [] array = {-1,0,1,2,-1,-4};
        ThreeSum.bruteForce(array);
    }
}
