package terminal_operations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class MinAndMaxExample {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

//        Optional<Integer> min = numbers.stream()
//                .min(Comparator.naturalOrder());

        Optional<Integer> max = numbers.stream()
                .max(Comparator.naturalOrder());

        System.out.println(max.get());
    }

}