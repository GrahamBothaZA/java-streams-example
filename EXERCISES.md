## 🟢 Level 1 – Basics

These focus on filtering, mapping, and collecting.

### 1. Filter Even Numbers

```java
List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9,10);
```

👉 Use streams to collect only the even numbers into a new list.

### 2. Convert to Uppercase

```java
List<String> words = List.of("java", "streams", "are", "fun");
```

👉 Create a list of all words in uppercase.

### 3. Count Strings Starting with a Letter

```java
List<String> names = List.of("Alice", "Bob", "Amanda", "Alex", "Ben");
```

👉 Count how many names start with "A".

### 4. Square and Collect

```java
List<Integer> nums = List.of(2, 4, 6, 8);
```

👉 Create a list of their squares: [4, 16, 36, 64].

### 5. Find Any Match

```java
List<String> fruits = List.of("apple", "banana", "cherry", "date");
```

👉 Check if any fruit name has more than 5 letters.

## 🟡 Level 2 – Intermediate

These involve sorting, reducing, and combining stream operations.

### 6. Sum of Odd Numbers

```java
List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9);
```

👉 Find the sum of all odd numbers.

### 7. Longest Word

```java
List<String> words = List.of("cat", "hippopotamus", "dog", "elephant");
```

👉 Use reduce() or max() to find the longest word.

### 8. Distinct & Sorted

```java
List<Integer> nums = List.of(5, 3, 9, 3, 9, 2, 1, 2);
```

👉 Get all unique numbers and sort them ascending.

### 9. Join Strings

```java
List<String> words = List.of("I", "love", "Java", "Streams");
```

👉 Use Collectors.joining(" ") to produce "I love Java Streams".

### 10. Average Age

```java
record Person(String name, int age) {}
List<Person> people = List.of(
        new Person("Alice", 30),
        new Person("Bob", 25),
        new Person("Charlie", 35)
);
```

👉 Find the average age using streams.

## 🟠 Level 3 – Advanced

These use grouping, partitioning, and flat-mapping.

### 11. Group by First Letter

```java
List<String> names = List.of("Alice", "Bob", "Charlie", "Alex", "Brian");
```

👉 Use Collectors.groupingBy() to group names by their first letter.

Result example:

```java
{A=[Alice, Alex], B=[Bob, Brian], C=[Charlie]}
```

### 12. Partition by Even/Odd

```java
List<Integer> numbers = List.of(1,2,3,4,5,6,7,8,9);
```

👉 Use Collectors.partitioningBy() to split numbers into evens and odds.

### 13. Flatten a List of Lists

```java
List<List<String>> nested = List.of(
        List.of("a", "b"),
        List.of("c", "d"),
        List.of("e")
);
```

👉 Use flatMap() to produce ["a", "b", "c", "d", "e"].

### 14. Most Frequent Word

```java
List<String> words = List.of("apple", "banana", "apple", "orange", "banana", "apple");
```

👉 Find which word occurs the most.

### 15. Top 3 Longest Words

```java
List<String> words = List.of("elephant", "dog", "hippopotamus", "cat", "giraffe");
```

👉 Get the 3 longest words using sorted and limit.

## 🔵 Level 4 – Real-World Practice

### 16. Group Employees by Department

```java
record Employee(String name, String department, double salary) {}
List<Employee> employees = List.of(
        new Employee("Alice", "IT", 90000),
        new Employee("Bob", "Finance", 80000),
        new Employee("Charlie", "IT", 95000),
        new Employee("Diana", "HR", 70000)
);
```

👉 Group employees by department.

Bonus: find average salary per department.

### 17. Find the Highest-Paid Employee
👉 From the same list above, find the employee with the highest salary.

### 18. Get Names of Employees with Salary > 80,000
👉 Return a sorted list of their names.

### 19. Word Frequency Map

```java
String text = "java stream stream map filter java stream";
```

👉 Split words and create a frequency map {java=2, stream=3, map=1, filter=1}.

### 20. Parallel Stream Performance
👉 Create a list of 10 million random integers and:
- Sum them with a sequential stream
- Sum them with a parallel stream
- Compare performance.

## 🧠 Bonus: Trick Questions

### 21. What happens if you call two terminal operations on the same stream?
### 22. How can you debug the flow of data inside a stream chain?
### 23. What’s the difference between map() and flatMap()?
### 24. Why should you avoid using peek() for anything other than debugging?