package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class SkipExample {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        numbers.stream()
                .skip(2)
                .forEach(System.out::println);
    }

}