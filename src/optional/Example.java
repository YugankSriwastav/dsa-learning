package optional;

public class Example {
    private int number;
    private String name;

    public int getNumber() {
        return number;
    }

    public void setNumber(int number) {
        this.number = number;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public static void main(String[] args) {
        Example example = new Example();
         int length =  example.getName().length();
        System.out.println(length);
        /*
        This code will give Exception because name is not containing anything
         */
    }
}
