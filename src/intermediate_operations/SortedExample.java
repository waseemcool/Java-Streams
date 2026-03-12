package intermediate_operations;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SortedExample {

    public static void main(String[] args){
        List<Integer> numbers = Arrays.asList(7, 6, 5, 4, 3, 2, 1);

//        numbers.stream()
//                .sorted()
//                .forEach(System.out::println);

//        numbers.stream()
//                .sorted(Comparator.reverseOrder())
//                .forEach(System.out::println);

        List<String> fruits = Arrays.asList("Pomegranate", "Apple", "Grapes", "Kiwi");

//        fruits.stream()
//                .sorted(Comparator.comparingInt(String::length))
//                .forEach(System.out::println);

        fruits.stream()
                .sorted(Comparator.comparingInt(String::length).reversed())
                .forEach(System.out::println);
    }

}