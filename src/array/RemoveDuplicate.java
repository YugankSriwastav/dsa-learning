package array;

public class RemoveDuplicate {
    public int removeDuplicate(int [] array){
        int temp = 1;

        for (int i = 1; i < array.length; i++) {
            if(array[i] != array[i-1]){
                temp ++;
            }
            else{
                System.out.println("Duplicate Found!!!");
            }
        }
        return temp;
    }
}
