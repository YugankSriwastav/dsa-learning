package collections;

public class DynamicArray {
    private int [] values = new int[5];

    public int[] getValues() {
        return values;
    }
    public void setValues(int values){
        this.values = new int[]{values};
    }

    public void addElements(int elements){
        for (int i = 0; i < values.length - 1; i++) {
            if (values == null){
                values[i] = elements;
            }else {
                // create a new array and copy old array elements in the new array and then add elements
            }
        }
    }
}
