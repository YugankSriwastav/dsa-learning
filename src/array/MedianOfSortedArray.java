package array;

public class MedianOfSortedArray {
    // array 1st = 1,2,3,3
    // array second = 2,3,3,4
    /*
    after adding two arrays = [1,2,2,3,3,3,3,4] = 8
     */

    public double median(int [] firstArray, int [] secondArray){
        // merging them using two approaches
        // checking base case
        int [] thirdArray = new int[firstArray.length + secondArray.length];
//        if(firstArray.length == 0 || secondArray.length == 0){
//
//        }

        int first = 0, second = 0, third = 0;
        while(first < firstArray.length && second < secondArray.length){
            // first is greater
            if(firstArray[first] > secondArray[second]){
                thirdArray[third] = secondArray[second];
                second ++;
                third ++;
            } else if (firstArray[first] < secondArray[second]) {
                thirdArray[first] = firstArray[first];
                first ++;
                third ++;
            }
            else if(firstArray[first] == secondArray[second]){
                thirdArray[third] = firstArray[first];
                first ++;
                third ++;
            }
        }
        // if any side of array is reached

        while(first != firstArray.length){
            thirdArray[third] = firstArray[first];
            first ++;
            third ++;
        }
        while (second != secondArray.length){
            thirdArray[third] = secondArray[second];
            second ++;
            third ++;
        }


        // now we need to find the middle index of

        int middleIndex = thirdArray.length / 2;
        double resultValue;
        if(middleIndex % 2 == 0){
         return resultValue =   (double) (thirdArray[middleIndex] + thirdArray[middleIndex - 1]) / 2;

        }
       return thirdArray[middleIndex];

    }

//    public int optimal(int [] firstArray, int [] secondArray){
//
//    }

    public static void main(String[] args) {
        int [] firstArray = {1,2};
        int [] secondArray = {3,4};

        MedianOfSortedArray median = new MedianOfSortedArray();
        System.out.println(STR."Median Value : \{median.median(firstArray, secondArray)}");
    }

}
