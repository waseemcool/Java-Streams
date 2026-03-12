package terminal_operations;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class CollectExample {

    public static void main(String[] args){
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5, 6, 7);

        List<Integer> evenSquaredList = list.stream()
                .filter(k -> k % 2 == 0)
                .map(k -> k * k)
                .collect(Collectors.toList());

        System.out.println(evenSquaredList);
    }

}