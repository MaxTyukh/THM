package com.maxt;

import static com.maxt.Keys.KEY_O1;
import static com.maxt.Keys.KEY_PUT;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;

/**
 * {@code k <= 1} → O(1).
 * Lookup of a key whose bucket has at most one entry.
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
public class O1Bench {

    @Benchmark
    public String benchGet(HashMapState state) {
        return state.map.get(KEY_O1);
    }

    @Benchmark
    public Object benchPut(HashMapState state) {
        return state.map.put(KEY_PUT, "new-value");
    }
}
