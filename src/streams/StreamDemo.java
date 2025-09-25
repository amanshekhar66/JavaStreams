package streams;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

public class StreamDemo {
    public static void main(String[] args) {

        //How to use Streams?
        //Source, intermediate operation & terminal function
        List<Integer> num = Arrays.asList(1,2,3,4,5,6);
        System.out.println(num.stream().filter(x->x%2==0).count());

        //Creating arrays from collections
        //1. From collections
        List<Integer> list = Arrays.asList(1,2,3,4);
        Stream<Integer> stream = list.stream();

        //2. From arrays
        int[] arr = {1,2,3};
        Stream<Integer> arrStream = Arrays.stream(arr).boxed();

        //3. Using Stream.of()
        Stream<Integer> stream1 = Stream.of(1,3,2,5);
        stream1.forEach(x-> System.out.println(x));

        //4. Infinite stream
        Stream<Integer> generate = Stream.generate(()-> 1).limit(5);
        //generate.forEach(x-> System.out.println(x));
        List<Integer> list1 = Stream.iterate(1,x->x+1).limit(10).toList();
        list1.forEach(x-> System.out.println(x));
    }
}
