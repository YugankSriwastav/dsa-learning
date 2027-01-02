package array;

import java.util.Arrays;

public class ConsecutiveSequence {
    public static int bruteForce (int [] array){
        Arrays.sort(array);
        int longest = 1, count = 1;
        for (int i = 1; i < array.length; i++) {
            if(array[i] == array[i - 1] + 1) count ++;
            // lekin agar aisa ho ki next value eske badi nahi ho to
            else if (array[i] != array[i - 1] + 1) count = 1;

            longest = Math.max(longest, count);
        }
        return longest;
    }

    public static void main(String[] args) {
        int [] array = {102,100,1,101,3,2,1,103,104,1};
        System.out.print(ConsecutiveSequence.bruteForce(array));
    }
}
