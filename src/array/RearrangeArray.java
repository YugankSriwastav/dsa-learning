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

    public static int [] optimal(int[] array){
        int [] newArray = new int[array.length];
        int positive = 0, negative = 1;
        for (int i = 0; i < array.length; i++) {
            if(array[i] < 0){
                newArray[negative] = array[i];
                if(negative + 2 < array.length){
                  negative = negative + 2;
                }
            }
            else{
                newArray[positive] = array[i];
                if(positive + 2 < array.length){
                    positive = positive + 2;
                }
            }
        }
        return newArray;
    }

    // Problem : Rearrange Array : Note : there +ve, -ve can be equal or can't
    /*
    sare negative ko last mein le jao, aur uske baad swap kar kar ke sahi position pe lao
     */

    public int [] solution(int[] nums){
        int n = nums.length;
        int k = 0;  // negatives ki count

// Step 1: saare negatives aage
        for (int i = 0; i < n; i++) {
            if (nums[i] < 0) {
                int t = nums[i];
                nums[i] = nums[k];
                nums[k++] = t;
            }
        }

// Step 2: odd index pe positive lao
        for (int i = 1, j = k; i < j && j < n; i += 2, j++) {
            int t = nums[i];
            nums[i] = nums[j];
            nums[j] = t;
        }
        return nums;
    }

        // TC: O(2n)=> O(n), SC:O(n)
    public static void main(String[] args) {
        int [] array = {1,-2,-2,-3,2,2};
//       int [] arrangedArray =  RearrangeArray.bruteForce(array);
//       for (int value : arrangedArray) System.out.print(value + ",");
        int [] arrangedArray =  RearrangeArray.optimal(array);
        for (int value : arrangedArray) System.out.print(value + ",");
    }
}
