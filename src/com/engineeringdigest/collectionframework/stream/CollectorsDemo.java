
import java.util.*;
import java.util.stream.Collector;
import java.util.stream.Collectors;

public class CollectorsDemo {

    public static void main(String[] args) {

        // Collectors is a utility class
        // provides a set of methods to create common collectors
        // 1. Collecting to a List
        List<String> names = Arrays.asList("Alice", "Bob", "Charlie", "Alex");

        List<String> res1 = names.stream()
                .filter(name -> name.startsWith("A"))
                .collect(Collectors.toCollection(ArrayList::new));

        // System.out.println(res1);
        // 2. Collecting to a Set
        List<Integer> nums = Arrays.asList(8, 2, 2, 3, 4, 4, 5, 10);

        Set<Integer> set1 = nums.stream()
                .collect(Collectors.toCollection(TreeSet::new));

        // 3. Collecting to a Specific Collection
        ArrayDeque<String> collect = names.stream()
                .collect(Collectors.toCollection(ArrayDeque::new));

        // // 4. Joining Strings
        // // Concatenates stream elements into a single String
        // String concatenatedNames = names.stream()
        //         .map(String::toUpperCase)
        //         .collect(Collectors.joining(", "));
        // System.out.println(concatenatedNames);
        // System.out.println(
        //         nums.stream()
        //                 .filter(x -> x % 2 == 0)
        //                 .map(x -> x.toString())
        //                 .collect(Collectors.toList())
        // );
        // System.out.println(
        //         nums.stream()
        //                 .filter(x -> x % 2 == 0)
        //                 .map(String::valueOf)
        //                 .collect(Collectors.toList())
        // );
        // Optional<String> o1 = Optional.ofNullable(null);
        // o1.map(String::toUpperCase)
        //   .ifPresent(System.out::println);
        // // 5. Summarizing Data
        // // Generates statistical summary (count, sum, min, average, max)
        List<Integer> numbers = Arrays.asList(2, 3, 5, 7, 11);

        IntSummaryStatistics stats = numbers.stream()
                .collect(Collectors.summarizingInt(x -> x + 1));

        // System.out.println(stats);
        IntSummaryStatistics summaryStatistics = numbers.stream()
                .mapToInt(Integer::intValue)
                .map(x -> x + 1)
                .summaryStatistics();

        // System.out.println("Count: " + stats.getCount());
        // System.out.println("Sum: " + stats.getSum());
        // System.out.println("Min: " + stats.getMin());
        // System.out.println("Average: " + stats.getAverage());
        // System.out.println("Max: " + stats.getMax());
        // // 6. Calculating Averages
        // Double average = numbers.stream()
        //         .collect(Collectors.averagingInt(x -> x));
        // System.out.println("Average: " + average);
        // // 7. Counting Elements
        // Long count = numbers.stream()
        //         .collect(Collectors.counting());
        // System.out.println("Count: " + count);
        // // 8. Grouping Elements
        List<String> words = Arrays.asList(
                "hello", "world", "java", "java", "streams", "collecting"
        );

        // TreeMap<String,Integer> x1= new TreeMap<>();
        // System.out.println(Arrays.toString(words.stream().toArray(String[]::new)));
        // System.out.println(words.stream()
        //       .collect(Collectors.groupingBy(String::length)));
        Collector<String, ?, Map<Integer, List<String>>> groupingBy
                = Collectors.groupingBy(
                        String::length,
                        () -> new TreeMap<>(Comparator.reverseOrder()),
                        Collectors.toList()
                );

        // System.out.println(
        //         words.stream()
        //                 .sorted(Comparator.comparing(String::length).reversed())
        //                 .toList()
        // );
        Map<Integer, List<String>> result
                = words.stream().collect(groupingBy);
        // System.out.println(result);
        // Map<String, Long> result1 = words.stream()
        //         .collect(Collectors.groupingBy(
        //                 Function.identity(),
        //                 TreeMap::new,
        //                 Collectors.counting()
        //         ));
        // System.out.println(result1);

        // // 9. Partitioning Elements
        // // Partitions elements into two groups (true and false) based on a predicate
        // System.out.println(
        //         words.stream()
        //                 .collect(Collectors.partitioningBy(u -> u.length() > 5))
        // );
        // 10. Mapping and Collecting
        //  Applies a mapping function before collecting
        //        Map<Integer, List<Character>> r
        //         = words.stream()
        //                 .filter(Objects::nonNull) // remove null strings
        //                 .filter(s -> !s.isEmpty()) // remove empty strings
        //                 .collect(Collectors.groupingBy(
        //                         String::length,
        //                         Collectors.mapping(
        //                                 s -> s.charAt(0),
        //                                 Collectors.toList()
        //                         )
        //                 ));
        //                 System.out.println(r);
        // // Example 1: Collecting Names by Length
        List<String> l1 = Arrays.asList(
                "Anna", "Bob", "Alexander", "Brican", "Alice"
        );

        // System.out.println(
        //         l1.stream().collect(Collectors.groupingBy(String::length))
        // );
        // // Example 2: Counting Word Occurrences
        // String sentence = "hello world";
        // Map<String, Long> collect1
        //         = Arrays.stream(sentence.split(" "))
        //                 .collect(Collectors.groupingBy(
        //                         c -> c,
        //                         Collectors.counting()
        //                 ));
        //  System.out.println(collect1);
        // // Example 3: Partitioning Even and Odd Numbers
        List<Integer> l2 = Arrays.asList(1, 2, 3, 4, 5, 6);
        // System.out.println(
        //         l2.stream()
        //                 .collect(Collectors.partitioningBy(x -> x % 2 == 0))
        // );
        // // Example 4: Summing Values in a Map
        Map<String, Long> items = new HashMap<>();
        items.put("Apple", 24L);
        items.put("Banana", 34L);
        items.put("Orange", 44L);
        items.put("Papaya", 56L);

        // Map<String, Long> sorted = items.entrySet()
        //         .stream()
        //         .sorted(Map.Entry.comparingByValue(Comparator.reverseOrder()))  // Comparator.comparing(Map.Entry::getValue, Comparator.reverseOrder())
        //         .collect(Collectors.toMap(
        //                 Map.Entry::getKey,
        //                 Map.Entry::getValue,
        //                 (e1, e2) -> e1,
        //                 LinkedHashMap::new
        //         ));
        // System.out.println(sorted);
        // System.out.println(
        //         items.entrySet()
        //                 .stream()
        //                 .map(m -> m.getValue())
        //                 .reduce(0L, Long::sum)
        // );
        // System.out.println(
        //         Arrays.toString(l1.stream().toArray(String[]::new))
        // );
        // System.out.println(items.values().stream().reduce(0L, Long::sum));
        // System.out.println(
        //         items.values().stream()
        //                 .collect(Collectors.summingLong(r -> r))
        // );
        // System.out.println(
        //         items.entrySet().stream()
        //                 .collect(Collectors.summingLong(e -> e.getValue()))
        // );
        // // Example 5: Creating a Map from Stream Elements
        List<String> fruits = Arrays.asList(
                "Apple", "Banana", "Cherry", "Apple", "Cherry"
        );

        // System.out.println(
        //     fruits.stream().collect(
        //         Collectors.toMap(
        //             (String h) -> h.toUpperCase(),   // Key
        //             (String c) -> c.length(),        // Value
        //             (e, p) -> e,                     // Merge
        //             () -> new TreeMap<String, Integer>()
        //         )
        //     )
        // );
        // Example 6:
        List<String> words2 = Arrays.asList(
                "apple", "banana", "apple", "orange", "banana", "apple", "mango"
        );
        // System.out.println(
        //         words2.stream()
        //                 .collect(Collectors.toMap(
        //                         k -> k,
        //                         v -> 1,
        //                         Integer::sum,
        //                         () -> new TreeMap<String, Integer>()
        //                 ))
        // );
        // Collecting and then modifying result
        // List<String> unmodifiableList = names.stream()
        // .collect(Collectors.collectingAndThen(
        //         Collectors.toList(),
        //         Collections::unmodifiableList
        // ));

        // System.out.println(unmodifiableList);
        // Reducing collector
        //   Optional<Integer> sum = nums.stream()
        //         .collect(Collectors.reducing((a, b) -> a + b));
        //   System.out.println(sum.orElse(0));
        // Multi-level grouping
        // Map<Integer, Map<String, List<String>>> multiGroup
        //         = words.stream().collect(Collectors.groupingBy(
        //                 String::length,
        //                 TreeMap::new,
        //                 Collectors.groupingBy(
        //                         w -> w.contains("a") ? "Y" : "N",
        //                         TreeMap::new,
        //                         Collectors.toList()
        //                 )
        //         ));
        // System.out.println(multiGroup);
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "HR", 50000),
                new Employee("Bob", "HR", 60000),
                new Employee("Charlie", "IT", 70000),
                new Employee("David", "IT", 80000),
                new Employee("Eve", "Finance", 75000)
        );
        // Map<String, Employee> result1
        //         = employees.stream().collect(
        //         Collectors.groupingBy(
        //          Employee::getDepartment,
        //           Collectors.collectingAndThen(
        //            Collectors.reducing(
        //             (e1, e2) -> e1.getSalary() >= e2.getSalary() ? e1 : e2),
        //                                 opt -> opt.orElse(null)
        //                         )
        //                 )
        //         );
        // System.out.println(result1);

        // Map<String, Employee> result2
        //         = employees.stream()
        //                 .collect(Collectors.groupingBy(
        //                   Employee::getDepartment,
        //                    Collectors.collectingAndThen(
        //                     Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)),
        //                      opt -> opt.orElse(null)
        //                         )
        //                 ));
        // System.out.println(result2);
      
 
    }
}

class Employee {

    private String name;
    private String department;
    private double salary;

    public Employee(String name, String department, double salary) {
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }

    @Override
    public String toString() {
        return name + " (" + salary + ")";
    }
}
