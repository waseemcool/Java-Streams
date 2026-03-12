package intermediate_operations;

import java.util.Arrays;
import java.util.List;

public class MapExample {

    public static void main(String[] args){
        List<String> names = Arrays.asList("Kurundugolla", "Nizar", "Khabib Nurmagamedov");

        names.stream()
                .map(name -> name.toUpperCase())
                .forEach(num -> System.out.println(num));
    }

}