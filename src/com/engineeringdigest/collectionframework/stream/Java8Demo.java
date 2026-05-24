
import java.util.Arrays;
import java.util.List;
import java.util.function.Predicate;
import java.util.stream.Collectors;

@FunctionalInterface
interface MathOperation {

    int operate(int a, int b);

}

public class Java8Demo {

    public static void main(String[] args) {

        // Streams
        // Java 8 --> minimal code, functional programing
        // Java 8 --> lambda expression, Streams, Date & Time API
        // lambda expression
        // lambda expression is an anonymous function ( no name, no return type, no access modifier )
        // Thread t1 = new Thread(() -> {
        //     System.out.println("Hello");
        // });
        // t1.start();
        // MathOperation s= new MathOperation() {
        //     @Override
        //     public int operate(int a, int b) {
        //       return a+b;
        //     }
        // };
        MathOperation sumOperation = (a, b) -> a + b;
        MathOperation subtractOperation = (a, b) -> a - b;
        int result = sumOperation.operate(1, 2);
        //System.out.println(result);

        // Predicate --> Functional interface ( Boolean valued function )
        Predicate<Integer> isEven = x -> x % 2 == 0;
        // System.out.println(isEven.test(4));

        Predicate<String> isWordStartingWithA = x -> x.toLowerCase().startsWith("a");
        Predicate<String> isWordEndingWithT = x -> x.toLowerCase().endsWith("t");
        Predicate<String> p = isWordStartingWithA.and(isWordEndingWithT);
        // System.out.println(p.test("Akshat"));
        Predicate<String> and = isWordStartingWithA.and(isWordEndingWithT);
        // System.out.println(and.test("Akshay"));

        //     // Function --> work for you
        // Predicate<Integer> isPositive = x -> x > 0;
        // Predicate<Integer> even = x -> x % 2 == 0;
        // Predicate<Integer> r1 = isPositive.and(even);
        // System.out.println(r1.test(4));
        // Function<Integer, Integer> doubleIt = x -> 2 * x;
        // Function<Integer, Integer> tripleIt = x -> 4 + x;
        // Function<Integer, Integer> andThen = doubleIt.andThen(tripleIt);
        // System.out.println(andThen.apply(20)); 
        // System.out.println(doubleIt.compose(tripleIt).apply(20)); // same
        // Function<Integer, Integer> identity = Function.identity();
        // Integer res2 = identity.apply(5);
        // System.out.println(res2);
        // Consumer
        // Consumer<Integer> print = x -> System.out.println(x);
        //  print.accept(51);
        //  Consumer<Integer> r= new Consumer<Integer>(){
        //     @Override
        //     public void accept(Integer t) {
        //        System.out.println("Hi " + t);
        //     }
        //  };
        //  ArrayList<Integer> list = new ArrayList<>();
        // list.add(10);
        // list.add(20);
        // list.add(30);
        // list.add(40);
        // list.add(50);
        // Consumer<ArrayList<Integer>> r = new Consumer<ArrayList<Integer>>() {
        //     @Override
        //     public void accept(ArrayList<Integer> t) {
        //         for(Integer i : t){
        //             System.out.println("Hi " + i);
        //         }
        //     }
        // };
        // r.accept(list);
        // foreach internally -: for(Integer i : list){
        //     consumer.accept(i);
        // }
        //    List<Integer> list = Arrays.asList(1, 2, 3, 4);
        //     Consumer<List<Integer>> printList = x -> {
        //         for (int i : x) {
        //             System.out.println(i);
        //         }
        //     };
        //   Consumer<List<Integer>>x1=x->System.out.println(x);
        //    x1.accept(list);
        //     // Supplier
        // Supplier<String> giveHelloWorld = () -> "Hello World";
        // System.out.println(giveHelloWorld.get());
        //     // combined example
        // Predicate<Integer> predicate = x -> x % 2 == 0;
        // Function<Integer, Integer> function = x -> x * x;
        // Consumer<Integer> consumer = x -> System.out.println(x);
        // Supplier<Integer> supplier = () -> 100;
        // if (predicate.test(supplier.get())) {
        //     consumer.accept(function.apply(supplier.get()));
        // }
        //  BiPredicate<Integer, Integer> c = (x, y) -> x % 2 == 0 && y % 4 == 0;
        //  System.out.println((c.test(4, 4)));
        //  BiPredicate<Integer,Integer> c1= (a,b)->a>=b;
        //  BiPredicate<Integer,Integer> c2= (a,b)->a/b==1;
        //  System.out.println((c1.and(c2)).test(4, 4));
        //     // BiConsumer, BiFunction
        //    BiConsumer<Integer, String> biConsumer = (x, y) -> {
        //        System.out.println(x);
        //        System.out.println(y);
        //    };
        //    biConsumer.accept(5, "10");
        //  BiFunction<String, String, Integer> biFunction = (x, y) -> (x + y).length();
        //  System.out.println(biFunction.apply("ay", "mn"));
        //  UnaryOperator, BinaryOperator
        //  UnaryOperator<Integer> a = x -> 2 * x;
        //  BinaryOperator<Integer> b = (x, y) -> x + y;
        //  Method reference --> use method without invoking & in place of lambda expression
        //  List<String> students = Arrays.asList("Ram", "Shyam", "Ghanshyam","Gyan");
        //  students.forEach(x -> System.out.println(x));
        //  students.forEach(System.out::println);
        //  Constructor reference
        List<String> names = Arrays.asList("A", "B", "C", "E");
        List<MobilePhone> mobilePhoneList = names.stream().map(MobilePhone::new).collect(Collectors.toList());
        // mobilePhoneList.stream().map(x -> x.name).forEach(System.out::println);

    }
}

class MobilePhone {

    String name;

    public MobilePhone(String name) {
        this.name = name;
    }
}

// @FunctionalInterface
// interface MathOperation {
//     int operate(int a, int b);
// }
