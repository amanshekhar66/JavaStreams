package streams;

import javax.print.DocFlavor;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.Set;
import java.util.stream.Collectors;

public class TerminalOperations {
    public static void main(String[] args) {

        List<Integer> list = Arrays.asList(1,2,3,4,5,6);

        //collect
        Set<Integer> filteredList = list.stream().filter(x->x%2==0).collect(Collectors.toSet());
        filteredList.stream().forEach(x-> System.out.println(x));

        //reduce -> Combines elements to produce a single result
        // It returns optional
        Optional<Integer> optionalResult = list.stream().reduce((x,y)->x+y);
        System.out.println(optionalResult.get());

        //count

        //limit

        //anyMatch, allMatch, noneMatch
        System.out.println(list.stream().anyMatch(x->x%2==0)); //true
        System.out.println(list.stream().allMatch(x->x%2==0)); //false
        System.out.println(list.stream().noneMatch(x->x>20)); //true

        //findFirst, findAny -> They return optional
        System.out.println(list.stream().findFirst().get());
        System.out.println(list.stream().findAny().get());

        //Example
        List<String> names = Arrays.asList("Aman","Roopa","Eve");
        System.out.println(names.stream().filter(x->x.length()>3).toList());
    }
}
