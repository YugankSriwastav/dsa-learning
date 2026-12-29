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

    // Better (Two Pointer but without merging

    public double twoPointer(int[] num1, int [] num2){
       int firstPointer = 0, secondPointer = 0; // these two pointer will point the both arrays
       int totalLength = num1.length + num2.length;
        int prev = 0, curr = 0;

        // ek loop run karna hai dono ke jodne ke baad half length tak yani = > num1.length + num,length /2

        for (int count = 0; count <= totalLength / 2; count++) {
           //  need to create two variable, which will containing the
            prev = curr;
            // check karo ki kisi array ka length khatam to nahi ho gaya ya 0 length ka array to return nahi kar diye
            if(num1.length == firstPointer) curr = num2[secondPointer ++];
            else if (num2.length == secondPointer) curr = num1[firstPointer ++];
            else if (num1[firstPointer] < num2[secondPointer]) curr = num1[firstPointer ++];
            else curr = num2[secondPointer ++];
        }
        // Agar array ka size even hai ?? to mid + mid - 1 / 2
        if(totalLength % 2 == 0) return curr + prev / 2.0;

        return curr;

    }

    public double findMedianSortedArrays(int[] nums1, int[] nums2) {
        int total = nums1.length + nums2.length;

        if (total % 2 == 1) {
            return findKth(nums1, 0, nums2, 0, total / 2 + 1);
        }

        int left = findKth(nums1, 0, nums2, 0, total / 2);
        int right = findKth(nums1, 0, nums2, 0, total / 2 + 1);
        return ((double) left + right) / 2;
    }

    private int findKth(int[] nums1, int start1, int[] nums2, int start2, int k) {
        if (start1 == nums1.length) {
            return nums2[start2 + k - 1];
        }
        if (start2 == nums2.length) {
            return nums1[start1 + k - 1];
        }
        if (k == 1) {
            return Math.min(nums1[start1], nums2[start2]);
        }

        int count1 = Math.min(k / 2, nums1.length - start1);
        int count2 = Math.min(k / 2, nums2.length - start2);

        if (nums1[start1 + count1 - 1] <= nums2[start2 + count2 - 1]) {
            return findKth(nums1, start1 + count1, nums2, start2, k - count1);
        }
        return findKth(nums1, start1, nums2, start2 + count2, k - count2);
    }

//    public int optimal(int [] firstArray, int [] secondArray){
//
//    }

    public static void main(String[] args) {
        int [] firstArray = {1};
        int [] secondArray = {3,4};

        MedianOfSortedArray median = new MedianOfSortedArray();
        System.out.println(STR."Median Value : \{median.median(firstArray, secondArray)}");
        System.out.println(STR."Median Value using two pointer : \{median.twoPointer(firstArray, secondArray)}");
    }

}
