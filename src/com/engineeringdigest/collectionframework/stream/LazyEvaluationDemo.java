

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class LazyEvaluationDemo {

    public static void main(String[] args) {
        List<String> names = Arrays.asList("Alice", "Bingo", "Charlie", "David","Jerry");

        Stream<String> stream = names.stream()
                .filter(name -> {
                    System.out.println("Filtering: " + name);
                    return name.length() > 4 ;
                });

       

        List<String> result = stream.collect(Collectors.toList());
         
        System.out.println("Result");
        System.out.println(result);

    }
}
