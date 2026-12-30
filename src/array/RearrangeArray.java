package array;

import java.util.List;

public class RearrangeArray {
    // Problem : A array containg positve and negative number both equally, rearrange them in the form of positive, negative
    public static int [] bruteForce(int [] array){
        int [] positiveArray = new int[array.length/2];
        int [] negativeArray = new int[array.length/2];
        int positiveArrayIndex = 0, negativeArrayIndex = 0;

        for (int j : array) {
            if (j < 0) negativeArray[negativeArrayIndex++] = j;
            else positiveArray[positiveArrayIndex++] = j;
        }
        positiveArrayIndex = 0;
        negativeArrayIndex = 0;
        for (int i = 0; i < array.length; i++) {
            if(i % 2 == 0) array[i] = positiveArray[positiveArrayIndex++];
            else array[i] = negativeArray[negativeArrayIndex++];
        }
        return array;
    }
        // TC: O(2n)=> O(n), SC:O(n)
    public static void main(String[] args) {
        int [] array = {-1,2,2,3,-2,-3};
       int [] arrangedArray =  RearrangeArray.bruteForce(array);
       for (int value : arrangedArray) System.out.print(value + ",");
    }
}
