package streams;

import java.util.*;
import java.util.stream.*;

class Person {
    String name;
    int age;
    Person(String name, int age) {
        this.name = name;
        this.age = age;
    }
    public String toString() {
        return name + " (" + age + ")";
    }
}

public class StreamSorted {
    public static void main(String[] args) {
        List<Person> people = Arrays.asList(
                new Person("Johny", 25),
                new Person("Alice", 25),
                new Person("Bob", 20)
        );

        // Sort by age ascending
        List<Person> byAgeAsc = people.stream()
                .sorted(Comparator.comparingInt(p -> p.age))
                .collect(Collectors.toList());

        // Sort by name descending
        List<Person> byNameDesc = people.stream()
                .sorted(Comparator.comparing((Person p) -> p.name).reversed())
                .collect(Collectors.toList());

        System.out.println("By Age Asc: " + byAgeAsc);
        System.out.println("By Name Desc: " + byNameDesc);

        List<Person> sorted = people.stream()
                .sorted(Comparator.comparingInt((Person p) -> p.age)      // primary
                        .thenComparing(p -> p.name))            // secondary
                .collect(Collectors.toList());
        sorted.forEach(x-> System.out.println(x));

    }
}

