package array;

public class Leaders {
    public int [] bruteForce(int [] array){
        boolean leaders = true;
        int index = 0;
        int [] leaderArray = new int[array.length];
        for (int i = 0; i < array.length; i++) {
            for (int j = i + 1; j < array.length; j++) {
                if(array[i] < array[j]){
                  leaders = false;
                  break;
                }
            }

            if(leaders){
                leaderArray[index] = array[i];
                index ++;
            }
            leaders = true;
        }
        return leaderArray;
    }

    public static void main(String[] args) {
        int [] array = {10,22,12,3,0,6};
        Leaders leaders = new Leaders();
        int [] leaderArray = leaders.bruteForce(array);
        for(int value : leaderArray){
            if(value == 0){
                break;
            }
            System.out.print(STR."\{value},");

        }
    }
}
