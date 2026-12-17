package prefixsum;

public class SumOfN {
    // problem find the sum of i to k

    public static void findSum(int [] array, int first, int second, int third, int fourth, int fifth){
        /*
        first to second         to third         to fourth     to fifth

        // Brute Force : n + n + n + n = O(4n) == TC: O(n)
         */
        // using prefix
        int [] prefix = new int[array.length + 1];

        for (int i = 0; i < array.length; i++) {
            prefix[i + 1] = prefix[i] + array[i];
        }
        // lets print the value of prifix (Only for debugging)
        System.out.println("PreFix Values ");
        for (int i = 0; i < prefix.length; i++) {
            System.out.print(STR."\{prefix[i]},");
        }
        System.out.println();

        /*
         [3, 1, 4, 2, 5]
          !      !
         [0, 3, 4, 8, 10, 15]
         */

        // first to second
        int resultFirst = prefix[second + 1] - prefix[first];
        int resultSecond = prefix[third + 1] - prefix[second];
        int resultThird = prefix[fourth + 1] - prefix[third];
        int resultFourth = prefix[fifth + 1] - prefix[fourth];

        System.out.println(
                STR."Result to \{first}and\{second} : \{resultFirst}Result to \{second}and\{third} : \{resultSecond}Result to \{third}and\{fourth} : \{resultThird}Result to \{fourth}and\{fifth} : \{resultFourth}"

        );
    }

    public static void main(String[] args) {
       int [] array = {1,2,4,5,6,8,9,4,11,8,7};
       SumOfN.findSum(array,0,3, 5,8,9);
    }
}
