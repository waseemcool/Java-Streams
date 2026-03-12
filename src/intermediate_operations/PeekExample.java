package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class PeekExample {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

//        numbers.stream()
//                .peek(System.out::println)
//                .map(num -> num * num)
//                .collect(Collectors.toList());

        numbers.stream()
                .map(num -> num * num)
                .peek(System.out::println)
                .toList();
    }

}