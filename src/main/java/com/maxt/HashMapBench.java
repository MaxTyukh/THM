package com.maxt;

import org.openjdk.jmh.runner.Runner;
import org.openjdk.jmh.runner.RunnerException;
import org.openjdk.jmh.runner.options.Options;
import org.openjdk.jmh.runner.options.OptionsBuilder;

/**
 * Entry point that runs all HashMap-complexity benchmarks:
 * {@code O1Bench}, {@code OnBench} and {@code OlognBench}.
 */
public class HashMapBench {

    public static void main(String[] args) throws RunnerException {
        Options opt = new OptionsBuilder()
                .include(O1Bench.class.getSimpleName())
                .include(OnBench.class.getSimpleName())
                .include(OlognBench.class.getSimpleName())
                .forks(1)
                .build();
        new Runner(opt).run();
    }
}
