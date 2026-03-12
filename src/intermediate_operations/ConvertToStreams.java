package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class ConvertToStreams {

    public static void main(String[] args){
        // Primitive Array
        int[] primitiveArray = {1, 2, 3, 4, 5, 6, 7};

        // Object Array
        Integer[] objectArray = {1, 2, 3, 4, 5, 6, 7};

//        IntStream intStream = Arrays.stream(primitiveArray);
//        intStream.forEach(num -> System.out.println(num));

//        Stream<Integer> integerStream = Stream.of(objectArray);
//        integerStream.forEach(num -> System.out.println(num));

        List<Integer> integerList = Arrays.asList(1, 2, 3);
        integerList.stream()
                .forEach(num -> System.out.println(num));
    }

}