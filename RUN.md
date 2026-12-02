# THM - HashMap Complexity Benchmark Project

## Project Description

Validates a thesis about HashMap operations complexity by collision-chain length `k`:
* `k <= 1`: O(**1**) — lookup in a bucket with at most one entry
* `1 < k <= 7`: O(**n**) — lookup in a bucket that is a linked list (2..7 entries)
* `7 < k`: O(**log n**) — lookup in a bucket that is treeified (>7 entries)

## Project Structure

* `src/main/java/com/maxt/HashMapBench.java` — entry point, runs all benchmarks in `Benches`
* `src/main/java/com/maxt/Benches.java` — contains all three benchmark methods:
  * `benchGetFromMapO1` — lookup in `mapO1` (1 element)
  * `benchGetFromMapOn` — lookup in `mapOn` (8 elements)
  * `benchGetFromMapOlogn` — lookup in `mapOlogn` (all keys from `Keys.KEYS`)
* `src/main/java/com/maxt/HashMapState.java` — shared state with three separate maps initialized in `@Setup`
* `src/main/java/com/maxt/Keys.java` — hardcoded keys with step 64, plus size constants:
  * `O_1_SIZE = 1`
  * `O_N_SIZE = 8`
  * `O_LOGN_SIZE = KEYS.length`

## Current Code State

* All three benchmarks live in a single class `com.maxt.Benches`:
  * `benchGetFromMapO1` — reads `state.mapO1.get(KEY_O_1)`
  * `benchGetFromMapOn` — reads `state.mapOn.get(KEY_O_N)`
  * `benchGetFromMapOlogn` — reads `state.mapOlogn.get(KEY_O_LOGN)`
* Each benchmark has its own map, initialized separately in `HashMapState.setUp()`:
  * `mapO1` — `initMap(O_1_SIZE)` → 1 element
  * `mapOn` — `initMap(O_N_SIZE)` → 8 elements
  * `mapOlogn` — `initMap(O_LOGN_SIZE)` → all `KEYS.length` elements (64)
* No unit tests (`src/test/java` is empty).

## Build Commands

### Compile
```bash
mvn compile
```

### Clean and Compile (recommended before running benchmarks)
```bash
mvn clean compile
```

## Run Commands

### Run all benchmarks (JDK 25 required flag)
```bash
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;C:\Users\<your-user>\.m2\repository\org\openjdk\jmh\jmh-core\1.37\jmh-core-1.37.jar;C:\Users\<your-user>\.m2\repository\net\sf\jopt-simple\jopt-simple\5.0.4\jopt-simple-5.0.4.jar;C:\Users\<your-user>\.m2\repository\org\apache\commons\commons-math3\3.6.1\commons-math3-3.6.1.jar" com.maxt.HashMapBench
```

### Run with verbose GC profiling
```bash
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -prof gc -time 10 -w 1 -i 5
```

## Benchmark Commands

### All three benchmarks together
```bash
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -f 1 -bm averageTime -tu ns
```

### Individual benchmark methods
Because all benchmarks live in a single `Benches` class, filter by method name:

```bash
# Only O(1) lookup (mapO1, 1 element)
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -f 1 -bm averageTime -tu ns -j "benchGetFromMapO1"

# Only O(n) lookup (mapOn, 8 elements)
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -f 1 -bm averageTime -tu ns -j "benchGetFromMapOn"

# Only O(log n) lookup (mapOlogn, all keys)
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -f 1 -bm averageTime -tu ns -j "benchGetFromMapOlogn"
```

## Output Example

```
Benchmark                     Mode  Cnt  Score   Error  Units
Benches.benchGetFromMapO1     avgt    5  2,044   ± 0,010  ns/op
Benches.benchGetFromMapOn     avgt    5  6,510   ± 0,324  ns/op
Benches.benchGetFromMapOlogn  avgt    5  6,716   ± 0,033  ns/op
```

## How to Read Results

| Column | Meaning |
|--------|---------|
| `Benchmark` | Full method name |
| `Mode` | Measurement mode (`avgt` = average time) |
| `Cnt` | Number of measurement iterations |
| `Score` | Average time per operation in the given `Units` |
| `Error` | Margin of error (confidence interval half-width) |
| `Units` | Time unit (`ns/op` = nanoseconds per operation) |

**Interpretation:**
* Lower `Score` = faster operation.
* `O1` (1 element in bucket) should be significantly faster than `On` and `Ologn` because there are no collisions.
* `On` (linked list, up to 7 elements) and `Ologn` (treeified, >7 elements) will be slower because of collision-chain traversal.
* If `Score` for `O1` is around 2 ns/op and `On`/`Ologn` around 6–7 ns/op, the thesis is confirmed: collision chains degrade HashMap performance from O(1) toward O(n)/O(log n).

## Analysis of Results

Based on actual benchmark output:

```
Benches.benchGetFromMapO1     avgt    5  2,044 ns/op   ← O(1), single element, no collision
Benches.benchGetFromMapOn     avgt    5  6,510 ns/op   ← O(n), linked list bucket
Benches.benchGetFromMapOlogn  avgt    5  6,716 ns/op   ← O(log n), treeified bucket
```

* `O1` is ~3x faster than `On` and `Ologn` because the bucket contains only one entry — direct hit, no traversal.
* `On` (8 elements) and `Ologn` (64 elements) are close to each other because Java `HashMap.TREEIFY_THRESHOLD = 8` — at 8 elements the list becomes a tree, but with only 8 elements the tree traversal overhead roughly equals list traversal.
* Tree becomes clearly faster than list only when a single bucket contains hundreds/thousands of colliding keys.

## Notes

* Java 25 (Temurin) and Maven 3.10.2 are installed.
* JMH 1.37 requires `--add-opens java.base/java.util=ALL-UNNAMED` on JDK 25.
* **Never compile outside Maven** — run `mvn clean compile` before running benchmarks. The JMH annotation processor generates `jmh_generated` classes during Maven compilation; direct `javac` or IDE-only compilation produces `VerifyError` at runtime.
* All three maps are initialized separately in `HashMapState.setUp()`: `mapO1` (1 element), `mapOn` (8 elements), `mapOlogn` (all `KEYS.length` elements).
* No unit tests (`src/test/java` is empty).
