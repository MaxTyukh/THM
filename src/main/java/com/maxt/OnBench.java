package com.maxt;

import static com.maxt.Keys.KEY_ON;
import static com.maxt.Keys.KEY_PUT;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;

/**
 * {@code 1 < k <= 7} → O(n).
 * Lookup of a key whose bucket is a linked list (2..7 entries).
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
public class OnBench {

    @Benchmark
    public String benchGet(HashMapState state) {
        return state.map.get(KEY_ON);
    }

    @Benchmark
    public Object benchPut(HashMapState state) {
        return state.map.put(KEY_PUT, "new-value");
    }
}
