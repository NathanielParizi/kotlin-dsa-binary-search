# Binary search in Kotlin

Binary-search two boundaries of a value in sorted input. For positive banana piles, search the first speed satisfying the hour limit.

## Big O complexity

Range lookup is O(log(n+1)); minimum speed is O(n log(M+1)) for largest pile M. Both use O(1) extra space.

## Run the example and tests

```sh
kotlinc Solution.kt Tests.kt -d example.jar
kotlin -classpath example.jar SolutionKt
kotlin -classpath example.jar Tests
```

Example output

```text
4
```
