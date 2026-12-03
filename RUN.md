# THM - HashMap Complexity Benchmark Project

## Current Code State

* Benchmarks live in a single class `com.maxt.Benchmarks`:
  * `benchGet()` — performs get from `HashMapState.map` by provided target key `HashMapState.targetKey`
* Map for benchmark is initialized in `HashMapState.setUp()` and populated with some amount of entries
* Number of entries is defined by `HashMapState.spec` benchmark parameter which lists sizes: 1, 2, 8, 9, 10, 11, 96, 97, 128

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

### All benchmarks together

```bash
java --add-opens java.base/java.util=ALL-UNNAMED -cp "target\classes;..." com.maxt.HashMapBench -f 1 -bm averageTime -tu ns
```

## Output Example

```
Benchmark                                       (spec)  Mode  Cnt  Score   Error  Units
Benchmarks.benchGet                    mono - O(1) : 1  avgt    5  1,526 ? 0,015  ns/op
Benchmarks.benchGet                    list - O(N) : 2  avgt    5  1,897 ? 0,026  ns/op
Benchmarks.benchGet                    list - O(N) : 8  avgt    5  5,857 ? 0,081  ns/op
Benchmarks.benchGet                    list - O(N) : 9  avgt    5  6,462 ? 0,104  ns/op
Benchmarks.benchGet                   list - O(N) : 10  avgt    5  7,083 ? 0,041  ns/op
Benchmarks.benchGet      tree, depth ~4 - O(logN) : 11  avgt    5  4,074 ? 0,060  ns/op
Benchmarks.benchGet      tree, depth ~7 - O(logN) : 96  avgt    5  8,629 ? 0,221  ns/op
Benchmarks.benchGet   2 trees, depth ~6 - O(logN) : 97  avgt    5  5,527 ? 0,065  ns/op
Benchmarks.benchGet  2 trees, depth ~7 - O(logN) : 128  avgt    5  6,551 ? 0,073  ns/op
```

## How to Read Results

| Column | Meaning |
|--------|---------|
| `Benchmark` | Full method name with the parameter provided |
| `Mode` | Measurement mode (`avgt` = average time) |
| `Cnt` | Number of measurement iterations |
| `Score` | Average time per operation in the given `Units` |
| `Error` | Margin of error (confidence interval half-width) |
| `Units` | Time unit (`ns/op` = nanoseconds per operation) |

**Interpretation:**
* Lower `Score` => faster operation.
* `O(1)` for (1 element in bucket) should be significantly faster than `O(N)` and `O(logN)`.
* `O(N)` (linked list, up to 10 elements) and `O(logN)` (treeified, >10 elements) will be slower because of collision-chain traversal.
* Score for `O(N)` greater than for `O(logN)` confirms the thesis: collision chains degrade `HashMap` performance from `O(1)` toward `O(N)` for list buckets/`O(log N)` for tree buckets.

## Notes

* Java 25 (Temurin) and Maven 3.10.2 are installed.
* JMH 1.37 requires `--add-opens java.base/java.util=ALL-UNNAMED` on JDK 25.
* **Compile by Maven only** — run `mvn clean compile` before running benchmarks. The JMH annotation processor generates `jmh_generated` classes during Maven compilation; direct `javac` or IDE-only compilation produces `VerifyError` at runtime.
