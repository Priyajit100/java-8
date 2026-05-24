
import java.util.Arrays;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {

    public static void main(String[] args) {
        // feature introduced in Java 8
        // process collections of data in a functional and declarative manner
        // Simplify Data Processing
        // Embrace Functional Programming
        // Improve Readability and Maintainability
        // Enable Easy Parallelism

        //// What is stream ?
        // a sequence of elements supporting functional and declarative programing

        //// How to Use Streams ?
        // Source, intermediate operations & terminal operation

        List<Integer> numbers = Arrays.asList(1, 2, 3, 4, 5);
        //System.out.println(numbers.stream().filter(x -> x % 2 == 0).count());

        //// Creating Streams
        // 1. From collections
        List<Integer> list = Arrays.asList(1, 2, 3, 4, 5);
        Stream<Integer> stream = list.stream();
        // 2. From Arrays
        String[] array = {"a", "b", "c", "e"};
        Stream<String> stream1 = Arrays.stream(array);
        // 3. Using Stream.of()
        Stream<String> stream2 = Stream.of("a", "b");
        // 4. Infinite streams
        // Stream.generate(() -> 1).limit(5).forEach(System.out::println);

        // Stream.iterate(1, x -> x + 1).limit(5).forEach(System.out::println);
        List<Integer> list2 = Stream.of(1, 5, 6, 7, 8).toList();
        // list2.forEach(System.out::println);
        //   array.length;
        String x = "Hello";

        // Correct way to create a frequency map
        Map<Character, Integer> frequencyMap = x.chars() // IntStream of character codes
                .mapToObj(c -> (char) c) // Convert to a Stream<Character>
                .collect(Collectors.toMap(
                        t -> t,
                        character -> 1,
                        Integer::sum,
                        LinkedHashMap::new
                ));
        System.out.println(frequencyMap);
        Map<Character, Integer> collect = x.chars()
                .mapToObj(y -> (char) y)
                .collect(Collectors.groupingBy(
                        Function.identity(),
                        LinkedHashMap::new,
                        Collectors.summingInt(c -> 1)
                ));
        System.out.println(collect);

      int[] a = {5, 6, 8, 6, 9};
 Map<Integer, Integer> collect1=Arrays.stream(a).boxed().collect(Collectors.toMap( y->y,
                c -> 1,
                Integer::sum,
                LinkedHashMap::new));
    System.out.println(collect1);
  Map<Integer, Integer> result =  Arrays.stream(a).boxed().collect(Collectors.groupingBy(z->z,
        LinkedHashMap::new,
        Collectors.summingInt(c -> 1)
    ));
        }
    

}
