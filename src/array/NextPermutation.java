package array;

public class NextPermutation {
    public int[] nextPermutation(int[] array) {

        int n = array.length;

        // Step 1: Find breakpoint
        int i = n - 2;

        while (i >= 0 && array[i] >= array[i + 1]) {
            i--;
        }

        // Step 2: Find the smallest greater element
        // from the right side
        if (i >= 0) {

            int j = n - 1;

            while (array[j] <= array[i]) {
                j--;
            }

            // Swap
            swap(array, i, j);
        }

        // Step 3: Reverse the remaining suffix
        reverse(array, i + 1, n - 1);

        return array;
    }

    // Swap function
    private void swap(int[] array, int i, int j) {

        int temp = array[i];
        array[i] = array[j];
        array[j] = temp;
    }

    // Reverse function
    private void reverse(int[] array, int left, int right) {

        while (left < right) {

            swap(array, left, right);

            left++;
            right--;
        }
    }

}
