package streams;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Stream;

public class StreamOperation {
    public static void main(String[] args) {
        //How to use Streams?
        //Source, intermediate operation & terminal function

        // Intermediate operation converts one stream to another stream
        // Intermediate operations are lazy and only execute when they have a terminal fnc

        List<String> students = Arrays.asList("Aman","Shyam","Raghu","Aisha","Aman");
        //filter is the intermediate operation but this will not work till we apply a terminal fnc
        Stream<String> stream = students.stream().filter(x->x.startsWith("A"));
        //this is the terminal fnc and the filtration will only work once it has it terminal fnc
        List<String > list = stream.toList();
        list.forEach(x-> System.out.println(x));

        List<String> upperCaseList = students.stream().map(student-> student.toUpperCase()).toList();
        upperCaseList.forEach(x-> System.out.println(x));

        Stream<String> sorted = students.stream().sorted();
        List<String> sortedStudents = students.stream().sorted(Comparator.comparingInt(String::length)).toList();
        sortedStudents.forEach(x-> System.out.println(x));

        //distinct -> return distinct results
        System.out.println(students.stream().filter(x->x.startsWith("A")).distinct().count());

        //limit -> return only those elements which are within the limited range
        System.out.println(students.stream().filter(x->x.startsWith("A")).limit(1).count());
        System.out.println(Stream.iterate(1,x-> x+1).limit(100).toList());

        //skip -> this code will skip first 10 results
        System.out.println(Stream.iterate(1,x->x+1).skip(10).limit(50).toList());
    }
}
