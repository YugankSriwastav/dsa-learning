package stream;

import java.util.ArrayList;
import java.util.List;

public class IntermediateQuestions {
    /*
    nums mein se sirf even numbers nikaalo.
    nums ke har number ka square nikaalo.
    words ko uppercase mein convert karo.
    nums ka sum nikaalo (reduce aur mapToInt dono se).
    nums ka maximum aur minimum nikaalo.
    nums ko ascending aur descending order mein sort karo.
    nums se duplicates hatao (distinct).
    Salary 40000 se zyada wale employees ke naam print karo (aapka original question).

     */

    // Problem no 1 of find the even number from list
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(5);
        numbers.add(5);
        numbers.add(12);
        numbers.add(8);
        numbers.add(20);
        numbers.add(3);
        numbers.add(15);
        numbers.add(7);
        numbers.add(30);
        numbers.add(1);
        numbers.add(25);

        List<String> names = new ArrayList<>(List.of("Yugank", "Nayna", "Kavya", "Riddhi", "Aman", "Rohit"));

        List<Integer> result1  = numbers.stream().filter(number -> number % 2 == 0).toList();
        List<Integer> result = numbers.stream().map(n -> n * 2).toList();
        List<String> upperName = names.stream().map(String::toUpperCase).toList();
        List<Integer> sum = numbers.stream().map(n -> n += 2).toList();

        for (int i = 0; i < upperName.size(); i++) {
            System.out.println(upperName.get(i));
        }
        System.out.println("Sum Result");
        for (int i = 0; i < sum.size(); i++) {
            System.out.println(sum.get(i));
        }

        // find the sum

       /// find the sum of even number
        int evenSum = numbers.stream().
                     filter(even -> even % 2 == 0)
                    .reduce(0, (a, b) -> a + b);
        System.out.println(STR."Sum of even numbers : \{evenSum}");

    }

    // dupliacte

}
