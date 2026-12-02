package com.maxt;

import static com.maxt.Keys.KEY_O_1;
import static com.maxt.Keys.KEY_O_LOGN;
import static com.maxt.Keys.KEY_O_N;

import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.Benchmark;
import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;


@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
public class Benches {

    /**
     * {@code k <= 1} → O(1).
     * Lookup of a key whose bucket has at most one entry.
     */
    @Benchmark
    public String benchGetFromMapO1(HashMapState state) {
        return state.mapO1.get(KEY_O_1);
    }

    /**
     * {@code 1 < k <= 7} → O(n).
     * Lookup of a key whose bucket is a linked list (2..7 entries).
     */
    @Benchmark
    public String benchGetFromMapOn(HashMapState state) {
        return state.mapOn.get(KEY_O_N);
    }

    /**
     * {@code k > 7} → O(log n).
     * Lookup of a key whose bucket is to be treeified (>7 entries).
     */
    @Benchmark
    public String benchGetFromMapOlogn(HashMapState state) {
        return state.mapOlogn.get(KEY_O_LOGN);
    }
}
