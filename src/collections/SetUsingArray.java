package collections;

public class SetUsingArray {
    int [] array = new int [10];

    // add elements
    public void addElements(int elements){
        array[elements] = elements;
        System.out.println("Done !!!");
    }

    // accessing
    public int access(int elements){
        if(array[elements] != 0){
            return array[elements];
        }
        return 0;
    }
}
