package com.maxt;

import static com.maxt.Keys.KEYS;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Level;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Param;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Shared state for HashMap complexity benchmarks.
 * Map keys are hardcoded in {@link Keys}.
 */
@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 1)
@Measurement(iterations = 5)
@Fork(1)
public class HashMapState {

    @Param({
        "mono - O(1) : 1",
        "list - O(N) : 2",
        "list - O(N) : 8",
        "list - O(N) : 9",
        "list - O(N) : 10",
        "tree, depth ~4 - O(logN) : 11",
        "tree, depth ~7 - O(logN) : 96",
        "2 trees, depth ~6 - O(logN) : 97",
        "2 trees, depth ~7 - O(logN) : 128",
    })
    String spec;

    HashMap<Integer, String> map;
    Integer targetKey;

    @Setup(Level.Trial)
    public void setUp() {
        int size = Integer.parseInt(spec.split(":")[1].trim());
        map = new HashMap<>();
        for (int i = 0; i < size; i++) {
            map.put(KEYS[i], "value-" + KEYS[i]);
        }
        targetKey = KEYS[size - 1];
    }
}
