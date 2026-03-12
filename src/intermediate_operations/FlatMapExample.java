package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class FlatMapExample {

    public static void main(String[] args){
        List<List<String>> listOfLists = Arrays.asList(
                Arrays.asList("a", "b"),
                Arrays.asList("c", "d"),
                Arrays.asList("e", "f")
        );

        listOfLists.stream()
                .flatMap(strings -> strings.stream())
                .map(String::toUpperCase)
                .forEach(System.out::println);
    }

}