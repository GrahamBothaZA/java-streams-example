## 💡 What Are Java Streams?

Think of Java Streams like a conveyor belt in a factory.

- You put a bunch of items on the belt (your data: a list, array, etc.)
- The belt moves the items through different stations (stream operations)
- Each station does something to the items (filtering, transforming, counting, etc.)
- At the end, you get a result

> The key idea: Streams let you process collections of data in a clean, readable way.

## ✅ Why Use Streams?

- Less boilerplate code (no need for loops everywhere)
- More readable 
- Powerful operations (filtering, mapping, reducing)
- Can run in parallel easily

### Without Streams (Old Way)
```java
List<String> names = List.of("Alice", "Bob", "Charlie");
List<String> result = new ArrayList<>();

for (String name : names) {
    if (name.startsWith("A")) {
        result.add(name.toUpperCase());
    }
}
System.out.println(result); // [ALICE]
```

### With Streams (New Way)
```java
List<String> names = List.of("Alice", "Bob", "Charlie");

List<String> result = names.stream()
    .filter(name -> name.startsWith("A"))
    .map(String::toUpperCase)
    .toList();

System.out.println(result); // [ALICE]
```

### Important Notes

- Streams don't change the original list — they create new data.
- Streams only run when you ask for a final result (lazy evaluation).
- Stream ≠ Storage — it's just a pipeline for processing data.

## When To Use Streams?

Use streams when you want to process collections clearly and efficiently.

Avoid streams if:
- The logic becomes too complicated and less readable
- You need indexing or modifying the original list directly

## 🧱 1. Creating Streams

These are ways to start (or create) a Stream.

|Method|Description|Example|
|-|-|-|
|`Collection.stream()`|Create a stream from a Collection (like a List or Set)|`list.stream()`|
|`Collection.parallelStream()`|Creates a stream that runs operations in parallel|`list.parallelStream()`|
|`Stream.of(T... values)`|Create a stream from given values|`Stream.of(1, 2, 3)`|
|`Arrays.stream(array)`|Create a stream from an array|`Arrays.stream(arr)`|
|`Stream.empty()`|Create an empty stream|`Stream.empty()`|
|`Stream.generate(Supplier)`|Creates an infinite stream (you must limit it)|`Stream.generate(Math::random).limit(5)`|
|`Stream.iterate(seed, unaryOperator)`|Infinite sequence starting from a seed value|`Stream.iterate(1, n -> n + 1).limit(10)`|


## ⚙️ 2. Intermediate Operations

These are the “stations” on the conveyor belt — they transform or filter the stream.
They return another Stream, so you can chain more operations.

|Operation|Description|Example|
|-|-|-|
|`filter(Predicate)`|Keep only elements that match a condition|`.filter(n -> n > 5)`|
|`map(Function)`|Transform each element into something else|`.map(String::toUpperCase)`|
|`flatMap(Function)`|Flatten nested structures (e.g. List<List<T>>)|`.flatMap(List::stream)`|
|`distinct()`|Remove duplicates (uses equals())|`.distinct()`|
|`sorted()`|Sort elements in natural order|`.sorted()`|
|`sorted(Comparator)`|Sort with a custom comparator|`.sorted(Comparator.reverseOrder())`|
|`peek(Consumer)`|Perform an action (like debugging/logging) without changing the stream|`.peek(System.out::println)`|
|`limit(long)`|Take only the first n elements|`.limit(5)`|
|`skip(long)`|Skip the first n elements|`.skip(3)`|
|`takeWhile(Predicate)`|Take elements while condition is true (Java 9+)|`.takeWhile(n -> n < 10)`|
|`dropWhile(Predicate)`|Skip elements while condition is true (Java 9+)|`.dropWhile(n -> n < 10)`|


## 🏁 3. Terminal Operations

These end the stream and produce a result — like a list, number, or boolean.
Once you call a terminal operation, the stream is closed.

|Operation|Description|Example|
|-|-|-|
|`forEach(Consumer)`|Perform an action for each element|`.forEach(System.out::println)`|
|`forEachOrdered(Consumer)`|Like forEach but keeps encounter order (useful in parallel streams)|`.forEachOrdered(System.out::println)`|
|`toArray()`|Convert to array|`.toArray()`|
|`collect(Collector)`|Gather results into a collection or summary|`.collect(Collectors.toList())`|
|`reduce(BinaryOperator)`|Combine elements into one (sum, product, etc.)|`.reduce(0, Integer::sum)`|
|`count()`|Count elements|`.count()`|
|`anyMatch(Predicate)`|Returns true if any match condition|`.anyMatch(n -> n > 10)`|
|`allMatch(Predicate)`|Returns true if all match condition|`.allMatch(n -> n > 0)`|
|`noneMatch(Predicate)`|Returns true if none match condition|`.noneMatch(n -> n < 0)`|
|`findFirst()`|Get the first element (Optional)|`.findFirst()`|
|`findAny()`|Get any element (useful for parallel streams)|`.findAny()`|


## 🧠 Summary: Stream Lifecycle

1. Create a `stream`
2. Apply `intermediate operations` (chain transformations)
3. Apply a `terminal operation` (produce result)