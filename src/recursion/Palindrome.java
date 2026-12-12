package recursion;

public class Palindrome {
    public boolean checkPalindrome(String str, int left, int right){
        if (left >= right) {
            return true;
        }
        if(str.charAt(left) != str.charAt(right)){
            return false;
        }
        return checkPalindrome(str, left + 1, right-1);
    }


    // brute force
    // reverse string and compare to other one if both same return true otherwise return false

    public boolean bruteForce(String name){
       String reversed =  new StringBuilder(name).reverse().toString();
       if(name.equals(reversed)){
           return true;
       }
       return false;
    }

    public boolean Optimal(String name){
        char first = name.charAt(0);
        int lastIndex = name.length() - 1;
        char last = name.charAt(lastIndex);

       while(first < lastIndex){
           if(name.charAt(first) != name.charAt(lastIndex)){
               return false;
           }
               first ++;
               lastIndex --;
       }
        return true;
    }


    public static void main(String[] args) {
        String name = "YUGANK";
        Palindrome palindrome = new Palindrome();
        System.out.println(palindrome.checkPalindrome(name,0,name.length() -1 ));
        System.out.println("Using loop");
        System.out.println(palindrome.Optimal(name));
    }
}
