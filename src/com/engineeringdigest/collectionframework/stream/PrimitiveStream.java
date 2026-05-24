

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Random;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.stream.DoubleStream;
import java.util.stream.IntStream;

public class PrimitiveStream {
    public static void main(String[] args) {
        int[] numbers = {1, 2, 3, 4, 5};
        IntStream stream = Arrays.stream(numbers);

      // System.out.println(IntStream.range(1, 5).mapToObj(Integer::valueOf).collect(Collectors.toList()));
      // System.out.println(IntStream.rangeClosed(1, 5).boxed().collect(Collectors.toList()));

      // IntStream.of(1, 2, 3, 4);
      // DoubleStream.iterate(1.1, x -> x + 1)
      //     .limit(5)
      //     .peek(System.out::println) // optional, just for debugging
      //     .forEach(x -> {});          // triggers the stream

 

      // IntStream.iterate(1, x->x+1).limit(5).forEach(System.out::println);
        DoubleStream doubles = new Random().doubles(5,100,200);
      //         doubles.forEach(System.out::println);
      //        System.out.println(doubles.min());
      //      System.out.println(doubles.max());
      //     System.out.println(doubles.average());
      //        doubles.mapToInt(x -> (int) (x + 1));
      //  System.out.println(doubles.boxed().toList());
      //  IntStream intStream = new Random().ints(5,1,100);
      //System.out.println(intStream.boxed().toList());
       
        DoubleSummaryStatistics summaryStatistics = doubles.summaryStatistics();
       System.out.println( summaryStatistics);
             AtomicInteger i = new AtomicInteger(0);
             List<Integer>list = Arrays.asList(1,5,8,7);
           
     List<Integer>l=list.stream().map(z->{
             z=z+i.get();
             i.set(z);
             return z;}).toList();
            System.out.println(l);
    }
}
   
