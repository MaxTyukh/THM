package com.maxt;

import static com.maxt.Keys.KEY_OLOGN;
import static com.maxt.Keys.KEY_PUT;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;

/**
 * {@code k > 7} → O(log n).
 * Lookup of a key whose bucket is to be treeified (>7 entries).
 */
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
public class OlognBench {

    @Benchmark
    public String benchGet(HashMapState state) {
        return state.map.get(KEY_OLOGN);
    }

    @Benchmark
    public Object benchPut(HashMapState state) {
        return state.map.put(KEY_PUT, "new-value");
    }
}
