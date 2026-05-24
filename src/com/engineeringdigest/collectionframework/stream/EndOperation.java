

import java.util.Arrays;
import java.util.List;

public class EndOperation {

    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(2, 2, 4, 6, 8);
        // System.out.println(list.stream().mapToInt(Integer::intValue).sum());
        // // 1. collect
        // System.out.println(list.stream().skip(1).collect(Collectors.toList()));
        // System.out.println(list.stream().skip(1).limit(2).toList());
        // 2. forEach
        // list.stream().forEach(x -> System.out.println(x));
        // System.out.println(list.stream().reduce(0,(x,y)->x+y));
        // list.stream().reduce((x,y)->x+y).ifPresentOrElse(System.out::println,()-> { throw new RuntimeException("Empty Stream");} );
        // 3. reduce : Combines elements to produce a single result
        // Optional<Integer> optionalInteger = list.stream().reduce(Integer::sum);
        // System.out.println(optionalInteger.get());
        // System.out.println(Arrays.toString( list.stream().toArray(Integer[]::new)));
        // System.out.println(Arrays.toString(list.stream().mapToInt(Integer::intValue).toArray()));
        // // 4. count
        // System.out.println(list.stream().filter(x->x==2).count());
        // // 5. anyMatch, allMatch, noneMatch
        // boolean b = list.stream().anyMatch(x -> x % 2 == 0);
        // System.out.println(b);
        // boolean b1 = list.stream().allMatch(x -> x > 0);
        // System.out.println(b1);
        // boolean b2 = list.stream().noneMatch(x -> x < 0);
        // System.out.println(b2);

        // 6. findFirst, findAny
        // System.out.println(list.stream().findFirst().get());
        // System.out.println(list.stream().findAny().get());
        // 7. toArray()
        // Object[] array = Stream.of(1, 2, 3).toArray();
        // 8. min / max
        //  System.out.println("max: " + Stream.of(2, 44, 69,1).max(Comparator.comparing(x->x)).get());
        // System.out.println("max: " + Stream.of(2, 44, 69,1).max(Integer::compareTo).orElse(0));
        //  System.out.println("max: " + Stream.of(2, 44, 69,1).mapToInt(i->i).max().getAsInt());
        // System.out.println("min: " + Stream.of(2, 44, 69,1100).min(Comparator.naturalOrder()).get());
        // // 9. forEachOrdered
        // List<Integer> numbers6 = Arrays.asList(65,66,67,68,69);

        // String result = numbers6.stream()
        //         .map(x -> String.valueOf(x))
        //         .collect(Collectors.joining(","));
        //  System.out.println(result);
        // String[] array = numbers6.stream().map(String::valueOf).toArray(String[]::new);
        // System.out.println(Arrays.toString(array));

        //  System.out.println("Using forEach with parallel stream:");
        //  numbers6.parallelStream().forEach(System.out::println);
        // System.out.println("Using forEachOrdered with parallel stream:");
        //  numbers6.parallelStream().forEachOrdered(System.out::println);
        // // Example: Filtering and Collecting Names
        // List<String> names = Arrays.asList("Anna", "Bob", "Charlie", "David");
        // System.out.println(names.stream().filter(x -> x.length() > 3).toList());
        // // Example: Squaring and Sorting Numbers
        // List<Integer> numbers = Arrays.asList(5, 2, 9, 1, 6);
        // System.out.println(numbers.stream().map(x -> x * x).sorted().toList());
        // // Example: Summing Values
        // List<Integer> integers = Arrays.asList(1, 2, 3, 4, 5);
        // System.out.println(integers.stream().reduce(Integer::sum).get());
        // // Example:  Counting Occurrences of a Character
        //  String sentence = "Hello world";
        //  System.out.println(sentence.chars().filter(x -> x == 'l').count());
        // long count = sentence.length() - sentence.replaceAll("l", "").length();
       // System.out.println(count);
        // // Example
        // // Streams cannot be reused after a terminal operation has been called`  
        // Stream<String> stream = names.stream();
        // stream.forEach(System.out::println);
        // List<String> list1 = stream.map(String::toUpperCase).toList(); // exception

        // stateful & stateless
    }
}
