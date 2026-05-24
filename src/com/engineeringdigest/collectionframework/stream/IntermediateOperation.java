// package com.engineeringdigest.collectionframework.stream;

// import java.util.Arrays;
// import java.util.List;
// import java.util.function.Function;
// import java.util.stream.Stream;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class IntermediateOperation {

    public static void main(String[] args) {
//         // Intermediate operations transform a stream into another stream
//         // They are lazy, meaning they don't execute until a terminal operation is invoked.

//         // 1. filter
        List<String> list = Arrays.asList("Akshit", "Raam", "Shyam", "Ghaanshyamm", "Akshit");
        Stream<String> filteredStream = list.stream().filter(x -> x.startsWith("A"));
//         // no filtering at this point
        long res1 = filteredStream.count();
//      System.out.println(res1);

//      2.map
//         // Stream<String> stringStream = list.stream().map(String::toUpperCase);
//        Function<String, Integer> function = x -> x.length();
//      List<String> result = list.stream()
//        .filter(s -> s.chars().distinct().count() == s.length())
//         distinct()
//        .collect(Collectors.toList());

//      System.out.println(result);
//      System.out.println(list.stream().map(function).collect(Collectors.toList()));
//      // System.out.println(list.stream().sorted().collect(Collectors.toList()));
//      // // 3. sorted
//      // Stream<String> sortedStream = list.stream().sorted();
//      // Stream<String> sortedStreamUsingComparator = list.stream().sorted((a, b) -> a.length() - b.length()); //      //System.out.println(list.stream().sorted(Comparator.comparing(String::length)).collect(Collectors.toList()));
//      // // 4. distinct
//      // System.out.println(list.stream().distinct().count());
//      // // 5. limit
//      // System.out.println(Stream.iterate(1, x->x+1).limit(10).count());
//      // System.out.println(Stream.iterate(1, x -> x + 1).limit(100).count());
//      // // 6. skip
//      //  System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(10).peek(System.out::println).count());
//      // // 7. peek
//      // // Performs an action on each element as it is consumed.
//      System.out.println(Stream.iterate(1, x -> x + 1).skip(10).limit(5).peek(System.out::println).count());
//      // // 8. flatMap
//      // // Handle streams of collections, lists, or arrays where each element is itself a collection
//      // // Flatten nested structures (e.g., lists within lists) so that they can be processed as a single sequence of elements
//      // // Transform and flatten elements at the same time.
//      List<List<String>> listOfLists = Arrays.asList(
//              Arrays.asList("apple", "banana"),
//              Arrays.asList("orange", "kiwi"),
//              Arrays.asList("pear", "grape")
//         );
//          System.out.println(listOfLists.get(0).get(1));
//           System.out.println(listOfLists.stream().flatMap(x->x.stream()).map(String::toUpperCase).toList());
//         List<String> sentences = Arrays.asList(
//                 "Hello world",
//                 "Java streams are powerful",
//                 "flatMap is useful"
//         );
//         sentences.stream().flatMap(x -> Arrays.stream(x.split(" "))).forEach(System.out::println);
    }
}
