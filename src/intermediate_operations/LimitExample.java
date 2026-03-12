package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class LimitExample {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        numbers.stream()
                .limit(3)
                .forEach(System.out::println);
    }

}