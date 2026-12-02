# THM

Project validates a thesis about [HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html) operations complexity:
* `k <= 1`: O(**1**) — lookup in a bucket with at most one entry
* `1 < k <= 7`: O(**n**) — lookup in a bucket that is a linked list (2..7 entries)
* `7 < k`: O(**log n**) — lookup in a bucket that is treeified (>7 entries)

where `k` is number of entries under the same key hash (causing collision).

## Project Structure

* `src/main/java/com/maxt/HashMapBench.java` — entry point
* `src/main/java/com/maxt/Benches.java` — all three benchmark methods:
  * `benchGetFromMapO1` — lookup in `mapO1` (1 element)
  * `benchGetFromMapOn` — lookup in `mapOn` (8 elements)
  * `benchGetFromMapOlogn` — lookup in `mapOlogn` (all keys)
* `src/main/java/com/maxt/HashMapState.java` — shared state with three separate maps
* `src/main/java/com/maxt/Keys.java` — hardcoded constants

## Build

Requires Java 25 (Temurin) and Maven 3.10.2.
More details in [RUN.md].

## Expected Output

```
Benchmark                     Mode  Cnt  Score   Error  Units
Benches.benchGetFromMapO1     avgt    5  2,044   ± 0,010  ns/op
Benches.benchGetFromMapOn     avgt    5  6,510   ± 0,324  ns/op
Benches.benchGetFromMapOlogn  avgt    5  6,716   ± 0,033  ns/op
```

## Results Analysis

| Method | Map Size | Expected Complexity | Score |
|--------|----------|---------------------|-------|
| `benchGetFromMapO1` | 1 element | O(1) | ~2 ns/op |
| `benchGetFromMapOn` | 8 elements | O(n) | ~6.5 ns/op |
| `benchGetFromMapOlogn` | 64 elements | O(log n) | ~6.7 ns/op |

**Interpretation:**

* `O1` (1 element in bucket) is ~3x faster than `On` and `Ologn` because there are no collisions — direct hit, no traversal.
* `On` (linked list, 8 elements) and `Ologn` (treeified, 64 elements) are close to each other because of Java `HashMap.TREEIFY_THRESHOLD = 8` — at 8 elements the list becomes a tree, but tree (64 elements, 6 levels) traversal with overhead roughly equals list (8 elements) traversal.
* Tree would become faster than list only when a single bucket contains hundreds/thousands of entries with colliding keys
* The thesis is confirmed: collision chains degrade HashMap performance from O(1) toward O(n)/O(log n).
