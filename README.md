# Test HashMap

Project validates a thesis about [HashMap](https://docs.oracle.com/javase/8/docs/api/java/util/HashMap.html) operations complexity:
* O(**1**) lookup in a bucket with at most one entry
* O(**N**) — lookup in a bucket that is a linked list (2..10 entries)
* O(**log N**) — lookup in a bucket that is treeified (>10 entries)

Entries have the same key hash causing collision.

## Project structure

* `src/main/java/com/maxt/HashMapBench.java` — entry point, runs all benchmarks in `Benchmarks`
* `src/main/java/com/maxt/Benchmarks.java` — single benchmark method `benchGet(HashMapState state)`
* `src/main/java/com/maxt/HashMapState.java` — shared state with benchmark specs (`@Param spec`)
* `src/main/java/com/maxt/Keys.java` — hardcoded keys (step 128, base 1735689613, max 128)

`spec` values in `HashMapState` define the number of entries to be put into map with benchmark setup:
* `mono - O(1) : 1`
* `list - O(N) : 2`
* `list - O(N) : 8`
* `list - O(N) : 9`
* `list - O(N) : 10`
* `tree, depth ~4 - O(logN) : 11`
* `tree, depth ~7 - O(logN) : 96`
* `2 trees, depth ~6 - O(logN) : 97`
* `2 trees, depth ~7 - O(logN) : 128`

## Build and run

See [RUN.md](RUN.md).

## Run example
```
Benchmark                                       (spec)  Mode  Cnt  Score   Error  Units
Benchmarks.benchGet                    mono - O(1) : 1  avgt    5  1,526 ? 0,015  ns/op
Benchmarks.benchGet                    list - O(N) : 2  avgt    5  1,897 ? 0,026  ns/op
Benchmarks.benchGet                    list - O(N) : 4  avgt    5  3,004 ? 0,021  ns/op
Benchmarks.benchGet                    list - O(N) : 6  avgt    5  4,285 ? 0,032  ns/op
Benchmarks.benchGet                    list - O(N) : 7  avgt    5  4,948 ? 0,118  ns/op
Benchmarks.benchGet                    list - O(N) : 8  avgt    5  5,857 ? 0,081  ns/op
Benchmarks.benchGet                    list - O(N) : 9  avgt    5  6,462 ? 0,104  ns/op
Benchmarks.benchGet                   list - O(N) : 10  avgt    5  7,083 ? 0,041  ns/op
Benchmarks.benchGet      tree, depth ~4 - O(logN) : 11  avgt    5  4,074 ? 0,060  ns/op
Benchmarks.benchGet      tree, depth ~4 - O(logN) : 16  avgt    5  5,478 ? 0,033  ns/op
Benchmarks.benchGet      tree, depth ~5 - O(logN) : 32  avgt    5  6,518 ? 0,053  ns/op
Benchmarks.benchGet      tree, depth ~6 - O(logN) : 64  avgt    5  7,285 ? 0,414  ns/op
Benchmarks.benchGet      tree, depth ~7 - O(logN) : 96  avgt    5  8,629 ? 0,221  ns/op
Benchmarks.benchGet   2 trees, depth ~6 - O(logN) : 97  avgt    5  5,527 ? 0,065  ns/op
Benchmarks.benchGet  2 trees, depth ~6 - O(logN) : 112  avgt    5  6,017 ? 0,059  ns/op
Benchmarks.benchGet  2 trees, depth ~7 - O(logN) : 128  avgt    5  6,551 ? 0,073  ns/op
```

## Run results analysis
* Get for 1 element is much faster than `O(N)` and `O(log N)` cases - no collisions, no traversal, direct hit.
* `TREEIFY_THRESHOLD = 8` and `MIN_TREEIFY_CAPACITY = 64` in `HashMap` together with resizing define when bucket switches from list to tree: it happens after 10 elements added.
* Get for 10 elements (linked list) is much higher than for 11 elements (tree).
* Tree becomes slower than list at around the same level of depth, it happens when a single bucket contains hundreds of entries with colliding keys

The thesis is confirmed: collision chains degrade HashMap performance from O(**1**) toward O(**N**)/O(**log N**).
