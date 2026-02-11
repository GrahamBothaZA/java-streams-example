package nl.grey;


import java.util.*;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {

        // The below exercises are from the EXERCISES.md file in the project

        //TIP: 1. Filter Even Numbers

        System.out.println("1) -------------");
        List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
        numbers.stream().filter(i -> i % 2 == 0).forEach(System.out::println);

        //TIP: 2. Convert to Uppercase

        System.out.println("\n2) -------------");
        List<String> words = List.of("java", "streams", "are", "fun");
        words.stream().map(String::toUpperCase).forEach(System.out::println);

        //TIP: 3. Count how many names start with "A"

        System.out.println("\n3) -------------");
        List<String> names = List.of("Alice", "Bob", "Amanda", "Alex", "Ben");
        System.out.println(names.stream().filter(n -> n.startsWith("A")).count());

        //TIP: 4. Create a list of their squares

        System.out.println("\n4) -------------");
        List<Integer> nums = List.of(2, 4, 6, 8);
        nums.stream().map(n -> n * n).forEach(System.out::println);

        //TIP: 5. Check if any fruit name has more than 5 letters.

        System.out.println("\n5) -------------");
        List<String> fruits = List.of("apple", "banana", "cherry", "date");
        fruits.stream().filter(n -> n.length() > 5).forEach(System.out::println);

        //TIP: 6. Find the sum of all odd numbers.

        System.out.println("\n6) -------------");
        List<Integer> numsA = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
        System.out.println(numsA.stream().filter(n -> n % 2 != 0).reduce(0, Integer::sum));

        //TIP: 7. Use reduce() or max() to find the longest word.

        System.out.println("\n7) -------------");
        List<String> wordsA = List.of("cat", "hippopotamus", "dog", "elephant");
        wordsA.stream().max(String::compareTo).ifPresent(System.out::println);

        //TIP: 8. Get all unique numbers and sort them ascending.

        System.out.println("\n8) -------------");
        List<Integer> numsB = List.of(5, 3, 9, 3, 9, 2, 1, 2);
        numsB.stream().distinct().sorted().forEach(System.out::println);

        //TIP: 9. Use Collectors.joining(" ") to produce "I love Java Streams".

        System.out.println("\n9) -------------");
        List<String> wordsB = List.of("I", "love", "Java", "Streams");
        System.out.println(wordsB.stream().collect(Collectors.joining(" ")));

        //TIP: 10. Find the average age using streams.

        System.out.println("\n10) -------------");
        record Person(String name, int age) {}
        List<Person> people = List.of(
                new Person("Alice", 30),
                new Person("Bob", 25),
                new Person("Charlie", 35)
        );

        System.out.println(people.stream().mapToInt(person -> person.age).average().orElse(0));

        //TIP: 11. Use Collectors.groupingBy() to group names by their first letter.

        System.out.println("\n11) -------------");
        List<String> namesA = List.of("Alice", "Bob", "Charlie", "Alex", "Brian");
        System.out.println(namesA.stream().collect(Collectors.groupingBy(f -> f.charAt(0), Collectors.toList())));

        //TIP: 12. Use Collectors.partitioningBy() to split numbers into evens and odds.

        System.out.println("\n12) -------------");
        List<Integer> numbersA = List.of(1,2,3,4,5,6,7,8,9);
        System.out.println(numbersA.stream().collect(Collectors.partitioningBy(n -> n % 2 == 0)));

        //TIP: 13. Use flatMap() to produce ["a", "b", "c", "d", "e"].

        System.out.println("\n13) -------------");
        List<List<String>> nested = List.of(
                List.of("a", "b"),
                List.of("c", "d"),
                List.of("e")
        );
        System.out.println(nested.stream().flatMap(List::stream).collect(Collectors.toList()));

        //TIP: 14. Find which word occurs the most.

        System.out.println("\n14) -------------");
        List<String> wordsC = List.of("apple", "banana", "apple", "orange", "banana", "apple");
        wordsC.stream().collect(Collectors.groupingBy(w -> w, Collectors.counting())).forEach((w, c) -> System.out.println(w + ": " + c));

        //TIP: 15. Get the 3 longest words using sorted and limit.

        System.out.println("\n15) -------------");
        List<String> wordsD = List.of("elephant", "dog", "hippopotamus", "cat", "giraffe");
        wordsD.stream().sorted(Comparator.comparing(String::length).reversed()).limit(3).forEach(System.out::println);

        //TIP: 16. Group employees by department.

        System.out.println("\n16) -------------");

        record Employee(String name, String department, double salary) {}
        List<Employee> employees = List.of(
                new Employee("Alice", "IT", 90000),
                new Employee("Bob", "Finance", 80000),
                new Employee("Charlie", "IT", 95000),
                new Employee("Diana", "HR", 70000)
        );

        employees.stream().collect(Collectors.groupingBy(Employee::department)).forEach((dept, emps) -> System.out.println(dept + ": " + emps));

        //TIP: 17. From the same list above, find the employee with the highest salary.

        System.out.println("\n17) -------------");

        employees.stream().max(Comparator.comparing(Employee::salary)).ifPresent(System.out::println);

        //TIP: 18. Get Names of Employees with Salary > 80,000

        System.out.println("\n18) -------------");

        employees.stream().filter(emp -> emp.salary > 80000).map(Employee::name).forEach(System.out::println);

        //TIP: 19. Split words and create a frequency map {java=2, stream=3, map=1, filter=1}.

        System.out.println("\n19) -------------");

        String text = "java stream stream map filter java stream";

        Map<String, Long> frequency = Arrays.stream(text.split(" "))
            .collect(Collectors.groupingBy(
                    word -> word,
                    Collectors.counting()
            ));

        System.out.println(frequency);

        //TIP: 20. Create a list of 10 million random integers and:
        //  - Sum them with a sequential stream
        //  - Sum them with a parallel stream
        //  - Compare performance.


        System.out.println("\n20) -------------");

        // Create 10 million random integers
        List<Integer> numbersZ = new Random()
                .ints(10_000_000, 0, 100)
                .boxed()
                .collect(Collectors.toList());

        // Sequential stream
        long startSeq = System.currentTimeMillis();
        long sumSeq = numbersZ.stream()
                .mapToLong(Integer::longValue)
                .sum();
        long endSeq = System.currentTimeMillis();

        // Parallel stream
        long startPar = System.currentTimeMillis();
        long sumPar = numbersZ.parallelStream()
                .mapToLong(Integer::longValue)
                .sum();
        long endPar = System.currentTimeMillis();

        System.out.println("Sequential Sum: " + sumSeq);
        System.out.println("Sequential Time: " + (endSeq - startSeq) + " ms");

        System.out.println("Parallel Sum: " + sumPar);
        System.out.println("Parallel Time: " + (endPar - startPar) + " ms");
    }
}