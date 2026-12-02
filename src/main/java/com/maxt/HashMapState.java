package com.maxt;

import static com.maxt.Keys.KEYS;
import static com.maxt.Keys.O_1_SIZE;
import static com.maxt.Keys.O_LOGN_SIZE;
import static com.maxt.Keys.O_N_SIZE;

import java.util.HashMap;
import java.util.concurrent.TimeUnit;

import org.openjdk.jmh.annotations.BenchmarkMode;
import org.openjdk.jmh.annotations.Fork;
import org.openjdk.jmh.annotations.Measurement;
import org.openjdk.jmh.annotations.Mode;
import org.openjdk.jmh.annotations.OutputTimeUnit;
import org.openjdk.jmh.annotations.Scope;
import org.openjdk.jmh.annotations.Setup;
import org.openjdk.jmh.annotations.State;
import org.openjdk.jmh.annotations.Warmup;

/**
 * Shared state for HashMap complexity benchmarks.
 * Validates the thesis from {@code README.md}.
 * Map keys and sizes are hardcoded in {@link Keys}.
 */
@State(Scope.Benchmark)
@BenchmarkMode(Mode.AverageTime)
@OutputTimeUnit(TimeUnit.NANOSECONDS)
@Warmup(iterations = 1)
@Measurement(iterations = 5)
@Fork(1)
public class HashMapState {

    HashMap<Integer, String> mapO1;
    HashMap<Integer, String> mapOn;
    HashMap<Integer, String> mapOlogn;

    @Setup
    public void setUp() {
        mapO1 = initMap(O_1_SIZE);
        mapOn = initMap(O_N_SIZE);
        mapOlogn = initMap(O_LOGN_SIZE);
        System.out.println("maps have been instantiated");
    }

    public HashMap<Integer, String> initMap(int size) {
        HashMap<Integer, String> map = new HashMap<>();
        for (int i = 0; i < size; i++) {
            map.put(KEYS[i], "value-" + KEYS[i]);
        }
        return map;
    }
}
