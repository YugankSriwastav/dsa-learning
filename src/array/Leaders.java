package array;

import java.util.Arrays;

public class Leaders {
    public int [] bruteForce(int [] array){
        boolean leaders = true;
        int index = 0;
        int [] tempArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if(array[i] < array[j]){
                  leaders = false;
                  break;
                }
            }

            if(leaders){
                tempArray[index] = array[i];
                index ++;
            }
            leaders = true;
        }
        int [] leaderArray = new int [array.length];
        int tempIndex = 0;
        for (int i = 0; i < tempArray.length; i++) {
            if(tempArray[i] > 0){
                leaderArray[index] = tempArray[i];
                index ++;
            }
        }


        return leaderArray;
    }
    public int [] optimal(int [] array){
        int [] tempArray = new int [array.length];
        int index = 0, maxValue = Integer.MIN_VALUE;
        for (int i = array.length - 1; i >= 0; i--) {
            if(array[i] > maxValue){
                tempArray[index] = array[i];
                maxValue = array[i];
                index ++;
            }
        }
        // now solving the last 0 values
        int [] leadersArray = new int [index];
        // tempArray ke index ki value array leaders ke first value hogi uske baad index -- hoga aur leaders ka index +++
        for(int i = 0; i < leadersArray.length; i ++){
            leadersArray[i] = tempArray[index - 1 - i];
        }
       return leadersArray;
    }

    public static void main(String[] args) {
        int [] array = {10,22,12,3,0,6};
        Leaders leaders = new Leaders();
//        int [] leaderArray = leaders.bruteForce(array);

        int [] leaderArray = leaders.optimal(array);
        for(int value : leaderArray){
            System.out.print(STR."\{value},");
        }
    }
}
