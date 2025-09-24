package lambda;

import java.util.Arrays;
import java.util.List;
import java.util.function.*;

public class LambdaExpression {
    public static void main(String[] args) {
        //Predicate
        Predicate<Integer> predicate = x-> x>5;
        System.out.println(predicate.test(6));
        Predicate<String> wordStartsWithA = x-> x.toLowerCase().startsWith("a");
        Predicate<String> wordEndsWithT = x-> x.toLowerCase().endsWith("t");
        System.out.println(wordStartsWithA.test("Aman"));
        Predicate<String> combined = wordStartsWithA.or(wordEndsWithT);
        System.out.println(combined.test("ane"));

        //Functions
        Function<Integer,Boolean> checkIfNumIsEven = a->{

            System.out.println(a%2==0);
            return a%2==0;
        };
        System.out.println(checkIfNumIsEven.apply(6));

        //Consumer -> It takes args and perform something but don't return anything
        Consumer<Integer> consumer = (a)-> System.out.println(a*10);
        consumer.accept(10);

        //Supplier -> It does not take an args but return a val
        Supplier<Integer> supplier = ()-> {
            int sum = 0;
            for(int i = 0;i<=10;i++){
                sum+=i;
            }
            return sum;
        };
        System.out.println(supplier.get());

        //BiPredicate, BiConsumer, BiFunction
        BiPredicate<Integer,Integer> biPredicate = (x,y)->(x+y)%2==0;
        System.out.println(biPredicate.test(2,3));
        BiConsumer<Integer,String > biConsumer = (x,y)->{
            System.out.println(x);
            System.out.println(y);
        };
        BiFunction<String,String,Integer> biFunction = (x,y)->{
            return ((x+y).length());
        };
        biConsumer.accept(4,"aman");
        System.out.println(biFunction.apply("A","bbb"));

        // UnaryOperator, BinaryOperator
        UnaryOperator<Integer> unaryOperator = x-> x+2;
        BinaryOperator<Integer> binaryOperator = (x,y)-> x+ y;
        System.out.println(unaryOperator.apply(5));
        System.out.println(binaryOperator.apply(5,7));

        //Method Reference
        List<String> students = Arrays.asList("A","B","C");
        students.forEach(System.out::println);

        //Constructor Reference
        List<String> mobilePhones = Arrays.asList("Apple","Samsung");
        mobilePhones.forEach(MobilePhone::new);







    }
    static class MobilePhone{
        String phoneName;

        public MobilePhone(String phoneName) {
            this.phoneName = phoneName;
            System.out.println(phoneName);
        }
    }


}
