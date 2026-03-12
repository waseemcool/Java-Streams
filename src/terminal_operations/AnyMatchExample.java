package terminal_operations;

import java.util.Arrays;
import java.util.List;

public class AnyMatchExample {

    public static void main(String[] args){
        //List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

//        boolean k = numbers.stream()
//                .anyMatch(num -> num % 2 == 0);

        List<Integer> numbers = Arrays.asList(1, 3, 5, 7);

        boolean k = numbers.stream()
                .anyMatch(num -> num % 2 == 0);

        System.out.println(k);
    }

}