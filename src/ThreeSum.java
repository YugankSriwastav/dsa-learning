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

    public static List<List<Integer>> betterApproach(int[] array) {
        Arrays.sort(array);
        Set<List<Integer>> result = new HashSet<>();

        for (int i = 0; i < array.length - 2; i++) {
            int first = i + 1;
            int last = array.length - 1;

            while (first < last) {
                int sum = array[i] + array[first] + array[last];

                if (sum == 0) {
                    result.add(Arrays.asList(array[i], array[first], array[last]));
                    first++;
                    last--;
                } else if (sum < 0) {
                    first++;
                } else {
                    last--;
                }
            }
        }
        return new ArrayList<>(result);
    }

    public static void main(String[] args) {
        int [] array = {-1,0,1,2,-1,-4};
        ThreeSum.bruteForce(array);
        ThreeSum.betterApproach(array);

    }
}
